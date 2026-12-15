#!/usr/bin/env python3
"""Import 9iraaty (عالم الحروف) content into the BROTES Android project.

    python3 tools/import_9iraaty.py <path/to/9iraaty> <path/to/brotes>

Produces  <brotes>/app/src/main/assets/content/ :
    sounds/*.mp3 + sounds/manifest.json   (recorded Arabic voice, keyed by exact text)
    pictures/words/*.webp                 (illustrated vocabulary)
    pictures/stories/<id>/*.webp          (story illustrations, several frames per page)
    characters/*.webp                     (Yamin & Salma)
    stories.json, letters.json, sentences.json
Re-run any time the 9iraaty content changes; the output is deterministic.
"""
import json, os, re, shutil, subprocess, sys

src, dst_root = sys.argv[1], sys.argv[2]
www = os.path.join(src, 'www')
dst = os.path.join(dst_root, 'app/src/main/assets/content')
here = os.path.dirname(os.path.abspath(__file__))
shutil.rmtree(dst, ignore_errors=True)
os.makedirs(dst)

# 1. structured content parsed out of the built JS bundle
subprocess.check_call([sys.executable, os.path.join(here, 'extract_content.py'), www, dst])

# 2. binary assets
def cp(sub, pattern=None):
    n = 0
    for root, _, files in os.walk(os.path.join(www, sub)):
        for f in files:
            if pattern and not re.search(pattern, f): continue
            rel = os.path.relpath(os.path.join(root, f), www)
            os.makedirs(os.path.dirname(os.path.join(dst, rel)), exist_ok=True)
            shutil.copy2(os.path.join(root, f), os.path.join(dst, rel)); n += 1
    return n
print('sounds     ', cp('sounds', r'\.(mp3|json)$') - 1, '(timings.json is not shipped yet)')
os.remove(os.path.join(dst, 'sounds/timings.json'))
print('words      ', cp('pictures/words'))
print('stories    ', cp('pictures/stories'))
print('characters ', cp('characters'))

# 3. hand-written story metadata (moral, theme, comprehension questions) — 9iraaty has none.
#    Each question: (type, prompt, correct_answer, [wrong answers], explanation). Position of the
#    correct option is rotated so children cannot guess "always the first one".
MC, TF, CE, VO, IN = 'MULTIPLE_CHOICE', 'TRUE_FALSE', 'CHARACTER_EVENT', 'VOCABULARY', 'INFERENCE'
T, F = 'صَحّ', 'خَطَأ'
extras = {
 's-bunny': ('FRIENDSHIP', 'قِصَّة قَصِيرَة', 'الْمُشَارَكَةُ تَصْنَعُ الصَّدَاقَةَ.', [
   (CE, 'مَاذَا وَجَدَ الْأَرْنَبُ فِي الْحَدِيقَةِ؟', 'جَزَرَةً كَبِيرَةً', ['تُفَّاحَةً حَمْرَاءَ', 'سَمَكَةً صَغِيرَةً'], 'وَجَدَ الْأَرْنَبُ جَزَرَةً كَبِيرَةً بُرْتُقَالِيَّةً.'),
   (TF, 'صَحّ أَمْ خَطَأ: أَعْطَى الْأَرْنَبُ نِصْفَ الْجَزَرَةِ لِلسُّلَحْفَاةِ.', T, [F], 'نَعَمْ، أَعْطَاهَا نِصْفَ الْجَزَرَةِ.'),
   (IN, 'لِمَاذَا فَرِحَتِ السُّلَحْفَاةُ؟', 'لِأَنَّ الْأَرْنَبَ شَارَكَهَا طَعَامَهُ', ['لِأَنَّهَا نَامَتْ', 'لِأَنَّهَا ذَهَبَتْ إِلَى الْمَدْرَسَةِ'], 'الْأَرْنَبُ أَعْطَاهَا نِصْفَ الْجَزَرَةِ فَفَرِحَتْ.')]),
 's-colors': ('NATURE', 'قِصَّة قَصِيرَة', 'الطَّبِيعَةُ مَلِيئَةٌ بِالْأَلْوَانِ الْجَمِيلَةِ.', [
   (CE, 'مَاذَا ظَهَرَ بَعْدَ الْمَطَرِ؟', 'قَوْسُ قُزَحَ', ['ثَلْجٌ أَبْيَضُ', 'نَجْمَةٌ كَبِيرَةٌ'], 'أَشْرَقَتِ الشَّمْسُ وَظَهَرَ قَوْسُ قُزَحَ.'),
   (VO, 'أَيُّ شَيْءٍ لَوْنُهُ أَحْمَرُ فِي الْقِصَّةِ؟', 'التُّفَّاحَةُ', ['الْبَحْرُ', 'الشَّجَرَةُ'], 'الْأَحْمَرُ مِثْلُ التُّفَّاحَةِ.'),
   (TF, 'صَحّ أَمْ خَطَأ: الْأَزْرَقُ مِثْلُ الْبَحْرِ.', T, [F], 'نَعَمْ، هٰذَا مَا جَاءَ فِي الْقِصَّةِ.')]),
 's-shapes': ('SCHOOL', 'قِصَّة قَصِيرَة', 'الْأَشْكَالُ الْمُخْتَلِفَةُ تَجْتَمِعُ لِتَصْنَعَ شَيْئًا جَمِيلًا.', [
   (MC, 'كَمْ ضِلْعًا لِلْمُرَبَّعِ؟', 'أَرْبَعَةُ أَضْلَاعٍ', ['ثَلَاثَةُ أَضْلَاعٍ', 'ضِلْعٌ وَاحِدٌ'], 'قَالَ الْمُرَبَّعُ: لِي أَرْبَعَةُ أَضْلَاعٍ.'),
   (MC, 'أَيُّ شَكْلٍ يَتَدَحْرَجُ مِثْلَ الْكُرَةِ؟', 'الدَّائِرَةُ', ['الْمُثَلَّثُ', 'الْمُرَبَّعُ'], 'الدَّائِرَةُ تَتَدَحْرَجُ مِثْلَ الْكُرَةِ.'),
   (CE, 'مَاذَا صَنَعَتِ الْأَشْكَالُ مَعًا؟', 'بَيْتًا جَمِيلًا', ['سَيَّارَةً', 'شَجَرَةً'], 'اجْتَمَعَتِ الْأَشْكَالُ فَصَنَعَتْ بَيْتًا جَمِيلًا.')]),
 's-honest': ('GOOD_MANNERS', 'قِصَّة قَصِيرَة', 'الصِّدْقُ يَجْعَلُ النَّاسَ يَفْخَرُونَ بِنَا.', [
   (CE, 'مَاذَا انْكَسَرَ فِي الْبَيْتِ؟', 'الْمَزْهَرِيَّةُ', ['النَّافِذَةُ', 'الْكُرْسِيُّ'], 'انْكَسَرَتِ الْمَزْهَرِيَّةُ أَثْنَاءَ اللَّعِبِ بِالْكُرَةِ.'),
   (IN, 'لِمَاذَا كَانَتْ أُمُّ سَامِي فَخُورَةً بِهِ؟', 'لِأَنَّهُ قَالَ الْحَقِيقَةَ', ['لِأَنَّهُ كَسَرَ الْمَزْهَرِيَّةَ', 'لِأَنَّهُ هَرَبَ'], 'قَالَتْ: أَنَا فَخُورَةٌ بِكَ لِأَنَّكَ صَادِقٌ.'),
   (TF, 'صَحّ أَمْ خَطَأ: أَخْفَى سَامِي مَا حَدَثَ.', F, [T], 'بَلْ ذَهَبَ إِلَى أُمِّهِ وَقَالَ الْحَقِيقَةَ.')]),
 's-share': ('FAMILY', 'قِصَّة قَصِيرَة', 'الْمُشَارَكَةُ تَجْعَلُ اللَّعِبَ أَجْمَلَ.', [
   (CE, 'مَاذَا كَانَ عِنْدَ لَيْلَى؟', 'دُبٌّ جَمِيلٌ', ['قِطَّةٌ صَغِيرَةٌ', 'كُرَةٌ حَمْرَاءُ'], 'عِنْدَ لَيْلَى دُبٌّ جَمِيلٌ.'),
   (MC, 'مَاذَا قَالَتْ لَيْلَى لِأَخِيهَا؟', 'تَعَالَ نَلْعَبْ مَعًا', ['اذْهَبْ بَعِيدًا', 'هٰذَا لِي وَحْدِي'], 'قَالَتْ لَيْلَى: تَعَالَ نَلْعَبْ مَعًا!'),
   (IN, 'مَاذَا نَتَعَلَّمُ مِنْ لَيْلَى؟', 'أَنْ نُشَارِكَ أَلْعَابَنَا', ['أَنْ نُخْفِيَ أَلْعَابَنَا', 'أَنْ نَبْكِيَ'], 'الْمُشَارَكَةُ تَجْعَلُ اللَّعِبَ أَجْمَلَ.')]),
 's-bee': ('ANIMALS', 'قِصَّة قَصِيرَة', 'الْعَمَلُ بِنَشَاطٍ يُفِيدُ الْجَمِيعَ.', [
   (CE, 'مَاذَا صَنَعَتِ النَّحْلَةُ؟', 'الْعَسَلَ', ['الْخُبْزَ', 'الْعَصِيرَ'], 'جَمَعَتِ الرَّحِيقَ وَصَنَعَتِ الْعَسَلَ.'),
   (CE, 'مَنْ شَكَرَ النَّحْلَةَ؟', 'الدُّبُّ', ['الْأَرْنَبُ', 'الْعُصْفُورُ'], 'قَالَ الدُّبُّ: شُكْرًا أَيَّتُهَا النَّحْلَةُ!'),
   (TF, 'صَحّ أَمْ خَطَأ: طَارَتِ النَّحْلَةُ مِنْ زَهْرَةٍ إِلَى زَهْرَةٍ.', T, [F], 'نَعَمْ، طَارَتْ مِنْ زَهْرَةٍ إِلَى زَهْرَةٍ.')]),
 's-fish': ('ANIMALS', 'قِصَّة قَصِيرَة', 'الصَّدِيقُ الطَّيِّبُ يَسْتَحِقُّ الْبَحْثَ عَنْهُ.', [
   (CE, 'مَنْ كَانَ نَائِمًا؟', 'الْأُخْطُبُوطُ', ['السُّلَحْفَاةُ', 'السَّمَكَةُ'], 'كَانَ الْأُخْطُبُوطُ نَائِمًا.'),
   (CE, 'مَنْ صَارَتْ صَدِيقَةَ السَّمَكَةِ؟', 'السُّلَحْفَاةُ', ['الْأُخْطُبُوطُ', 'الدُّبُّ'], 'قَالَتِ السُّلَحْفَاةُ: نَعَمْ!'),
   (TF, 'صَحّ أَمْ خَطَأ: سَبَحَتِ السَّمَكَةُ وَالسُّلَحْفَاةُ مَعًا.', T, [F], 'نَعَمْ، سَبَحَتَا مَعًا فِي الْبَحْرِ.')]),
}
def build_q(sid, i, q):
    typ, prompt, right, wrong, why = q
    if typ == TF:
        opts = [T, F]; idx = opts.index(right)
    else:
        opts = list(wrong); idx = (i + len(sid)) % (len(wrong) + 1); opts.insert(idx, right)
    return dict(id=f'{sid}_q{i+1}', type=typ, prompt=prompt, options=opts, correctIndex=idx, explanation=why)

stories = json.load(open(os.path.join(dst, 'stories.json'), encoding='utf-8'))
for s in stories:
    theme, length, moral, qs = extras[s['id']]
    s.update(theme=theme, lengthLabel=length, moral=moral,
             questions=[build_q(s['id'], i, q) for i, q in enumerate(qs)])
json.dump(stories, open(os.path.join(dst, 'stories.json'), 'w', encoding='utf-8'), ensure_ascii=False, indent=1)

# 4. sanity checks — fail loudly instead of shipping a broken pack
man = json.load(open(os.path.join(dst, 'sounds/manifest.json'), encoding='utf-8'))
assert all(os.path.exists(os.path.join(dst, 'sounds', v)) for v in man.values()), 'manifest points to a missing mp3'
for s in stories:
    assert os.path.exists(os.path.join(dst, s['coverImage'])), s['id']
    for q in s['questions']:
        assert 0 <= q['correctIndex'] < len(q['options']) and len(set(q['options'])) == len(q['options']), q['id']
    for p in s['pages']:
        for f in p['frames']: assert os.path.exists(os.path.join(dst, f)), f
size = sum(os.path.getsize(os.path.join(r, f)) for r, _, fs in os.walk(dst) for f in fs)
print(f'OK — content pack {size/1e6:.1f} MB, {len(stories)} stories, {sum(len(s["questions"]) for s in stories)} questions')
