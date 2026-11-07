package com.example.phoneusagetracker

import android.app.usage.UsageEvents
import android.app.usage.UsageStatsManager
import android.content.Context
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.core.graphics.drawable.toBitmap
import java.util.Calendar

// Colors given to apps (picked by the app's id, so an app keeps the same color)
private val palette = listOf(
    Color(0xFFE1306C), Color(0xFF25A244), Color(0xFFE53935), Color(0xFF1E88E5),
    Color(0xFF00A86B), Color(0xFFFFB74D), Color(0xFF7C4DFF), Color(0xFF00ACC1)
)

// Midnight at the start of today, in milliseconds
private fun startOfToday(): Long {
    val cal = Calendar.getInstance()
    cal.set(Calendar.HOUR_OF_DAY, 0)
    cal.set(Calendar.MINUTE, 0)
    cal.set(Calendar.SECOND, 0)
    cal.set(Calendar.MILLISECOND, 0)
    return cal.timeInMillis
}

// Reads today's usage. Returns an empty list if anything goes wrong
// (for example if Usage Access was just turned off), so the app never crashes.
fun loadTodayUsage(context: Context): List<AppUsage> {
    return try {
        readUsage(context)
    } catch (e: Exception) {
        emptyList()
    }
}

private fun readUsage(context: Context): List<AppUsage> {
    val usageManager = context.getSystemService(Context.USAGE_STATS_SERVICE) as UsageStatsManager
    val start = startOfToday()
    val end = System.currentTimeMillis()

    // Android keeps a log of events like "app came to the front" and "app went away".
    // We add up the time between those two events for each app.
    val events = usageManager.queryEvents(start, end)
    val event = UsageEvents.Event()
    val cameToFront = HashMap<String, Long>()
    val totalMillis = HashMap<String, Long>()

    while (events.hasNextEvent()) {
        events.getNextEvent(event)
        val pkg = event.packageName
        if (event.eventType == UsageEvents.Event.ACTIVITY_RESUMED) {
            cameToFront[pkg] = event.timeStamp
        } else if (event.eventType == UsageEvents.Event.ACTIVITY_PAUSED) {
            val startedAt = cameToFront.remove(pkg)
            if (startedAt != null) {
                totalMillis[pkg] = (totalMillis[pkg] ?: 0L) + (event.timeStamp - startedAt)
            }
        }
    }

    // An app that is still on the screen right now
    for ((pkg, startedAt) in cameToFront) {
        totalMillis[pkg] = (totalMillis[pkg] ?: 0L) + (end - startedAt)
    }

    val packageManager = context.packageManager
    val result = ArrayList<AppUsage>()

    for ((pkg, millis) in totalMillis) {
        val minutes = (millis / 60000L).toInt()
        if (minutes <= 0) continue                         // hide apps with 0 minutes
        if (pkg == context.packageName) continue           // skip this app itself
        if (packageManager.getLaunchIntentForPackage(pkg) == null) continue  // skip system parts

        try {
            val info = packageManager.getApplicationInfo(pkg, 0)
            val name = packageManager.getApplicationLabel(info).toString()
            val icon = packageManager.getApplicationIcon(info).toBitmap(96, 96).asImageBitmap()
            val color = palette[(pkg.hashCode() and 0x7fffffff) % palette.size]
            result.add(
                AppUsage(
                    name = name,
                    minutes = minutes,
                    color = color,
                    packageName = pkg,
                    icon = icon
                )
            )
        } catch (e: Exception) {
            // If one app cannot be read, skip it and carry on
        }
    }

    return result.sortedByDescending { it.minutes }
}