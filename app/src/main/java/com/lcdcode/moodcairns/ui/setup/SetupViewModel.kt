package com.lcdcode.moodcairns.ui.setup

import androidx.lifecycle.ViewModel
import com.lcdcode.moodcairns.settings.UserSettings
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SetupViewModel @Inject constructor(
    private val userSettings: UserSettings,
) : ViewModel() {
    val userName = userSettings.userName
    val designTheme = userSettings.designTheme

    fun previewDesignTheme(themeIndex: Int) {
        userSettings.setDesignTheme(themeIndex)
    }

    fun saveSetup(name: String, themeIndex: Int) {
        userSettings.setUserName(name)
        userSettings.setDesignTheme(themeIndex)
        userSettings.setSetupCompleted(true)
    }
}
