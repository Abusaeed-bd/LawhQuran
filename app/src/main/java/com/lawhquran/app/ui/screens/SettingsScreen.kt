package com.lawhquran.app.ui.screens

import androidx.annotation.StringRes
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.lawhquran.app.R
import com.lawhquran.app.data.AppLanguage
import com.lawhquran.app.data.ThemeMode

@Composable
fun SettingsScreen(
    themeMode: ThemeMode,
    onThemeModeChange: (ThemeMode) -> Unit,
    onOpenLicenses: () -> Unit,
) {
    val context = LocalContext.current
    val versionName = remember {
        runCatching {
            @Suppress("DEPRECATION")
            context.packageManager.getPackageInfo(context.packageName, 0).versionName
        }.getOrNull().orEmpty()
    }
    val currentLanguage = remember { AppLanguage.current() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 16.dp),
    ) {
        SectionHeader(R.string.settings_appearance)
        ChoiceRow(R.string.theme_system, themeMode == ThemeMode.SYSTEM) { onThemeModeChange(ThemeMode.SYSTEM) }
        ChoiceRow(R.string.theme_light, themeMode == ThemeMode.LIGHT) { onThemeModeChange(ThemeMode.LIGHT) }
        ChoiceRow(R.string.theme_dark, themeMode == ThemeMode.DARK) { onThemeModeChange(ThemeMode.DARK) }

        HorizontalDivider(Modifier.padding(vertical = 8.dp))

        SectionHeader(R.string.settings_language)
        // Changing the language recreates the screen, so the selection refreshes by itself.
        ChoiceRow(R.string.lang_bn, currentLanguage == AppLanguage.BN) { AppLanguage.set(AppLanguage.BN) }
        ChoiceRow(R.string.lang_en, currentLanguage == AppLanguage.EN) { AppLanguage.set(AppLanguage.EN) }

        HorizontalDivider(Modifier.padding(vertical = 8.dp))

        SectionHeader(R.string.settings_about)
        Text(
            text = stringResource(R.string.settings_licenses),
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onOpenLicenses)
                .padding(horizontal = 24.dp, vertical = 16.dp),
        )
        Text(
            text = stringResource(R.string.version_label, versionName),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp),
        )
    }
}

@Composable
private fun SectionHeader(@StringRes text: Int) {
    Text(
        text = stringResource(text),
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp),
    )
}

@Composable
private fun ChoiceRow(@StringRes label: Int, selected: Boolean, onSelect: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .selectable(selected = selected, onClick = onSelect, role = Role.RadioButton)
            .padding(horizontal = 12.dp),
    ) {
        RadioButton(selected = selected, onClick = null)
        Text(
            text = stringResource(label),
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(start = 8.dp, top = 12.dp, bottom = 12.dp),
        )
    }
}
