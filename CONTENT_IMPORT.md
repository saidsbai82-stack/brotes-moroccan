# استيراد محتوى «عالم الحروف» (9iraaty) داخل براعم (BROTES)

المحتوى كيتخزن فـ `app/src/main/assets/content/` وكيتولد من مشروع 9iraaty بسكريبت واحد:

```bash
python3 tools/import_9iraaty.py <مسار 9iraaty> <مسار brotes>
```

السكريبت كيعاود يبني المجلد كامل، وكيفشل بصوت عالي (assert) إلا كان شي ملف ناقص.

## شنو تنقل

| المصدر (9iraaty/www) | الوجهة (assets/content) | كيتستعمل فين |
|---|---|---|
| `sounds/*.mp3` + `manifest.json` | `sounds/` | صوت مسجل: أسماء الحروف، الحركات، 53 كلمة، القصص، الجمل، الأرقام |
| `pictures/words/*.webp` | `pictures/words/` | صور القاموس المصور فـ شاشة الحروف |
| `pictures/stories/<id>/*.webp` | `pictures/stories/` | رسوم القصص (عدة إطارات فكل صفحة) |
| `characters/*.webp` | `characters/` | شخصيتا يامين وسلمى (واجهة الرئيسية) |
| الكود المبني (JS bundle) | `stories.json`, `letters.json`, `sentences.json` | 7 قصص بصفحاتها، 28 حرفا، 10 جمل |

الأسئلة (21) والعبرة والموضوع ديال كل قصة كاينين فـ `tools/import_9iraaty.py` لأن 9iraaty ماعندهاش.

## كيفاش كيخدم الصوت

`ContentPack.audioAssetPath(text)` كيقلب على النص العربي **بالضبط** (بالتشكيل) فـ `sounds/manifest.json`.
إلا لقاه كيشغل الـ mp3 المسجل، وإلا كيرجع لـ Android TTS كيف كان. ماكاين حتى تعديل فـ الشاشات باش تستفيد.
باش تبدل صوت: عوض الـ mp3 بنفس الاسم وبقا manifest كيف هو.

## حدود معروفة

- 9iraaty كتعطي **2 كلمات بحرف الابتداء** لكل حرف، وbrotes كتطلب 3 ابتداء + 3 وسط + 3 نهاية. الكلمات الناقصة كتبقى بالإيموجي وTTS.
- `timings.json` (توقيت كل كلمة) ما تنقلش: `NarrationState` كيعرف غير الجملة، ماشي الكلمة.
- حروف 9iraaty (`pictures/*.svg|png`) ما تنقلوش: Android ما كيقراش SVG بـ `BitmapFactory`.
- **ماتجربش على جهاز/Gradle**. الصياغة (syntax) مفحوصة بـ tree-sitter، ولكن البناء الكامل خاصو يدوز فـ Android Studio.
