package com.lcdcode.moodcairns.ui

import androidx.annotation.StringRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.lcdcode.moodcairns.R
import com.lcdcode.moodcairns.ui.theme.THEME_EDITORIAL
import com.lcdcode.moodcairns.ui.theme.THEME_VIBRANT_DARK

private data class BottomTab(
    val route: String,
    @StringRes val labelRes: Int,
    val icon: ImageVector,
)

private val BottomTabs = listOf(
    BottomTab(Routes.HOME, R.string.nav_home, Icons.Filled.Home),
    BottomTab(Routes.HISTORY, R.string.nav_history, Icons.Filled.History),
    BottomTab(Routes.CHARTS, R.string.home_charts, Icons.Filled.BarChart),
    BottomTab(Routes.SETTINGS, R.string.home_settings, Icons.Filled.Settings),
)

/** Top-level pages reachable from the bottom panel. */
val BottomBarRoutes: Set<String> = BottomTabs.mapTo(linkedSetOf()) { it.route }

/** Bottom panel, restyled per design theme so each design reads as its own system. */
@Composable
fun AppBottomBar(
    designTheme: Int,
    currentRoute: String?,
    onTabSelected: (String) -> Unit,
) {
    when (designTheme) {
        THEME_VIBRANT_DARK -> VibrantBottomBar(currentRoute, onTabSelected)
        THEME_EDITORIAL -> EditorialBottomBar(currentRoute, onTabSelected)
        else -> RetroBottomBar(currentRoute, onTabSelected)
    }
}

@Composable
private fun RetroBottomBar(currentRoute: String?, onTabSelected: (String) -> Unit) {
    val scheme = MaterialTheme.colorScheme
    Surface(color = scheme.background, contentColor = scheme.onBackground) {
        Column(Modifier.fillMaxWidth().navigationBarsPadding()) {
            HorizontalDivider(thickness = 2.dp, color = scheme.outline)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 6.dp, vertical = 6.dp)
                    .height(58.dp)
                    .selectableGroup(),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                BottomTabs.forEach { tab ->
                    val selected = currentRoute == tab.route
                    val background by animateColorAsState(
                        targetValue = if (selected) scheme.primary else Color.Transparent,
                        animationSpec = tween(durationMillis = 140, easing = FastOutSlowInEasing),
                    )
                    val foreground by animateColorAsState(
                        targetValue = if (selected) scheme.onPrimary else scheme.onBackground,
                        animationSpec = tween(durationMillis = 140, easing = FastOutSlowInEasing),
                    )
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(2.dp))
                            .background(background)
                            .border(
                                width = if (selected) 2.dp else 1.dp,
                                color = if (selected) scheme.primary else scheme.outline.copy(alpha = 0.45f),
                                shape = RoundedCornerShape(2.dp),
                            )
                            .selectable(
                                selected = selected,
                                role = Role.Tab,
                                onClick = { onTabSelected(tab.route) },
                            ),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                    ) {
                        Icon(
                            imageVector = tab.icon,
                            contentDescription = null,
                            tint = foreground,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = stringResource(tab.labelRes),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = foreground,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            textAlign = TextAlign.Center,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun VibrantBottomBar(currentRoute: String?, onTabSelected: (String) -> Unit) {
    val scheme = MaterialTheme.colorScheme
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 14.dp, vertical = 10.dp),
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(30.dp),
            color = scheme.surfaceVariant,
            contentColor = scheme.onSurfaceVariant,
            border = BorderStroke(1.dp, scheme.outline.copy(alpha = 0.7f)),
            shadowElevation = 10.dp,
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(66.dp)
                    .padding(6.dp)
                    .selectableGroup(),
                horizontalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                BottomTabs.forEach { tab ->
                    val selected = currentRoute == tab.route
                    // Active tab is a bright pill on the floating dark dock.
                    val background by animateColorAsState(
                        targetValue = if (selected) scheme.onSurface else Color.Transparent,
                        animationSpec = tween(durationMillis = 160, easing = FastOutSlowInEasing),
                    )
                    val foreground by animateColorAsState(
                        targetValue = if (selected) scheme.background else scheme.onSurfaceVariant,
                        animationSpec = tween(durationMillis = 160, easing = FastOutSlowInEasing),
                    )
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(24.dp))
                            .background(background)
                            .selectable(
                                selected = selected,
                                role = Role.Tab,
                                onClick = { onTabSelected(tab.route) },
                            ),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                    ) {
                        Icon(
                            imageVector = tab.icon,
                            contentDescription = null,
                            tint = foreground,
                            modifier = Modifier.size(21.dp),
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = stringResource(tab.labelRes),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                            color = foreground,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            textAlign = TextAlign.Center,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun EditorialBottomBar(currentRoute: String?, onTabSelected: (String) -> Unit) {
    val scheme = MaterialTheme.colorScheme
    Surface(color = scheme.surface, contentColor = scheme.onSurface) {
        Column(Modifier.fillMaxWidth().navigationBarsPadding()) {
            HorizontalDivider(thickness = 1.dp, color = scheme.outline)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .padding(horizontal = 8.dp)
                    .selectableGroup(),
            ) {
                BottomTabs.forEach { tab ->
                    val selected = currentRoute == tab.route
                    val foreground by animateColorAsState(
                        targetValue = if (selected) scheme.onSurface else scheme.onSurfaceVariant,
                        animationSpec = tween(durationMillis = 140, easing = FastOutSlowInEasing),
                    )
                    val underline = animateFloatAsState(
                        targetValue = if (selected) 1f else 0f,
                        animationSpec = tween(durationMillis = 160, easing = FastOutSlowInEasing),
                    )
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .selectable(
                                selected = selected,
                                role = Role.Tab,
                                onClick = { onTabSelected(tab.route) },
                            ),
                        contentAlignment = Alignment.Center,
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                        ) {
                            Text(
                                text = stringResource(tab.labelRes),
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                                color = foreground,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Spacer(Modifier.height(6.dp))
                            Box(
                                modifier = Modifier
                                    .width(24.dp)
                                    .height(2.dp)
                                    .graphicsLayer {
                                        scaleX = underline.value
                                        alpha = underline.value
                                    }
                                    .background(scheme.primary),
                            )
                        }
                    }
                }
            }
        }
    }
}
