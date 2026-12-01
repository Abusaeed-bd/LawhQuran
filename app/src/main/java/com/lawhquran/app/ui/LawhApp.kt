package com.lawhquran.app.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.lawhquran.app.R
import com.lawhquran.app.data.SettingsRepository
import com.lawhquran.app.data.ThemeMode
import com.lawhquran.app.ui.screens.LicensesScreen
import com.lawhquran.app.ui.screens.PlaceholderScreen
import com.lawhquran.app.ui.screens.SettingsScreen
import kotlinx.coroutines.launch

private enum class Tab(val route: String, @StringRes val label: Int, val icon: ImageVector) {
    READ("read", R.string.tab_read, Icons.Filled.Home),
    HIFZ("hifz", R.string.tab_hifz, Icons.Filled.Edit),
    REVISION("revision", R.string.tab_revision, Icons.Filled.Refresh),
    PROGRESS("progress", R.string.tab_progress, Icons.Filled.DateRange),
    SETTINGS("settings", R.string.tab_settings, Icons.Filled.Settings),
}

private const val LICENSES_ROUTE = "licenses"

@Composable
fun LawhApp(settings: SettingsRepository, themeMode: ThemeMode) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val destination = backStackEntry?.destination
    val scope = rememberCoroutineScope()

    Scaffold(
        bottomBar = {
            if (destination?.route != LICENSES_ROUTE) {
                NavigationBar {
                    Tab.entries.forEach { tab ->
                        NavigationBarItem(
                            selected = destination?.hierarchy?.any { it.route == tab.route } == true,
                            onClick = {
                                navController.navigate(tab.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(tab.icon, contentDescription = null) },
                            label = { Text(stringResource(tab.label)) },
                        )
                    }
                }
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Tab.READ.route,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable(Tab.READ.route) {
                PlaceholderScreen(
                    title = R.string.tab_read,
                    description = R.string.read_desc,
                    comingIn = R.string.coming_read,
                    showArabicSample = true,
                )
            }
            composable(Tab.HIFZ.route) {
                PlaceholderScreen(R.string.tab_hifz, R.string.hifz_desc, R.string.coming_hifz)
            }
            composable(Tab.REVISION.route) {
                PlaceholderScreen(R.string.tab_revision, R.string.revision_desc, R.string.coming_revision)
            }
            composable(Tab.PROGRESS.route) {
                PlaceholderScreen(R.string.tab_progress, R.string.progress_desc, R.string.coming_progress)
            }
            composable(Tab.SETTINGS.route) {
                SettingsScreen(
                    themeMode = themeMode,
                    onThemeModeChange = { mode -> scope.launch { settings.setThemeMode(mode) } },
                    onOpenLicenses = { navController.navigate(LICENSES_ROUTE) },
                )
            }
            composable(LICENSES_ROUTE) {
                LicensesScreen(onBack = { navController.popBackStack() })
            }
        }
    }
}
