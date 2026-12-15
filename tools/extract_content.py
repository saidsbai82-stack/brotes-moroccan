#!/usr/bin/env python3
"""Extract 9iraaty (عالم الحروف) content from its built JS bundle into JSON.
Usage: extract_content.py <9iraaty/www> <out_dir>
"""
import re, json, sys, os

www, out = sys.argv[1], sys.argv[2]
os.makedirs(out, exist_ok=True)
s = open(os.path.join(www, 'assets/index-CLi5XlwS.js'), encoding='utf-8').read()

def balanced(src, start, open_ch, close_ch):
    """Return substring from src[start] (== open_ch) to its matching close."""
    depth, i, in_str, q = 0, start, False, ''
    while i < len(src):
        c = src[i]
        if in_str:
            if c == '\\': i += 1
            elif c == q: in_str = False
        else:
            if c in '"\'`': in_str, q = True, c
            elif c == open_ch: depth += 1
            elif c == close_ch:
                depth -= 1
                if depth == 0: return src[start:i+1]
        i += 1
    raise ValueError('unbalanced')

def js_to_json(t):
    # JS literal -> JSON: quote bare keys, !0/!1 -> true/false
    t = re.sub(r'!0', 'true', t); t = re.sub(r'!1', 'false', t)
    t = re.sub(r'([{,])\s*([A-Za-z_]\w*)\s*:', r'\1"\2":', t)
    return t

# ---- letters (28) ----
L = s[s.find('Jn=['):]
ent = re.findall(r'\{id:"(.)",char:"(.)",name:"([^"]+)",sound:"([^"]+)",connects:!([01]),words:\[((?:P\("[^"]+","[^"]+"\),?)+)\]\}', L)
letters = []
for i, (_id, ch, name, snd, con, ws) in enumerate(ent, 1):
    words = re.findall(r'P\("([^"]+)","([^"]+)"\)', ws)
    letters.append(dict(order=i, char=ch, name=name, sound=snd, connects=(con == '0'),
                        words=[dict(word=w, emoji=e) for w, e in words]))
assert len(letters) == 28, len(letters)

# ---- sentences ----
i = s.find('Sy=[{text:')
sentences = json.loads(js_to_json(balanced(s, s.find('[', i), '[', ']')))

# ---- stories (Qt calls) ----
stories = []
for m in re.finditer(r'Qt\("(s-[a-z0-9-]+)"', s):
    p = s.find('(', m.start())
    call = balanced(s, p, '(', ')')[1:-1]
    # args: id,title,cat,cover,color,age,desc,[pages],frames,coverFrame
    mm = re.match(r'"([^"]+)","([^"]+)","([^"]+)","([^"]+)","([^"]+)","([^"]+)","([^"]+)",(\[\[.*\]\])(?:,(.*))?$', call, re.S)
    if not mm: print('skip', m.group(1)); continue
    sid, title, cat, cover, color, age, desc, pages, rest = mm.groups()
    pages = json.loads(pages)
    frames, cover_img = 0, 'p1-1'
    if rest:
        r = rest.strip()
        mm2 = re.match(r'(\[[^\]]*\]|\d+)(?:,"([^"]+)")?$', r)
        if mm2:
            fr = json.loads(mm2.group(1)); cover_img = mm2.group(2) or 'p1-1'
            frames = fr
    fr = frames if isinstance(frames, list) else [frames] * len(pages)
    stories.append(dict(id=sid, title=title, category=cat, cover=cover, color=color, age=age,
                        description=desc, coverImage=f'pictures/stories/{sid}/{cover_img}.webp',
                        pages=[dict(scene=a, text=b,
                                    frames=[f'pictures/stories/{sid}/p{k+1}-{j+1}.webp' for j in range(fr[k] if k < len(fr) else 0)])
                               for k, (a, b) in enumerate(pages)]))

for name, data in [('letters', letters), ('sentences', sentences), ('stories', stories)]:
    json.dump(data, open(os.path.join(out, name + '.json'), 'w', encoding='utf-8'), ensure_ascii=False, indent=1)
    print(name, len(data))
