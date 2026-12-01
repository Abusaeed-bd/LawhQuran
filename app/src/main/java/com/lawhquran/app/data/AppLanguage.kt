package com.lawhquran.app.data

import android.content.Context
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat

/**
 * In-app language. The app is Bangla-first: on the very first launch it switches to Bangla,
 * after that it keeps whatever the user picked in Settings.
 */
enum class AppLanguage(val tag: String) {
    BN("bn"),
    EN("en");

    companion object {
        private const val PREFS = "app_language"
        private const val KEY_INITIALIZED = "initialized"

        fun current(): AppLanguage {
            val tags = AppCompatDelegate.getApplicationLocales().toLanguageTags()
            return if (tags.startsWith("en")) EN else BN
        }

        fun set(language: AppLanguage) {
            AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(language.tag))
        }

        /** Call once from the activity; sets Bangla on first launch only. */
        fun ensureDefault(context: Context) {
            val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            if (prefs.getBoolean(KEY_INITIALIZED, false)) return
            prefs.edit().putBoolean(KEY_INITIALIZED, true).apply()
            if (AppCompatDelegate.getApplicationLocales().isEmpty) {
                set(BN)
            }
        }
    }
}
