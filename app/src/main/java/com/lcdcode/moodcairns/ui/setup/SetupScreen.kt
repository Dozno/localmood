package com.lcdcode.moodcairns.ui.setup

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.lcdcode.moodcairns.R
import com.lcdcode.moodcairns.ui.common.ThemeOptionCard
import com.lcdcode.moodcairns.ui.theme.THEME_EDITORIAL
import com.lcdcode.moodcairns.ui.theme.THEME_RETRO_RPG
import com.lcdcode.moodcairns.ui.theme.THEME_VIBRANT_DARK

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SetupScreen(
    onFinished: () -> Unit,
    viewModel: SetupViewModel = hiltViewModel(),
) {
    var name by rememberSaveable { mutableStateOf("") }
    val selectedTheme by viewModel.designTheme.collectAsStateWithLifecycle()
    val focusManager = LocalFocusManager.current

    val themes = listOf(
        Triple(
            stringResource(R.string.setup_theme_rpg),
            stringResource(R.string.setup_theme_rpg_desc),
            THEME_RETRO_RPG,
        ),
        Triple(
            stringResource(R.string.setup_theme_vibrant),
            stringResource(R.string.setup_theme_vibrant_desc),
            THEME_VIBRANT_DARK,
        ),
        Triple(
            stringResource(R.string.setup_theme_editorial),
            stringResource(R.string.setup_theme_editorial_desc),
            THEME_EDITORIAL,
        ),
    )

    val finish = {
        if (name.isNotBlank()) {
            viewModel.saveSetup(name, selectedTheme)
            onFinished()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.setup_title),
                        fontWeight = FontWeight.Bold,
                    )
                },
            )
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = stringResource(R.string.setup_heading),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = stringResource(R.string.setup_subtitle),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text(stringResource(R.string.setup_name_label)) },
                placeholder = { Text(stringResource(R.string.setup_name_placeholder)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.small,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(
                    onDone = {
                        focusManager.clearFocus()
                        finish()
                    },
                ),
            )

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = stringResource(R.string.setup_theme_heading),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                )
                Column(
                    modifier = Modifier.selectableGroup(),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    themes.forEach { (title, description, index) ->
                        ThemeOptionCard(
                            title = title,
                            description = description,
                            themeIndex = index,
                            selected = selectedTheme == index,
                            onClick = { viewModel.previewDesignTheme(index) },
                        )
                    }
                }
            }

            Button(
                onClick = finish,
                enabled = name.isNotBlank(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = if (selectedTheme == THEME_RETRO_RPG) {
                    RoundedCornerShape(2.dp)
                } else {
                    RoundedCornerShape(28.dp)
                },
            ) {
                Text(
                    text = stringResource(R.string.setup_get_started),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                )
            }
        }
    }
}
