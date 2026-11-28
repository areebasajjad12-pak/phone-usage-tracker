package com.example.phoneusagetracker

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.UUID

// The five moods I can pick for an entry
val journalMoods = listOf("😄", "🙂", "😐", "😔", "😤")

data class JournalEntry(
    val id: String,
    val dateMillis: Long,        // the day the entry is about (midnight)
    val title: String = "",
    val text: String,
    val mood: String = "",
    val createdAt: Long = 0L
)

// ---------- DATE HELPERS ----------

// Midnight at the start of the day that contains this moment
fun startOfDay(millis: Long): Long {
    val cal = Calendar.getInstance()
    cal.timeInMillis = millis
    cal.set(Calendar.HOUR_OF_DAY, 0)
    cal.set(Calendar.MINUTE, 0)
    cal.set(Calendar.SECOND, 0)
    cal.set(Calendar.MILLISECOND, 0)
    return cal.timeInMillis
}

// The day that is `days` days before or after (use a negative number for before)
fun addDays(millis: Long, days: Int): Long {
    val cal = Calendar.getInstance()
    cal.timeInMillis = millis
    cal.add(Calendar.DAY_OF_YEAR, days)
    return startOfDay(cal.timeInMillis)
}

// For example "Fri, 27 Nov 2026"
fun formatDate(millis: Long): String {
    return SimpleDateFormat("EEE, d MMM yyyy", Locale.getDefault()).format(Date(millis))
}

// ---------- SAMPLE ENTRIES (previews only, never shown in the real app) ----------

val sampleJournal = listOf(
    JournalEntry(
        id = "j1",
        dateMillis = startOfDay(System.currentTimeMillis()),
        title = "A good study day",
        text = "Finished my notes and made real progress on the project. Felt focused.",
        mood = "😄",
        createdAt = 3
    ),
    JournalEntry(
        id = "j2",
        dateMillis = addDays(System.currentTimeMillis(), -1),
        title = "",
        text = "Slow day. Too much time on my phone, so I want to do better tomorrow.",
        mood = "😐",
        createdAt = 2
    ),
    JournalEntry(
        id = "j3",
        dateMillis = addDays(System.currentTimeMillis(), -3),
        title = "Group meeting",
        text = "We planned the next steps. I will handle the design part.",
        mood = "🙂",
        createdAt = 1
    )
)

// ---------- MY JOURNAL (saved on the phone) ----------

// Holds the journal entries. Screens read from here.
// In previews, context is null and nothing is saved.
class JournalState(context: Context?, previewEntries: List<JournalEntry>? = null) {
    private val file: File? = context?.let { File(it.filesDir, "journal.json") }

    var entries by mutableStateOf<List<JournalEntry>>(previewEntries ?: load())
        private set

    // Newest day first
    private fun sorted(list: List<JournalEntry>): List<JournalEntry> {
        return list.sortedWith(
            compareByDescending<JournalEntry> { it.dateMillis }.thenByDescending { it.createdAt }
        )
    }

    private fun load(): List<JournalEntry> {
        val f = file ?: return emptyList()
        if (!f.exists()) return emptyList()
        return try {
            val array = JSONArray(f.readText())
            val result = ArrayList<JournalEntry>()
            for (i in 0 until array.length()) {
                val o = array.getJSONObject(i)
                result.add(
                    JournalEntry(
                        id = o.getString("id"),
                        dateMillis = o.optLong("dateMillis", 0L),
                        title = o.optString("title"),
                        text = o.optString("text"),
                        mood = o.optString("mood"),
                        createdAt = o.optLong("createdAt", 0L)
                    )
                )
            }
            sorted(result)
        } catch (e: Exception) {
            emptyList()
        }
    }

    private fun persist() {
        val f = file ?: return
        try {
            val array = JSONArray()
            for (e in entries) {
                val o = JSONObject()
                o.put("id", e.id)
                o.put("dateMillis", e.dateMillis)
                o.put("title", e.title)
                o.put("text", e.text)
                o.put("mood", e.mood)
                o.put("createdAt", e.createdAt)
                array.put(o)
            }
            f.writeText(array.toString())
        } catch (e: Exception) {
            // If saving fails, the app keeps working with what is on screen
        }
    }

    // Adds a new entry (existingId is null) or updates one. Returns an error or null.
    fun save(
        existingId: String?,
        dateMillis: Long,
        title: String,
        text: String,
        mood: String
    ): String? {
        if (text.isBlank()) return "Please write something in your entry."

        val old = entries.firstOrNull { it.id == existingId }
        val entry = JournalEntry(
            id = existingId ?: UUID.randomUUID().toString(),
            dateMillis = startOfDay(dateMillis),
            title = title.trim(),
            text = text.trim(),
            mood = mood,
            createdAt = old?.createdAt ?: System.currentTimeMillis()
        )

        entries = sorted(
            if (old == null) entries + entry
            else entries.map { if (it.id == existingId) entry else it }
        )
        persist()
        return null
    }

    fun delete(id: String) {
        entries = entries.filter { it.id != id }
        persist()
    }

    // How many entries are from today or the six days before
    fun countLast7Days(): Int {
        val from = addDays(System.currentTimeMillis(), -6)
        return entries.count { it.dateMillis >= from }
    }
}