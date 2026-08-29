package com.example.data

import androidx.compose.runtime.Immutable

@Immutable

data class AppLanguage(
    val code: String,
    val name: String,
    val nativeName: String,
    val category: LanguageCategory,
    val flagEmoji: String
)

enum class LanguageCategory {
    INDIAN,
    GLOBAL
}

object LanguageRegistry {
    val indianLanguages = listOf(
        AppLanguage("hi", "Hindi", "हिन्दी", LanguageCategory.INDIAN, "🇮🇳"),
        AppLanguage("bn", "Bengali", "বাংলা", LanguageCategory.INDIAN, "🇮🇳"),
        AppLanguage("mr", "Marathi", "मराठी", LanguageCategory.INDIAN, "🇮🇳"),
        AppLanguage("te", "Telugu", "తెలుగు", LanguageCategory.INDIAN, "🇮🇳"),
        AppLanguage("ta", "Tamil", "தமிழ்", LanguageCategory.INDIAN, "🇮🇳"),
        AppLanguage("gu", "Gujarati", "ગુજરાતી", LanguageCategory.INDIAN, "🇮🇳"),
        AppLanguage("ur_in", "Urdu", "اردو", LanguageCategory.INDIAN, "🇮🇳"),
        AppLanguage("kn", "Kannada", "ಕನ್ನಡ", LanguageCategory.INDIAN, "🇮🇳"),
        AppLanguage("or", "Odia", "ଓଡ଼ିଆ", LanguageCategory.INDIAN, "🇮🇳"),
        AppLanguage("ml", "Malayalam", "മലയാളം", LanguageCategory.INDIAN, "🇮🇳"),
        AppLanguage("pa", "Punjabi", "ਪੰਜਾਬੀ", LanguageCategory.INDIAN, "🇮🇳"),
        AppLanguage("as", "Assamese", "অসমীয়া", LanguageCategory.INDIAN, "🇮🇳"),
        AppLanguage("mai", "Maithili", "मैथिली", LanguageCategory.INDIAN, "🇮🇳"),
        AppLanguage("mni", "Meitei (Manipuri)", "ꯃꯩꯇꯩꯂꯣꯟ", LanguageCategory.INDIAN, "🇮🇳"),
        AppLanguage("sat", "Santali", "ᱥᱟᱱᱛᱟᱲᱤ", LanguageCategory.INDIAN, "🇮🇳"),
        AppLanguage("ks", "Kashmiri", "कॉशुर / كॉशुर", LanguageCategory.INDIAN, "🇮🇳"),
        AppLanguage("ne_in", "Nepali", "नेपाली", LanguageCategory.INDIAN, "🇮🇳"),
        AppLanguage("kok", "Konkani", "कोंकणी", LanguageCategory.INDIAN, "🇮🇳"),
        AppLanguage("sd", "Sindhi", "सिन्धी / سنڌي", LanguageCategory.INDIAN, "🇮🇳"),
        AppLanguage("doi", "Dogri", "डोगरी", LanguageCategory.INDIAN, "🇮🇳"),
        AppLanguage("brx", "Bodo", "बड़ो", LanguageCategory.INDIAN, "🇮🇳"),
        AppLanguage("sa", "Sanskrit", "संस्कृतम्", LanguageCategory.INDIAN, "🇮🇳")
    )

    val globalLanguages = listOf(
        AppLanguage("en", "English", "English", LanguageCategory.GLOBAL, "🌐"),
        AppLanguage("es", "Spanish", "Español", LanguageCategory.GLOBAL, "🇪🇸"),
        AppLanguage("fr", "French", "Français", LanguageCategory.GLOBAL, "🇫🇷"),
        AppLanguage("de", "German", "Deutsch", LanguageCategory.GLOBAL, "🇩🇪"),
        AppLanguage("zh", "Mandarin Chinese", "中文 (简体)", LanguageCategory.GLOBAL, "🇨🇳"),
        AppLanguage("zh_tw", "Traditional Chinese", "中文 (繁體)", LanguageCategory.GLOBAL, "🇹🇼"),
        AppLanguage("ja", "Japanese", "日本語", LanguageCategory.GLOBAL, "🇯🇵"),
        AppLanguage("ko", "Korean", "한국어", LanguageCategory.GLOBAL, "🇰🇷"),
        AppLanguage("ru", "Russian", "Русский", LanguageCategory.GLOBAL, "🇷🇺"),
        AppLanguage("ar", "Arabic", "العربية", LanguageCategory.GLOBAL, "🇸🇦"),
        AppLanguage("pt", "Portuguese", "Português", LanguageCategory.GLOBAL, "🇧🇷"),
        AppLanguage("it", "Italian", "Italiano", LanguageCategory.GLOBAL, "🇮🇹"),
        AppLanguage("tr", "Turkish", "Türkçe", LanguageCategory.GLOBAL, "🇹🇷"),
        AppLanguage("nl", "Dutch", "Nederlands", LanguageCategory.GLOBAL, "🇳🇱"),
        AppLanguage("pl", "Polish", "Polski", LanguageCategory.GLOBAL, "🇵🇱"),
        AppLanguage("sv", "Swedish", "Svenska", LanguageCategory.GLOBAL, "🇸🇪"),
        AppLanguage("id", "Indonesian", "Bahasa Indonesia", LanguageCategory.GLOBAL, "🇮🇩"),
        AppLanguage("vi", "Vietnamese", "Tiếng Việt", LanguageCategory.GLOBAL, "🇻🇳"),
        AppLanguage("th", "Thai", "ไทย", LanguageCategory.GLOBAL, "🇹🇭"),
        AppLanguage("uk", "Ukrainian", "Українська", LanguageCategory.GLOBAL, "🇺🇦"),
        AppLanguage("el", "Greek", "Ελληνικά", LanguageCategory.GLOBAL, "🇬🇷"),
        AppLanguage("cs", "Czech", "Čeština", LanguageCategory.GLOBAL, "🇨🇿"),
        AppLanguage("ro", "Romanian", "Română", LanguageCategory.GLOBAL, "🇷🇴"),
        AppLanguage("hu", "Hungarian", "Magyar", LanguageCategory.GLOBAL, "🇭🇺"),
        AppLanguage("da", "Danish", "Dansk", LanguageCategory.GLOBAL, "🇩🇰"),
        AppLanguage("fi", "Finnish", "Suomi", LanguageCategory.GLOBAL, "🇫🇮"),
        AppLanguage("no", "Norwegian", "Norsk", LanguageCategory.GLOBAL, "🇳🇴"),
        AppLanguage("he", "Hebrew", "עברית", LanguageCategory.GLOBAL, "🇮🇱"),
        AppLanguage("fa", "Persian", "فارسی", LanguageCategory.GLOBAL, "🇮🇷"),
        AppLanguage("ms", "Malay", "Bahasa Melayu", LanguageCategory.GLOBAL, "🇲🇾"),
        AppLanguage("tl", "Tagalog (Filipino)", "Wikang Tagalog", LanguageCategory.GLOBAL, "🇵🇭"),
        AppLanguage("sw", "Swahili", "Kiswahili", LanguageCategory.GLOBAL, "🇰🇪"),
        AppLanguage("am", "Amharic", "አማርኛ", LanguageCategory.GLOBAL, "🇪🇹"),
        AppLanguage("yo", "Yoruba", "Èdè Yorùbá", LanguageCategory.GLOBAL, "🇳🇬"),
        AppLanguage("zu", "Zulu", "isiZulu", LanguageCategory.GLOBAL, "🇿🇦"),
        AppLanguage("af", "Afrikaans", "Afrikaans", LanguageCategory.GLOBAL, "🇿🇦"),
        AppLanguage("bg", "Bulgarian", "Български", LanguageCategory.GLOBAL, "🇧🇬"),
        AppLanguage("hr", "Croatian", "Hrvatski", LanguageCategory.GLOBAL, "🇭🇷"),
        AppLanguage("sr", "Serbian", "Српски", LanguageCategory.GLOBAL, "🇷🇸"),
        AppLanguage("sk", "Slovak", "Slovenčina", LanguageCategory.GLOBAL, "🇸🇰"),
        AppLanguage("lt", "Lithuanian", "Lietuvių", LanguageCategory.GLOBAL, "🇱🇹"),
        AppLanguage("lv", "Latvian", "Latviešu", LanguageCategory.GLOBAL, "🇱🇻"),
        AppLanguage("et", "Estonian", "Eesti", LanguageCategory.GLOBAL, "🇪🇪"),
        AppLanguage("ga", "Irish", "Gaeilge", LanguageCategory.GLOBAL, "🇮🇪"),
        AppLanguage("cy", "Welsh", "Cymraeg", LanguageCategory.GLOBAL, "🏴󠁧󠁢󠁷󠁬󠁳 red;"),
        AppLanguage("is", "Icelandic", "Íslenska", LanguageCategory.GLOBAL, "🇮🇸"),
        AppLanguage("sq", "Albanian", "Shqip", LanguageCategory.GLOBAL, "🇦🇱"),
        AppLanguage("mk", "Macedonian", "Македонски", LanguageCategory.GLOBAL, "🇲🇰"),
        AppLanguage("ka", "Georgian", "ქართული", LanguageCategory.GLOBAL, "🇬🇪"),
        AppLanguage("hy", "Armenian", "Հայերեն", LanguageCategory.GLOBAL, "🇦🇲"),
        AppLanguage("az", "Azerbaijani", "Azərbaycan", LanguageCategory.GLOBAL, "🇦🇿"),
        AppLanguage("kk", "Kazakh", "Қазақ тілі", LanguageCategory.GLOBAL, "🇰🇿"),
        AppLanguage("uz", "Uzbek", "Oʻzbekcha", LanguageCategory.GLOBAL, "🇺🇿"),
        AppLanguage("mn", "Mongolian", "Монгол", LanguageCategory.GLOBAL, "🇲🇳"),
        AppLanguage("my", "Burmese", "မြန်မာစာ", LanguageCategory.GLOBAL, "🇲🇲"),
        AppLanguage("km", "Khmer", "ភាសាខ្មែរ", LanguageCategory.GLOBAL, "🇰🇭"),
        AppLanguage("si", "Sinhala", "සිංහල", LanguageCategory.GLOBAL, "🇱🇰"),
        AppLanguage("la", "Latin", "Lingua Latina", LanguageCategory.GLOBAL, "🏛️")
    )

    val allLanguages: List<AppLanguage> = indianLanguages + globalLanguages

    val defaultLanguage: AppLanguage = globalLanguages.first { it.code == "en" }
}
