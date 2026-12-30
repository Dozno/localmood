package com.lcdcode.moodcairns.ui

import android.net.Uri
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.lcdcode.moodcairns.data.entity.PromptSlot
import com.lcdcode.moodcairns.ui.about.AboutScreen
import com.lcdcode.moodcairns.ui.about.LicensesScreen
import com.lcdcode.moodcairns.ui.backup.BackupScreen
import com.lcdcode.moodcairns.ui.charts.ChartsScreen
import com.lcdcode.moodcairns.ui.entry.EntryScreen
import com.lcdcode.moodcairns.ui.history.HistoryScreen
import com.lcdcode.moodcairns.ui.home.HomeScreen
import com.lcdcode.moodcairns.ui.journal.JournalHistoryScreen
import com.lcdcode.moodcairns.ui.journal.JournalScreen
import com.lcdcode.moodcairns.ui.journal.JournalViewModel
import com.lcdcode.moodcairns.ui.scales.ScaleEditScreen
import com.lcdcode.moodcairns.ui.scales.ScaleListScreen
import com.lcdcode.moodcairns.ui.settings.ChangePinScreen
import com.lcdcode.moodcairns.ui.settings.PromptWindowEditScreen
import com.lcdcode.moodcairns.ui.settings.SettingsScreen
import com.lcdcode.moodcairns.ui.setup.SetupScreen
import com.lcdcode.moodcairns.ui.tags.TagEditScreen
import com.lcdcode.moodcairns.ui.tags.TagListScreen
import com.lcdcode.moodcairns.ui.theme.THEME_RETRO_RPG
import java.time.LocalDate

data class NotificationEntryArgs(val slot: String, val windowId: Long?)

object Routes {
    const val HOME = "home"
    const val HISTORY = "history"
    const val ENTRY = "entry"
    const val BACKUP = "backup"
    const val SCALES = "scales"
    const val SCALE_EDIT = "scale_edit"
    const val CHARTS = "charts"
    const val SETTINGS = "settings"
    const val WINDOW_EDIT = "window_edit"
    const val CHANGE_PIN = "change_pin"
    const val TAGS = "tags"
    const val TAG_EDIT = "tag_edit"
    const val ABOUT = "about"
    const val LICENSES = "licenses"
    const val JOURNAL = "journal"
    const val JOURNAL_HISTORY = "journal_history"
    const val SETUP = "setup"

    /** Today's page when [day] is null. */
    fun journal(day: LocalDate? = null) =
        "$JOURNAL?${JournalViewModel.ARG_DAY}=${day?.toString().orEmpty()}"
    fun scaleEdit(id: Long? = null) = "$SCALE_EDIT?scaleId=${id ?: 0L}"
    fun tagEdit(id: Long? = null, categoryId: String? = null) =
        "$TAG_EDIT?tagId=${id ?: 0L}&category=${Uri.encode(categoryId.orEmpty())}"
    fun windowEdit(id: Long? = null) = "$WINDOW_EDIT?windowId=${id ?: 0L}"

    fun entry(
        slot: PromptSlot = PromptSlot.MANUAL,
        windowId: Long? = null,
        recordedAt: Long? = null,
        entryId: Long? = null,
    ) = "$ENTRY?slot=${slot.name}&windowId=${windowId ?: -1L}&recordedAt=${recordedAt ?: -1L}&entryId=${entryId ?: -1L}&fromNotification=false"

    fun entryEdit(entryId: Long) = entry(entryId = entryId)

    fun entryFromArgs(args: NotificationEntryArgs) =
        "$ENTRY?slot=${args.slot}&windowId=${args.windowId ?: -1L}&recordedAt=-1&entryId=-1&fromNotification=true"
}

/** Strong ease-out shared by screen and navigation motion. */
private val AppEaseOut = CubicBezierEasing(0.23f, 1f, 0.32f, 1f)

@Composable
fun AppNav(
    modifier: Modifier = Modifier,
    setupCompleted: Boolean = true,
    designTheme: Int = THEME_RETRO_RPG,
    initialEntryArgs: NotificationEntryArgs? = null,
    onEntryArgsConsumed: () -> Unit = {},
) {
    val nav = rememberNavController()
    // The setup screen navigates to Home itself; keep the graph's start fixed for this composition.
    val startDestination = remember { if (setupCompleted) Routes.HOME else Routes.SETUP }
    val currentRoute = nav.currentBackStackEntryAsState().value?.destination?.route
    val showBottomBar = currentRoute in BottomBarRoutes

    fun navigateTab(route: String) {
        if (currentRoute == route) return
        nav.navigate(route) {
            popUpTo(Routes.HOME) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    LaunchedEffect(initialEntryArgs) {
        if (initialEntryArgs != null) {
            nav.navigate(Routes.entryFromArgs(initialEntryArgs))
            onEntryArgsConsumed()
        }
    }

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (showBottomBar) {
                AppBottomBar(
                    designTheme = designTheme,
                    currentRoute = currentRoute,
                    onTabSelected = { route -> navigateTab(route) },
                )
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = nav,
            startDestination = startDestination,
            modifier = Modifier
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding),
            enterTransition = {
                fadeIn(tween(180, easing = AppEaseOut)) +
                    slideInHorizontally(tween(200, easing = AppEaseOut)) { it / 24 }
            },
            exitTransition = {
                fadeOut(tween(120, easing = AppEaseOut))
            },
            popEnterTransition = {
                fadeIn(tween(180, easing = AppEaseOut)) +
                    slideInHorizontally(tween(200, easing = AppEaseOut)) { -it / 24 }
            },
            popExitTransition = {
                fadeOut(tween(120, easing = AppEaseOut))
            },
        ) {
            composable(Routes.SETUP) {
                SetupScreen(
                    onFinished = {
                        nav.navigate(Routes.HOME) {
                            popUpTo(Routes.SETUP) { inclusive = true }
                        }
                    },
                )
            }

            composable(Routes.HOME) {
                HomeScreen(
                    onLogNow = { nav.navigate(Routes.entry()) },
                    onHistory = { navigateTab(Routes.HISTORY) },
                    onBackup = { nav.navigate(Routes.BACKUP) },
                    onScales = { nav.navigate(Routes.SCALES) },
                    onTags = { nav.navigate(Routes.TAGS) },
                    onCharts = { navigateTab(Routes.CHARTS) },
                    onSettings = { navigateTab(Routes.SETTINGS) },
                    onAbout = { nav.navigate(Routes.ABOUT) },
                    onOpenJournal = { nav.navigate(Routes.journal()) },
                    onJournalHistory = { nav.navigate(Routes.JOURNAL_HISTORY) },
                )
            }

            composable(
                route = "${Routes.JOURNAL}?${JournalViewModel.ARG_DAY}={${JournalViewModel.ARG_DAY}}",
                arguments = listOf(
                    navArgument(JournalViewModel.ARG_DAY) {
                        type = NavType.StringType
                        defaultValue = ""
                    },
                ),
            ) {
                JournalScreen(onBack = { nav.popBackStack() })
            }

            composable(Routes.JOURNAL_HISTORY) {
                JournalHistoryScreen(
                    onBack = { nav.popBackStack() },
                    onOpenDay = { nav.navigate(Routes.journal(it)) },
                )
            }

            composable(Routes.ABOUT) {
                AboutScreen(
                    onBack = { nav.popBackStack() },
                    onLicenses = { nav.navigate(Routes.LICENSES) },
                )
            }

            composable(Routes.LICENSES) {
                LicensesScreen(onBack = { nav.popBackStack() })
            }

            composable(Routes.CHARTS) {
                ChartsScreen()
            }

            composable(Routes.SETTINGS) {
                SettingsScreen(
                    onAddWindow = { nav.navigate(Routes.windowEdit()) },
                    onEditWindow = { id -> nav.navigate(Routes.windowEdit(id)) },
                    onChangePin = { nav.navigate(Routes.CHANGE_PIN) },
                )
            }

            composable(
                route = "${Routes.WINDOW_EDIT}?windowId={windowId}",
                arguments = listOf(
                    navArgument("windowId") { type = NavType.LongType; defaultValue = 0L },
                ),
            ) {
                PromptWindowEditScreen(onBack = { nav.popBackStack() })
            }

            composable(Routes.CHANGE_PIN) {
                ChangePinScreen(onBack = { nav.popBackStack() })
            }

            composable(Routes.BACKUP) {
                BackupScreen(onBack = { nav.popBackStack() })
            }

            composable(Routes.SCALES) {
                ScaleListScreen(
                    onBack = { nav.popBackStack() },
                    onAdd = { nav.navigate(Routes.scaleEdit()) },
                    onEdit = { id -> nav.navigate(Routes.scaleEdit(id)) },
                )
            }

            composable(
                route = "${Routes.SCALE_EDIT}?scaleId={scaleId}",
                arguments = listOf(
                    navArgument("scaleId") { type = NavType.LongType; defaultValue = 0L },
                ),
            ) {
                ScaleEditScreen(onBack = { nav.popBackStack() })
            }

            composable(Routes.TAGS) {
                TagListScreen(
                    onBack = { nav.popBackStack() },
                    onAdd = { categoryId -> nav.navigate(Routes.tagEdit(categoryId = categoryId)) },
                    onEdit = { id -> nav.navigate(Routes.tagEdit(id)) },
                )
            }

            composable(
                route = "${Routes.TAG_EDIT}?tagId={tagId}&category={category}",
                arguments = listOf(
                    navArgument("tagId") { type = NavType.LongType; defaultValue = 0L },
                    navArgument("category") { type = NavType.StringType; defaultValue = "" },
                ),
            ) {
                TagEditScreen(onBack = { nav.popBackStack() })
            }

            composable(Routes.HISTORY) {
                HistoryScreen(
                    onAddPast = { nav.navigate(Routes.entry()) },
                    onEdit = { id -> nav.navigate(Routes.entryEdit(id)) },
                )
            }

            composable(
                route = "${Routes.ENTRY}?slot={slot}&windowId={windowId}&recordedAt={recordedAt}&entryId={entryId}&fromNotification={fromNotification}",
                arguments = listOf(
                    navArgument("slot") { type = NavType.StringType; defaultValue = PromptSlot.MANUAL.name },
                    navArgument("windowId") { type = NavType.LongType; defaultValue = -1L },
                    navArgument("recordedAt") { type = NavType.LongType; defaultValue = -1L },
                    navArgument("entryId") { type = NavType.LongType; defaultValue = -1L },
                    navArgument("fromNotification") { type = NavType.BoolType; defaultValue = false },
                ),
            ) {
                EntryScreen(
                    onBack = { nav.popBackStack() },
                    onSaved = { nav.popBackStack(Routes.HOME, inclusive = false) },
                    // Back from the journal then lands on Home, as after a plain save.
                    onSavedOpenJournal = { day ->
                        nav.popBackStack(Routes.HOME, inclusive = false)
                        nav.navigate(Routes.journal(day))
                    },
                )
            }
        }
    }
}
