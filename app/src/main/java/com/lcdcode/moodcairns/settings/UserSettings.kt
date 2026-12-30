package com.lcdcode.moodcairns.settings

import android.content.SharedPreferences
import androidx.core.content.edit
import com.lcdcode.moodcairns.di.LockPrefs
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserSettings @Inject constructor(@LockPrefs private val prefs: SharedPreferences) {

    private val _userName = MutableStateFlow(prefs.getString(KEY_USER_NAME, DEFAULT_USER_NAME).orEmpty())
    val userName: StateFlow<String> = _userName.asStateFlow()

    private val _designTheme = MutableStateFlow(prefs.getInt(KEY_DESIGN_THEME, DEFAULT_DESIGN_THEME))
    val designTheme: StateFlow<Int> = _designTheme.asStateFlow()

    private val _setupCompleted = MutableStateFlow(prefs.getBoolean(KEY_SETUP_COMPLETED, DEFAULT_SETUP_COMPLETED))
    val setupCompleted: StateFlow<Boolean> = _setupCompleted.asStateFlow()

    fun setUserName(name: String) {
        val trimmed = name.trim()
        prefs.edit { putString(KEY_USER_NAME, trimmed) }
        _userName.value = trimmed
    }

    fun setDesignTheme(themeIndex: Int) {
        prefs.edit { putInt(KEY_DESIGN_THEME, themeIndex) }
        _designTheme.value = themeIndex
    }

    fun setSetupCompleted(completed: Boolean) {
        prefs.edit { putBoolean(KEY_SETUP_COMPLETED, completed) }
        _setupCompleted.value = completed
    }

    companion object {
        internal const val KEY_USER_NAME = "user_name"
        internal const val KEY_DESIGN_THEME = "design_theme"
        internal const val KEY_SETUP_COMPLETED = "setup_completed"
        const val DEFAULT_USER_NAME = ""
        const val DEFAULT_DESIGN_THEME = 0
        const val DEFAULT_SETUP_COMPLETED = false
    }
}
