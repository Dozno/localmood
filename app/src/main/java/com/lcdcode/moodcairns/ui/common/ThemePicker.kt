package com.lcdcode.moodcairns.ui.common

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.lcdcode.moodcairns.ui.theme.THEME_EDITORIAL
import com.lcdcode.moodcairns.ui.theme.THEME_RETRO_RPG
import com.lcdcode.moodcairns.ui.theme.THEME_VIBRANT_DARK

/**
 * Selectable theme card with a tiny wireframe preview of that theme's layout, shared by
 * first-run Setup and Settings > Personalization.
 */
@Composable
fun ThemeOptionCard(
    title: String,
    description: String,
    themeIndex: Int,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val source = remember { MutableInteractionSource() }
    val shape = MaterialTheme.shapes.medium
    val containerColor by animateColorAsState(
        targetValue = if (selected) {
            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
        } else {
            MaterialTheme.colorScheme.surface
        },
        animationSpec = tween(durationMillis = 160, easing = FastOutSlowInEasing),
    )
    val borderColor by animateColorAsState(
        targetValue = if (selected) {
            MaterialTheme.colorScheme.primary
        } else {
            MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)
        },
        animationSpec = tween(durationMillis = 160, easing = FastOutSlowInEasing),
    )

    Row(
        modifier = modifier
            .pressScale(source, pressedScale = 0.985f)
            .fillMaxWidth()
            .clip(shape)
            .background(containerColor)
            .border(
                width = if (selected) 2.dp else 1.dp,
                color = borderColor,
                shape = shape,
            )
            .selectable(
                selected = selected,
                interactionSource = source,
                indication = LocalIndication.current,
                role = Role.RadioButton,
                onClick = onClick,
            )
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        ThemePreview(themeIndex = themeIndex)
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(3.dp),
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Icon(
            imageVector = if (selected) {
                Icons.Filled.CheckCircle
            } else {
                Icons.Outlined.RadioButtonUnchecked
            },
            contentDescription = null,
            tint = if (selected) {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            },
            modifier = Modifier.size(22.dp),
        )
    }
}

@Composable
private fun ThemePreview(themeIndex: Int) {
    val frameShape = RoundedCornerShape(8.dp)
    val background = when (themeIndex) {
        THEME_RETRO_RPG -> Color.White
        THEME_VIBRANT_DARK -> Color(0xFF0A0A0A)
        THEME_EDITORIAL -> Color(0xFFF3F4F6)
        else -> Color.White
    }
    Box(
        modifier = Modifier
            .width(74.dp)
            .height(54.dp)
            .clip(frameShape)
            .background(background)
            .border(1.dp, Color(0xFF808080).copy(alpha = 0.35f), frameShape)
            .padding(7.dp),
    ) {
        when (themeIndex) {
            THEME_RETRO_RPG -> Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Box(
                    Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                        .background(Color.Black, RectangleShape),
                )
                Box(
                    Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .border(1.5.dp, Color.Black, RectangleShape),
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(3.dp),
                ) {
                    Box(
                        Modifier
                            .weight(1f)
                            .height(8.dp)
                            .background(Color.Black, RectangleShape),
                    )
                    Box(
                        Modifier
                            .weight(1f)
                            .height(8.dp)
                            .border(1.dp, Color.Black, RectangleShape),
                    )
                }
            }

            THEME_VIBRANT_DARK -> Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Box(
                        Modifier
                            .weight(1.2f)
                            .height(20.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(Color(0xFFFF4500)),
                    )
                    Box(
                        Modifier
                            .weight(1f)
                            .height(20.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(Color(0xFF2563EB)),
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Box(
                        Modifier
                            .weight(1f)
                            .height(10.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(Color(0xFF2A2A30)),
                    )
                    Box(
                        Modifier
                            .weight(1f)
                            .height(10.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(Color(0xFF2A2A30)),
                    )
                }
            }

            else -> Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Box(
                    Modifier
                        .width(34.dp)
                        .height(6.dp)
                        .background(Color(0xFF18181B)),
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Box(
                        Modifier
                            .weight(1f)
                            .height(14.dp)
                            .border(1.dp, Color(0xFFC4C4CC), RoundedCornerShape(3.dp)),
                    )
                    Box(
                        Modifier
                            .weight(1f)
                            .height(14.dp)
                            .border(1.dp, Color(0xFFC4C4CC), RoundedCornerShape(3.dp)),
                    )
                }
                Box(
                    Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(Color(0xFF18181B)),
                )
            }
        }
    }
}
