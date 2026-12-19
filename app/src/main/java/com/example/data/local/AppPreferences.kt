package com.example.data.local

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class TeacherSettings(
    val englishAccentCode: String = "en-US",
    val reminderEnabled: Boolean = false,
    val reminderHour: Int = 19,
    val reminderMinute: Int = 0,
    val musicEnabled: Boolean = true,
    val musicTrackId: String = "calm_keys",
    val musicVolume: Float = 0.35f
)

class AppPreferences(context: Context) {
    private val prefs = context.applicationContext.getSharedPreferences(
        "gaurs_teacher_prefs",
        Context.MODE_PRIVATE
    )

    private val _settings = MutableStateFlow(read())
    val settings: StateFlow<TeacherSettings> = _settings.asStateFlow()

    private fun read(): TeacherSettings = TeacherSettings(
        englishAccentCode = prefs.getString(KEY_ACCENT, "en-US") ?: "en-US",
        reminderEnabled = prefs.getBoolean(KEY_REMINDER_ENABLED, false),
        reminderHour = prefs.getInt(KEY_REMINDER_HOUR, 19),
        reminderMinute = prefs.getInt(KEY_REMINDER_MINUTE, 0),
        musicEnabled = prefs.getBoolean(KEY_MUSIC_ENABLED, true),
        musicTrackId = prefs.getString(KEY_MUSIC_TRACK, "calm_keys") ?: "calm_keys",
        musicVolume = prefs.getFloat(KEY_MUSIC_VOLUME, 0.35f)
    )

    fun setEnglishAccent(localeTag: String) {
        prefs.edit().putString(KEY_ACCENT, localeTag).apply()
        _settings.value = read()
    }

    fun setReminder(enabled: Boolean, hour: Int, minute: Int) {
        prefs.edit()
            .putBoolean(KEY_REMINDER_ENABLED, enabled)
            .putInt(KEY_REMINDER_HOUR, hour.coerceIn(0, 23))
            .putInt(KEY_REMINDER_MINUTE, minute.coerceIn(0, 59))
            .apply()
        _settings.value = read()
    }

    fun setMusicEnabled(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_MUSIC_ENABLED, enabled).apply()
        _settings.value = read()
    }

    fun setMusicTrack(trackId: String) {
        prefs.edit().putString(KEY_MUSIC_TRACK, trackId).apply()
        _settings.value = read()
    }

    fun setMusicVolume(volume: Float) {
        prefs.edit().putFloat(KEY_MUSIC_VOLUME, volume.coerceIn(0f, 1f)).apply()
        _settings.value = read()
    }

    companion object {
        private const val KEY_ACCENT = "english_accent_code"
        private const val KEY_REMINDER_ENABLED = "reminder_enabled"
        private const val KEY_REMINDER_HOUR = "reminder_hour"
        private const val KEY_REMINDER_MINUTE = "reminder_minute"
        private const val KEY_MUSIC_ENABLED = "music_enabled"
        private const val KEY_MUSIC_TRACK = "music_track_id"
        private const val KEY_MUSIC_VOLUME = "music_volume"
    }
}
