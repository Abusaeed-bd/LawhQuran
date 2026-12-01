package com.lawhquran.app

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.lawhquran.app.data.AppLanguage
import com.lawhquran.app.data.SettingsRepository
import com.lawhquran.app.data.ThemeMode
import com.lawhquran.app.ui.LawhApp
import com.lawhquran.app.ui.theme.LawhTheme

// AppCompatActivity (not plain ComponentActivity) so the in-app language switch works on all Android versions.
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppLanguage.ensureDefault(this)
        enableEdgeToEdge()

        val settings = SettingsRepository(applicationContext)

        setContent {
            val themeMode by settings.themeMode.collectAsStateWithLifecycle(initialValue = ThemeMode.SYSTEM)
            LawhTheme(themeMode) {
                LawhApp(settings = settings, themeMode = themeMode)
            }
        }
    }
}
