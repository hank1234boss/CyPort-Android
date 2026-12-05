package com.cyport.android

import android.content.Context

/**
 * Interface language of the launcher and the in-game panel: English unless the player picked Russian in the
 * launcher ("Language" on the Settings tab). Texts are written where they are used, as tr("English", "Русский"):
 * one place to read both, no resource ids to keep in step.
 *
 * Each process (launcher, ":game") calls [load] when it starts; the in-game panel is built after that, so it shows
 * the language the launcher had when the game was started.
 */
object L10n {
    private const val KEY_LANGUAGE = "ui_language"  // "en" (default), "ru", or "ar"
    const val LANG_EN = "en"
    const val LANG_RU = "ru"
    const val LANG_AR = "ar"

    @Volatile
    var lang: String = LANG_EN
        private set

    val russian: Boolean get() = lang == LANG_RU
    val arabic: Boolean get() = lang == LANG_AR

    fun load(ctx: Context) {
        val saved = ctx.getSharedPreferences(LogStorage.PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_LANGUAGE, LANG_EN)
        lang = when (saved) {
            LANG_RU -> LANG_RU
            LANG_AR -> LANG_AR
            else -> LANG_EN
        }
    }

    fun setLanguage(ctx: Context, newLang: String) {
        lang = when (newLang) {
            LANG_RU -> LANG_RU
            LANG_AR -> LANG_AR
            else -> LANG_EN
        }
        ctx.getSharedPreferences(LogStorage.PREFS_NAME, Context.MODE_PRIVATE).edit()
            .putString(KEY_LANGUAGE, lang).apply()
    }

    fun setRussian(ctx: Context, ru: Boolean) {
        setLanguage(ctx, if (ru) LANG_RU else LANG_EN)
    }
}

private val AR_STRINGS: Map<String, String> = mapOf(
    "GAME" to "اللعبة",
    "PLAY" to "تشغيل",
    "GRAPHICS" to "الرسوميات",
    "SYSTEM" to "النظام",
    "DEBUG" to "Debug",
    "LOGS" to "السجلات",
    "PORT" to "البورت",
    "SETTINGS" to "الإعدادات",
    "// IN GAME" to "// داخل اللعبة",
    "Start" to "بدء اللعبة",
    "Picture" to "الصورة",
    "Render resolution" to "دقة الريندر",
    "Widescreen" to "شاشة عريضة",
    "Use the full screen width" to "استخدام كامل عرض الشاشة",
    "FPS limit" to "حد FPS",
    "Game frames per second" to "إطارات اللعبة في الثانية",
    "SD 845–870 (30 FPS)" to "SD 845–870 (30 FPS)",
    "SD 845–870 (30 FPS) preset applied" to "تم تطبيق إعداد SD 845–870 (30 FPS)",
    "Potato Mode (Ultra Low)" to "وضع Potato (أخف دقة)",
    "Potato Mode applied" to "تم تطبيق وضع Potato (أخف دقة)",
    "Shaders" to "الشادرات",
    "PSO warm-up at start" to "تحضير PSO عند البدء",
    "Compile now" to "تجميع الآن",
    "Clear cache" to "مسح الكاش",
    "Vulkan driver" to "تعريف Vulkan",
    "+ Install from .zip" to "+ تثبيت من .zip",
    "Game graphics" to "رسوميات اللعبة",
    "MetalFX upscaler (game)" to "أبسكيلر MetalFX (اللعبة)",
    "OURS" to "الخاص بالبورت",
    "Reset the GPU fault list" to "إعادة تعيين قائمة أعطال GPU",
    "Latency and power" to "الاستجابة والطاقة",
    "Latency" to "الاستجابة",
    "Low latency" to "زمن استجابة منخفض",
    "Unlock the refresh-rate cap (no vsync)" to "فتح قفل معدل التحديث (بدون vsync)",
    "ADPF (Android performance hints)" to "ADPF (تلميحات أداء أندرويد)",
    "Frame generation" to "توليد الإطارات",
    "Game frame generation (MetalFX)" to "توليد إطارات اللعبة (MetalFX)",
    "Frame multiplier" to "مضاعف الإطارات",
    "Motion field resolution (Flow Scale, LSFG)" to "دقة حقل الحركة (Flow Scale, LSFG)",
    "Mode" to "الوضع",
    "CAMERA" to "الكاميرا",
    "MAX CLOCK" to "أقصى تردد",
    "AWAKE" to "نشط دائماً",
    "Files" to "الملفات",
    "File access" to "الوصول إلى الملفات",
    "Grant all-files access" to "منح صلاحية الوصول لكل الملفات",
    "Game folder (contains Cyberpunk2077.app)" to "مجلد اللعبة (يحتوي على Cyberpunk2077.app)",
    "Choose folder" to "اختيار مجلد",
    "Check" to "فحص",
    "Import Mods (MacBook)" to "استيراد mods (MacBook)",
    "Saves & Backtime" to "إدارة الحفظ و Backtime",
    "Import Save (.zip / sav.dat)" to "استيراد حفظ (Import Save)",
    "Backtime Save (Restore)" to "استعادة حفظ (Backtime)",
    "Save Editor" to "محرر الحفظ (Save Editor)",
    "Importing mod" to "جاري استيراد الـ mod",
    "Mod import failed" to "فشل استيراد الـ mod",
    "Choose a valid game folder first" to "اختر مجلد لعبة صالح أولاً",
    "Memory for the game" to "الذاكرة المخصصة للعبة",
    "AUTO" to "تلقائي",
    "CPU cores" to "أنوية CPU",
    "CPU cores for the game" to "أنوية CPU للعبة",
    "All cores" to "كل الأنوية",
    "At least one core must stay on" to "يجب أن تبقى نواة واحدة مفعّلة على الأقل",
    "About" to "حول",
    "Version" to "الإصدار",
    "Package" to "الحزمة",
    "Device" to "الجهاز",
    "In game" to "داخل اللعبة",
    "In-game" to "داخل اللعبة",
    "HUD over the game" to "HUD فوق اللعبة",
    "FULL" to "كامل",
    "+ LOG" to "+ سجل",
    "Touch controls" to "أزرار اللمس",
    "Control scheme" to "نمط التحكم",
    "Scheme" to "النمط",
    "GAMEPAD" to "يد تحكم",
    "TOUCH" to "لمس",
    "Look sensitivity (touch)" to "حساسية النظر (اللمس)",
    "Edit layout" to "تعديل التخطيط",
    "Show" to "إظهار",
    "Auto-hide when not touched" to "إخفاء تلقائي عند عدم اللمس",
    "NEVER" to "أبداً",
    "3 S" to "3 ث",
    "5 S" to "5 ث",
    "10 S" to "10 ث",
    "Opacity" to "الشفافية",
    "Crowds and traffic" to "الزحام والمركبات",
    "Crowd & traffic" to "الزحام والمركبات",
    "Population" to "الكثافة",
    "Debug mode" to "وضع Debug",
    "Apply debug settings" to "تطبيق إعدادات Debug",
    "Diagnostic run" to "تشغيل تشخيصي",
    "NO LIMIT" to "بلا حد",
    "15 SEC" to "15 ثانية",
    "30 SEC" to "30 ثانية",
    "Logs and diagnostics" to "السجلات والتشخيص",
    "Performance diagnostics" to "تشخيص الأداء",
    "Verbose debug logs" to "سجلات debug مفصلة",
    "Shader debugging" to "تصحيح الشادرات",
    "GPU breadcrumbs" to "GPU breadcrumbs",
    "Bannerlator preset" to "إعداد Bannerlator",
    "Extra TU_DEBUG flags (comma-separated)" to "أعلام TU_DEBUG إضافية (مفصولة بفاصلة)",
    "Runtime A/B" to "اختبارات A/B",
    "Quit to launcher" to "الخروج إلى اللانشر",
    "QUIT TO LAUNCHER" to "الخروج إلى اللانشر",
    "PRESS AGAIN — THE GAME WILL CLOSE" to "اضغط مرة أخرى — ستُغلق اللعبة",
    "Continue" to "متابعة",
    "Game ready: changes apply at once" to "اللعبة جاهزة: التغييرات تُطبّق فوراً",
    "The game has not created its settings yet: the choice applies after loading" to "لم تنشئ اللعبة إعداداتها بعد: يُطبّق الاختيار بعد التحميل",
    "Reset" to "إعادة تعيين",
    "Cancel" to "إلغاء",
    "Save" to "حفظ",
    "Copy" to "نسخ",
    "Copied" to "تم النسخ",
    "off" to "إيقاف",
    "OFF" to "إيقاف",
    "ON" to "تشغيل",
    "ECO" to "توفير",
    "LOW" to "منخفض",
    "MEDIUM" to "متوسط",
    "HIGH" to "عالي",
    "ULTRA" to "فائق",
    "Shadows" to "الظلال",
    "Anti-aliasing" to "تنعيم الحواف",
    "Fog and clouds" to "الضباب والغيوم",
    "Lighting" to "الإضاءة",
    "Post-processing" to "المعالجة اللاحقة",
    "Reflections" to "الانعكاسات",
    "Texture sharpness" to "حدة الخامات",
    "Permissions" to "الأذونات",
    "Game folder" to "مجلد اللعبة",
)

/** The text in the interface language: [en] by default, [ru] for Russian, or Arabic map for Arabic. */
fun tr(en: String, ru: String): String = when {
    L10n.russian -> ru
    L10n.arabic -> AR_STRINGS[en] ?: en
    else -> en
}
