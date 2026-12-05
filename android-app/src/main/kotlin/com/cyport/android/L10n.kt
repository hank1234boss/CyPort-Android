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
    "DEBUG" to "التصحيح",
    "LOGS" to "السجلات",
    "Import Mods (MacBook)" to "استيراد مودات (MacBook)",
    "Start" to "بدء اللعبة",
    "Picture" to "الصورة",
    "Render resolution" to "دقة الريندر",
    "Widescreen" to "شاشة عريضة",
    "FPS limit" to "حد الإطارات (FPS)",
    "SD 845–870 (30 FPS)" to "SD 845–870 (30 FPS)",
    "SD 845–870 (30 FPS) preset applied" to "تم تطبيق إعداد SD 845–870 (30 FPS)",
    "Shaders" to "الشادرات",
    "PSO warm-up at start" to "تحضير PSO عند البدء",
    "Compile now" to "تجميع الآن",
    "Clear cache" to "مسح الكاش",
    "Vulkan driver" to "تعريف Vulkan",
    "+ Install from .zip" to "+ تثبيت من .zip",
    "Game graphics" to "رسوميات اللعبة",
    "MetalFX upscaler (game)" to "أبسكيلر MetalFX (اللعبة)",
    "Reset the GPU fault list" to "إعادة تعيين قائمة أعطال GPU",
    "Latency and power" to "الاستجابة والطاقة",
    "Low latency" to "زمن استجابة منخفض",
    "ADPF (Android performance hints)" to "ADPF (تلميحات أداء أندرويد)",
    "Memory for the game" to "الذاكرة المخصصة للعبة",
    "AUTO" to "تلقائي",
    "CPU cores" to "أنوية المعالج",
    "All cores" to "كل الأنوية",
    "About" to "حول",
    "Version" to "الإصدار",
    "Package" to "الحزمة",
    "Device" to "الجهاز",
    "Debug mode" to "وضع التصحيح",
    "Apply debug settings" to "تطبيق إعدادات التصحيح",
    "Diagnostic run" to "تشغيل تشخيصي",
    "Logs and diagnostics" to "السجلات والتشخيص",
    "Performance diagnostics" to "تشخيص الأداء",
    "Verbose debug logs" to "سجلات تصحيح مفصلة",
    "Shader debugging" to "تصحيح الشادرات",
    "GPU breadcrumbs" to "تتبع GPU breadcrumbs",
    "Runtime A/B" to "اختبارات A/B للوقت الفعلي",
    "Reset" to "إعادة تعيين",
    "Cancel" to "إلغاء",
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
    "Game frames per second" to "إطارات اللعبة في الثانية",
    "Crowd & traffic" to "الزحام والمركبات",
    "Permissions" to "الأذونات",
    "Game folder" to "مجلد اللعبة",
    "In-game" to "داخل اللعبة",
    "Frame generation" to "توليد الإطارات",
)

/** The text in the interface language: [en] by default, [ru] for Russian, or Arabic map for Arabic. */
fun tr(en: String, ru: String): String = when {
    L10n.russian -> ru
    L10n.arabic -> AR_STRINGS[en] ?: en
    else -> en
}
