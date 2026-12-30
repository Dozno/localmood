package com.lcdcode.moodcairns.ui.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Label
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lcdcode.moodcairns.R
import com.lcdcode.moodcairns.ui.common.pressScale

@Immutable
data class HomeActions(
    val onLogNow: () -> Unit,
    val onHistory: () -> Unit,
    val onBackup: () -> Unit,
    val onScales: () -> Unit,
    val onTags: () -> Unit,
    val onCharts: () -> Unit,
    val onSettings: () -> Unit,
    val onAbout: () -> Unit,
    val onOpenJournal: () -> Unit,
    val onJournalHistory: () -> Unit,
)

private fun initialFor(name: String, fallback: String): String {
    val trimmed = name.trim()
    return if (trimmed.isEmpty()) {
        fallback.take(1).uppercase()
    } else {
        trimmed.take(1).uppercase()
    }
}

// ---------------------------------------------------------------------------------------------
// Retro RPG — chunky monochrome command menu with a framed "player" plate.
// ---------------------------------------------------------------------------------------------

@Composable
internal fun RetroHomeLayout(
    displayName: String,
    journalEnabled: Boolean,
    backupReminderDue: Boolean,
    actions: HomeActions,
    onDismissReminder: () -> Unit,
) {
    val scheme = MaterialTheme.colorScheme
    val appName = stringResource(R.string.app_name)
    val initial = initialFor(displayName, appName)
    val shape = RoundedCornerShape(2.dp)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(scheme.background)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState()),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = appName,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Black,
                )
                Text(
                    text = stringResource(R.string.home_tagline),
                    style = MaterialTheme.typography.bodySmall,
                    color = scheme.onSurfaceVariant,
                )
            }
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(shape)
                    .background(scheme.primary)
                    .border(2.dp, scheme.primary, shape),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = initial,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Black,
                    color = scheme.onPrimary,
                )
            }
        }
        HorizontalDivider(thickness = 2.dp, color = scheme.outline)

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            if (backupReminderDue) {
                RetroReminderCard(onOpen = actions.onBackup, onDismiss = onDismissReminder)
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(2.dp, scheme.outline, shape)
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = displayName.ifBlank { appName },
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Black,
                    textAlign = TextAlign.Center,
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = null,
                        tint = scheme.primary,
                        modifier = Modifier.size(12.dp),
                    )
                    Text(
                        text = stringResource(R.string.home_tagline),
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center,
                    )
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = null,
                        tint = scheme.primary,
                        modifier = Modifier.size(12.dp),
                    )
                }
            }

            val ctaSource = remember { MutableInteractionSource() }
            Button(
                onClick = actions.onLogNow,
                modifier = Modifier
                    .pressScale(ctaSource)
                    .fillMaxWidth()
                    .height(62.dp),
                shape = shape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = scheme.primary,
                    contentColor = scheme.onPrimary,
                ),
                border = BorderStroke(2.dp, scheme.primary),
                interactionSource = ctaSource,
                contentPadding = PaddingValues(horizontal = 16.dp),
            ) {
                Text(
                    text = stringResource(R.string.home_log_mood),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 1.sp,
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                RetroActionButton(
                    icon = Icons.Filled.History,
                    label = stringResource(R.string.home_mood_history),
                    onClick = actions.onHistory,
                    modifier = Modifier.weight(1f).height(88.dp),
                )
                RetroActionButton(
                    icon = Icons.Filled.BarChart,
                    label = stringResource(R.string.home_charts),
                    onClick = actions.onCharts,
                    modifier = Modifier.weight(1f).height(88.dp),
                )
            }
            if (journalEnabled) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    RetroActionButton(
                        icon = Icons.Filled.Edit,
                        label = stringResource(R.string.home_open_journal),
                        onClick = actions.onOpenJournal,
                        modifier = Modifier.weight(1f).height(88.dp),
                    )
                    RetroActionButton(
                        icon = Icons.Filled.History,
                        label = stringResource(R.string.journal_history_title),
                        onClick = actions.onJournalHistory,
                        modifier = Modifier.weight(1f).height(88.dp),
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(shape)
                    .border(2.dp, scheme.outline, shape),
            ) {
                RetroMenuRow(
                    icon = Icons.Filled.Save,
                    label = stringResource(R.string.home_backup),
                    onClick = actions.onBackup,
                )
                HorizontalDivider(thickness = 1.dp, color = scheme.outline)
                RetroMenuRow(
                    icon = Icons.Filled.Tune,
                    label = stringResource(R.string.home_scales),
                    onClick = actions.onScales,
                )
                HorizontalDivider(thickness = 1.dp, color = scheme.outline)
                RetroMenuRow(
                    icon = Icons.Filled.Label,
                    label = stringResource(R.string.home_tags),
                    onClick = actions.onTags,
                )
                HorizontalDivider(thickness = 1.dp, color = scheme.outline)
                RetroMenuRow(
                    icon = Icons.Filled.Settings,
                    label = stringResource(R.string.home_settings),
                    onClick = actions.onSettings,
                )
                HorizontalDivider(thickness = 1.dp, color = scheme.outline)
                RetroMenuRow(
                    icon = Icons.Filled.Info,
                    label = stringResource(R.string.home_about),
                    onClick = actions.onAbout,
                )
            }
            Spacer(Modifier.height(8.dp))
        }
    }
}

@Composable
private fun RetroActionButton(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val scheme = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(2.dp)
    val source = remember { MutableInteractionSource() }
    Column(
        modifier = modifier
            .pressScale(source, pressedScale = 0.98f)
            .clip(shape)
            .background(scheme.surface)
            .border(2.dp, scheme.outline, shape)
            .clickable(
                interactionSource = source,
                indication = LocalIndication.current,
                role = Role.Button,
                onClick = onClick,
            )
            .padding(horizontal = 10.dp, vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = scheme.onSurface,
            modifier = Modifier.size(20.dp),
        )
        Spacer(Modifier.height(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun RetroMenuRow(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
) {
    val scheme = MaterialTheme.colorScheme
    val source = remember { MutableInteractionSource() }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(
                interactionSource = source,
                indication = LocalIndication.current,
                role = Role.Button,
                onClick = onClick,
            )
            .padding(horizontal = 14.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = scheme.onSurface,
            modifier = Modifier.size(20.dp),
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f),
        )
        Icon(
            imageVector = Icons.Filled.ChevronRight,
            contentDescription = null,
            tint = scheme.onSurfaceVariant,
            modifier = Modifier.size(18.dp),
        )
    }
}

@Composable
private fun RetroReminderCard(onOpen: () -> Unit, onDismiss: () -> Unit) {
    val scheme = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(2.dp)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(scheme.primaryContainer)
            .border(2.dp, scheme.outline, shape)
            .clickable(onClick = onOpen)
            .padding(start = 16.dp, top = 14.dp, end = 16.dp, bottom = 4.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(
            text = stringResource(R.string.home_backup_reminder_title),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Black,
            color = scheme.onPrimaryContainer,
        )
        Text(
            text = stringResource(R.string.home_backup_reminder_body),
            style = MaterialTheme.typography.bodyMedium,
            color = scheme.onPrimaryContainer,
        )
        TextButton(onClick = onDismiss, modifier = Modifier.align(Alignment.End)) {
            Text(stringResource(R.string.home_backup_reminder_dismiss))
        }
    }
}

// ---------------------------------------------------------------------------------------------
// Vibrant Dark Dashboard — floating dark dock, greeting header, colour-blocked bento cards.
// ---------------------------------------------------------------------------------------------

@Composable
internal fun VibrantHomeLayout(
    displayName: String,
    journalEnabled: Boolean,
    backupReminderDue: Boolean,
    actions: HomeActions,
    onDismissReminder: () -> Unit,
) {
    val scheme = MaterialTheme.colorScheme
    val appName = stringResource(R.string.app_name)
    val initial = initialFor(displayName, appName)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(scheme.background)
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        scheme.primary.copy(alpha = 0.20f),
                        scheme.background,
                        scheme.background,
                    ),
                ),
            ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(rememberScrollState()),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 20.dp, end = 20.dp, top = 14.dp, bottom = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    Text(
                        text = if (displayName.isBlank()) {
                            appName
                        } else {
                            stringResource(R.string.home_greeting, displayName)
                        },
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = stringResource(R.string.home_tagline),
                        style = MaterialTheme.typography.bodyMedium,
                        color = scheme.onSurfaceVariant,
                    )
                }
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(CircleShape)
                        .background(scheme.primary),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = initial,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = scheme.onPrimary,
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                if (backupReminderDue) {
                    VibrantReminderCard(onOpen = actions.onBackup, onDismiss = onDismissReminder)
                }

                val ctaSource = remember { MutableInteractionSource() }
                Row(
                    modifier = Modifier
                        .pressScale(ctaSource, pressedScale = 0.98f)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(28.dp))
                        .background(scheme.primary)
                        .clickable(
                            interactionSource = ctaSource,
                            indication = LocalIndication.current,
                            role = Role.Button,
                            onClick = actions.onLogNow,
                        )
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Text(
                            text = stringResource(R.string.home_log_mood),
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Black,
                            color = scheme.onPrimary,
                        )
                        Text(
                            text = stringResource(R.string.entry_title_new),
                            style = MaterialTheme.typography.bodyMedium,
                            color = scheme.onPrimary.copy(alpha = 0.78f),
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(CircleShape)
                            .background(scheme.onPrimary.copy(alpha = 0.14f)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = scheme.onPrimary,
                            modifier = Modifier.size(22.dp),
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    VibrantCard(
                        icon = Icons.Filled.History,
                        label = stringResource(R.string.home_mood_history),
                        onClick = actions.onHistory,
                        container = scheme.secondary,
                        content = scheme.onSecondary,
                        modifier = Modifier.weight(1f).height(116.dp),
                    )
                    VibrantCard(
                        icon = Icons.Filled.BarChart,
                        label = stringResource(R.string.home_charts),
                        onClick = actions.onCharts,
                        container = scheme.surfaceVariant,
                        content = scheme.onSurface,
                        modifier = Modifier.weight(1f).height(116.dp),
                    )
                }

                if (journalEnabled) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        VibrantCard(
                            icon = Icons.Filled.Edit,
                            label = stringResource(R.string.home_open_journal),
                            onClick = actions.onOpenJournal,
                            container = scheme.surfaceVariant,
                            content = scheme.onSurface,
                            modifier = Modifier.weight(1f).height(116.dp),
                        )
                        VibrantCard(
                            icon = Icons.Filled.History,
                            label = stringResource(R.string.journal_history_title),
                            onClick = actions.onJournalHistory,
                            container = scheme.surfaceVariant,
                            content = scheme.onSurface,
                            modifier = Modifier.weight(1f).height(116.dp),
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    VibrantCard(
                        icon = Icons.Filled.Save,
                        label = stringResource(R.string.home_backup),
                        onClick = actions.onBackup,
                        container = scheme.surfaceVariant,
                        content = scheme.onSurface,
                        modifier = Modifier.weight(1f).height(116.dp),
                    )
                    VibrantCard(
                        icon = Icons.Filled.Tune,
                        label = stringResource(R.string.home_scales),
                        onClick = actions.onScales,
                        container = scheme.surfaceVariant,
                        content = scheme.onSurface,
                        modifier = Modifier.weight(1f).height(116.dp),
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    VibrantCard(
                        icon = Icons.Filled.Label,
                        label = stringResource(R.string.home_tags),
                        onClick = actions.onTags,
                        container = scheme.surfaceVariant,
                        content = scheme.onSurface,
                        modifier = Modifier.weight(1f).height(116.dp),
                    )
                    VibrantCard(
                        icon = Icons.Filled.Settings,
                        label = stringResource(R.string.home_settings),
                        onClick = actions.onSettings,
                        container = scheme.surfaceVariant,
                        content = scheme.onSurface,
                        modifier = Modifier.weight(1f).height(116.dp),
                    )
                }

                VibrantWideRow(
                    icon = Icons.Filled.Info,
                    label = stringResource(R.string.home_about),
                    onClick = actions.onAbout,
                )
                Spacer(Modifier.height(20.dp))
            }
        }
    }
}

@Composable
private fun VibrantCard(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    container: Color,
    content: Color,
    modifier: Modifier = Modifier,
) {
    val source = remember { MutableInteractionSource() }
    Column(
        modifier = modifier
            .pressScale(source, pressedScale = 0.98f)
            .clip(RoundedCornerShape(24.dp))
            .background(container)
            .clickable(
                interactionSource = source,
                indication = LocalIndication.current,
                role = Role.Button,
                onClick = onClick,
            )
            .padding(14.dp),
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(content.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = content,
                    modifier = Modifier.size(20.dp),
                )
            }
            Icon(
                imageVector = Icons.Filled.ChevronRight,
                contentDescription = null,
                tint = content.copy(alpha = 0.65f),
                modifier = Modifier.size(18.dp),
            )
        }
        Text(
            text = label,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            color = content,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun VibrantWideRow(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
) {
    val scheme = MaterialTheme.colorScheme
    val source = remember { MutableInteractionSource() }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(scheme.surfaceVariant)
            .clickable(
                interactionSource = source,
                indication = LocalIndication.current,
                role = Role.Button,
                onClick = onClick,
            )
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = scheme.onSurfaceVariant,
            modifier = Modifier.size(20.dp),
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium,
            color = scheme.onSurface,
            modifier = Modifier.weight(1f),
        )
        Icon(
            imageVector = Icons.Filled.ChevronRight,
            contentDescription = null,
            tint = scheme.onSurfaceVariant,
            modifier = Modifier.size(18.dp),
        )
    }
}

@Composable
private fun VibrantReminderCard(onOpen: () -> Unit, onDismiss: () -> Unit) {
    val scheme = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(24.dp)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(scheme.primary.copy(alpha = 0.16f))
            .border(1.dp, scheme.primary.copy(alpha = 0.6f), shape)
            .clickable(onClick = onOpen)
            .padding(start = 16.dp, top = 14.dp, end = 16.dp, bottom = 4.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(
            text = stringResource(R.string.home_backup_reminder_title),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = scheme.onSurface,
        )
        Text(
            text = stringResource(R.string.home_backup_reminder_body),
            style = MaterialTheme.typography.bodyMedium,
            color = scheme.onSurfaceVariant,
        )
        TextButton(onClick = onDismiss, modifier = Modifier.align(Alignment.End)) {
            Text(stringResource(R.string.home_backup_reminder_dismiss))
        }
    }
}

// ---------------------------------------------------------------------------------------------
// Editorial Minimalist — oversized serif masthead, outlined card grid, typographic index.
// ---------------------------------------------------------------------------------------------

@Composable
internal fun EditorialHomeLayout(
    displayName: String,
    journalEnabled: Boolean,
    backupReminderDue: Boolean,
    actions: HomeActions,
    onDismissReminder: () -> Unit,
) {
    val scheme = MaterialTheme.colorScheme
    val appName = stringResource(R.string.app_name)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(scheme.background)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = appName,
                style = MaterialTheme.typography.labelMedium,
                color = scheme.onSurfaceVariant,
            )
            Text(
                text = displayName.ifBlank { appName },
                style = MaterialTheme.typography.displaySmall,
                fontWeight = FontWeight.Medium,
            )
            Text(
                text = stringResource(R.string.home_tagline),
                style = MaterialTheme.typography.bodyLarge,
                color = scheme.onSurfaceVariant,
            )
        }

        if (backupReminderDue) {
            EditorialReminderCard(onOpen = actions.onBackup, onDismiss = onDismissReminder)
        }

        val ctaSource = remember { MutableInteractionSource() }
        Button(
            onClick = actions.onLogNow,
            modifier = Modifier
                .pressScale(ctaSource)
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = scheme.primary,
                contentColor = scheme.onPrimary,
            ),
            interactionSource = ctaSource,
            contentPadding = PaddingValues(horizontal = 20.dp),
        ) {
            Text(
                text = stringResource(R.string.home_log_mood),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Start,
            )
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                modifier = Modifier.size(20.dp),
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                EditorialCard(
                    icon = Icons.Filled.History,
                    label = stringResource(R.string.home_mood_history),
                    onClick = actions.onHistory,
                    modifier = Modifier.weight(1f).height(112.dp),
                )
                EditorialCard(
                    icon = Icons.Filled.BarChart,
                    label = stringResource(R.string.home_charts),
                    onClick = actions.onCharts,
                    modifier = Modifier.weight(1f).height(112.dp),
                )
            }
            if (journalEnabled) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    EditorialCard(
                        icon = Icons.Filled.Edit,
                        label = stringResource(R.string.home_open_journal),
                        onClick = actions.onOpenJournal,
                        modifier = Modifier.weight(1f).height(112.dp),
                    )
                    EditorialCard(
                        icon = Icons.Filled.History,
                        label = stringResource(R.string.journal_history_title),
                        onClick = actions.onJournalHistory,
                        modifier = Modifier.weight(1f).height(112.dp),
                    )
                }
            }
        }

        Text(
            text = stringResource(R.string.home_more),
            style = MaterialTheme.typography.labelMedium,
            color = scheme.onSurfaceVariant,
        )

        Column(modifier = Modifier.fillMaxWidth()) {
            HorizontalDivider(color = scheme.outline)
            EditorialIndexRow(label = stringResource(R.string.home_backup), onClick = actions.onBackup)
            HorizontalDivider(color = scheme.outline)
            EditorialIndexRow(label = stringResource(R.string.home_scales), onClick = actions.onScales)
            HorizontalDivider(color = scheme.outline)
            EditorialIndexRow(label = stringResource(R.string.home_tags), onClick = actions.onTags)
            HorizontalDivider(color = scheme.outline)
            EditorialIndexRow(label = stringResource(R.string.home_settings), onClick = actions.onSettings)
            HorizontalDivider(color = scheme.outline)
            EditorialIndexRow(label = stringResource(R.string.home_about), onClick = actions.onAbout)
            HorizontalDivider(color = scheme.outline)
        }
    }
}

@Composable
private fun EditorialCard(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val scheme = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(14.dp)
    val source = remember { MutableInteractionSource() }
    Column(
        modifier = modifier
            .pressScale(source, pressedScale = 0.98f)
            .clip(shape)
            .background(scheme.surface)
            .border(1.dp, scheme.outline, shape)
            .clickable(
                interactionSource = source,
                indication = LocalIndication.current,
                role = Role.Button,
                onClick = onClick,
            )
            .padding(14.dp),
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = scheme.onSurface,
                modifier = Modifier.size(20.dp),
            )
            Icon(
                imageVector = Icons.Filled.ChevronRight,
                contentDescription = null,
                tint = scheme.onSurfaceVariant,
                modifier = Modifier.size(16.dp),
            )
        }
        Text(
            text = label,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun EditorialIndexRow(
    label: String,
    onClick: () -> Unit,
) {
    val scheme = MaterialTheme.colorScheme
    val source = remember { MutableInteractionSource() }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(
                interactionSource = source,
                indication = LocalIndication.current,
                role = Role.Button,
                onClick = onClick,
            )
            .padding(vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium,
            color = scheme.onSurface,
            modifier = Modifier.weight(1f),
        )
        Icon(
            imageVector = Icons.Filled.ChevronRight,
            contentDescription = null,
            tint = scheme.onSurfaceVariant,
            modifier = Modifier.size(18.dp),
        )
    }
}

@Composable
private fun EditorialReminderCard(onOpen: () -> Unit, onDismiss: () -> Unit) {
    val scheme = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(8.dp)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(scheme.surface)
            .border(1.dp, scheme.outline, shape)
            .clickable(onClick = onOpen)
            .padding(start = 16.dp, top = 14.dp, end = 16.dp, bottom = 4.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(
            text = stringResource(R.string.home_backup_reminder_title),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
        )
        Text(
            text = stringResource(R.string.home_backup_reminder_body),
            style = MaterialTheme.typography.bodyMedium,
            color = scheme.onSurfaceVariant,
        )
        TextButton(onClick = onDismiss, modifier = Modifier.align(Alignment.End)) {
            Text(stringResource(R.string.home_backup_reminder_dismiss))
        }
    }
}
