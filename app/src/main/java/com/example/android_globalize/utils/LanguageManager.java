package com.example.android_globalize.utils;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;

public class LanguageManager {

    /**
     * 切换 App 语言，调用后当前 Activity 会自动无感重建刷新资源
     * @param languageTag 语言标签，如 "zh-CN", "en", "ja", "ar"（传 "" 表示跟随系统）
     */
    public static void setAppLanguage(String languageTag) {
        LocaleListCompat appLocale = languageTag.isEmpty()
                ? LocaleListCompat.getEmptyLocaleList()
                : LocaleListCompat.forLanguageTags(languageTag);
        AppCompatDelegate.setApplicationLocales(appLocale);
    }

    /**
     * 获取当前生效的语言标签
     */
    public static String getCurrentLanguageTag() {
        LocaleListCompat locales = AppCompatDelegate.getApplicationLocales();
        if (locales.isEmpty()) {
            return "system";
        }
        return locales.toLanguageTags();
    }
}