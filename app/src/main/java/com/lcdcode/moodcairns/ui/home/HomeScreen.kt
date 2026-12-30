package com.lcdcode.moodcairns.ui.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.lcdcode.moodcairns.ui.theme.THEME_EDITORIAL
import com.lcdcode.moodcairns.ui.theme.THEME_VIBRANT_DARK

@Composable
fun HomeScreen(
    onLogNow: () -> Unit,
    onHistory: () -> Unit,
    onBackup: () -> Unit,
    onScales: () -> Unit,
    onTags: () -> Unit,
    onCharts: () -> Unit,
    onSettings: () -> Unit,
    onAbout: () -> Unit,
    onOpenJournal: () -> Unit,
    onJournalHistory: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val journalEnabled by viewModel.journalEnabled.collectAsStateWithLifecycle()
    val backupReminderDue by viewModel.backupReminderDue.collectAsStateWithLifecycle()
    val userName by viewModel.userName.collectAsStateWithLifecycle()
    val designTheme by viewModel.designTheme.collectAsStateWithLifecycle()

    // The app can sit in the background for days; re-check the reminder on every resume.
    LifecycleResumeEffect(Unit) {
        viewModel.refreshBackupReminder()
        onPauseOrDispose {}
    }

    val actions = HomeActions(
        onLogNow = onLogNow,
        onHistory = onHistory,
        onBackup = onBackup,
        onScales = onScales,
        onTags = onTags,
        onCharts = onCharts,
        onSettings = onSettings,
        onAbout = onAbout,
        onOpenJournal = onOpenJournal,
        onJournalHistory = onJournalHistory,
    )

    when (designTheme) {
        THEME_VIBRANT_DARK -> VibrantHomeLayout(
            displayName = userName,
            journalEnabled = journalEnabled,
            backupReminderDue = backupReminderDue,
            actions = actions,
            onDismissReminder = viewModel::dismissBackupReminder,
        )
        THEME_EDITORIAL -> EditorialHomeLayout(
            displayName = userName,
            journalEnabled = journalEnabled,
            backupReminderDue = backupReminderDue,
            actions = actions,
            onDismissReminder = viewModel::dismissBackupReminder,
        )
        else -> RetroHomeLayout(
            displayName = userName,
            journalEnabled = journalEnabled,
            backupReminderDue = backupReminderDue,
            actions = actions,
            onDismissReminder = viewModel::dismissBackupReminder,
        )
    }
}
