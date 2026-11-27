package com.example.phoneusagetracker

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap

// ---------- ONE APP'S USAGE ----------

// packageName is the app's unique id on the phone (for example com.whatsapp).
// icon is empty for sample apps, and filled with the real icon for real apps.
data class AppUsage(
    val name: String,
    val minutes: Int,
    val color: Color,
    val packageName: String = name,
    val icon: ImageBitmap? = null
)

// SAMPLE DATA: used by previews only, never shown in the real app
val sampleApps = listOf(
    AppUsage("Instagram", 130, Color(0xFFE1306C)),
    AppUsage("WhatsApp", 105, Color(0xFF25A244)),
    AppUsage("YouTube", 55, Color(0xFFE53935)),
    AppUsage("Chrome", 40, Color(0xFF1E88E5)),
    AppUsage("Spotify", 25, Color(0xFF00A86B))
)

// Turns 130 into "2h 10m"
fun formatMinutes(minutes: Int): String {
    val h = minutes / 60
    val m = minutes % 60
    return if (h > 0) "${h}h ${m}m" else "${m}m"
}

// ---------- MY APP SETTINGS (saved on the phone) ----------

// Holds the tracking switch and the list of hidden apps.
// In the preview there is no saving (context is null).
class SettingsState(context: Context?) {
    private val prefs = context?.getSharedPreferences("app_settings", Context.MODE_PRIVATE)

    // true = the Usage tab is on, false = tracking is paused
    var trackingOn by mutableStateOf(prefs?.getBoolean("tracking_on", true) ?: true)
        private set

    // ids (package names) of apps the user chose to hide
    var hiddenApps by mutableStateOf<Set<String>>(
        prefs?.getStringSet("hidden_apps", emptySet())?.toSet() ?: emptySet()
    )
        private set

    fun setTracking(on: Boolean) {
        trackingOn = on
        prefs?.edit()?.putBoolean("tracking_on", on)?.apply()
    }

    fun setAppHidden(appId: String, hidden: Boolean) {
        hiddenApps = if (hidden) hiddenApps + appId else hiddenApps - appId
        prefs?.edit()?.putStringSet("hidden_apps", hiddenApps.toMutableSet())?.apply()
    }
}