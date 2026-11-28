package com.example.phoneusagetracker

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.util.UUID

const val KIND_ACHIEVEMENT = "Achievement"
const val KIND_CERTIFICATE = "Certificate"

// One achievement or one certificate
data class Credential(
    val id: String,
    val kind: String,              // KIND_ACHIEVEMENT or KIND_CERTIFICATE
    val title: String,
    val issuer: String = "",       // who gave it, for example an organisation
    val date: String = "",         // free text, for example "Mar 2026"
    val description: String = "",
    val link: String = "",
    val photoFile: String = "",
    val createdAt: Long = 0L
)

// SAMPLE DATA: used by previews only, never shown in the real app
val sampleCredentials = listOf(
    Credential(
        id = "c1",
        kind = KIND_CERTIFICATE,
        title = "Sample certificate",
        issuer = "Sample Academy",
        date = "Mar 2026",
        description = "A short note about what this certificate covers.",
        link = "https://example.com",
        createdAt = 3
    ),
    Credential(
        id = "c2",
        kind = KIND_CERTIFICATE,
        title = "Another certificate",
        issuer = "Sample Institute",
        date = "Jan 2026",
        createdAt = 2
    ),
    Credential(
        id = "c3",
        kind = KIND_ACHIEVEMENT,
        title = "Sample achievement",
        issuer = "My University",
        date = "Nov 2026",
        description = "Won a small competition.",
        createdAt = 1
    )
)

// Holds my achievements and certificates. Screens read from here.
// In previews, context is null and nothing is saved.
// deleteImage is called to throw away a photo file that is no longer needed.
class CredentialState(
    context: Context?,
    previewItems: List<Credential>? = null,
    private val deleteImage: (String) -> Unit = {}
) {
    private val file: File? = context?.let { File(it.filesDir, "credentials.json") }

    var items by mutableStateOf<List<Credential>>(previewItems ?: load())
        private set

    private fun load(): List<Credential> {
        val f = file ?: return emptyList()
        if (!f.exists()) return emptyList()
        return try {
            val array = JSONArray(f.readText())
            val result = ArrayList<Credential>()
            for (i in 0 until array.length()) {
                val o = array.getJSONObject(i)
                result.add(
                    Credential(
                        id = o.getString("id"),
                        kind = o.optString("kind", KIND_ACHIEVEMENT),
                        title = o.optString("title"),
                        issuer = o.optString("issuer"),
                        date = o.optString("date"),
                        description = o.optString("description"),
                        link = o.optString("link"),
                        photoFile = o.optString("photoFile"),
                        createdAt = o.optLong("createdAt", 0L)
                    )
                )
            }
            result.sortedByDescending { it.createdAt }
        } catch (e: Exception) {
            emptyList()
        }
    }

    private fun persist() {
        val f = file ?: return
        try {
            val array = JSONArray()
            for (c in items) {
                val o = JSONObject()
                o.put("id", c.id)
                o.put("kind", c.kind)
                o.put("title", c.title)
                o.put("issuer", c.issuer)
                o.put("date", c.date)
                o.put("description", c.description)
                o.put("link", c.link)
                o.put("photoFile", c.photoFile)
                o.put("createdAt", c.createdAt)
                array.put(o)
            }
            f.writeText(array.toString())
        } catch (e: Exception) {
            // If saving fails, the app keeps working with what is on screen
        }
    }

    // Adds a new item (existingId is null) or updates one. Returns an error or null.
    fun save(
        existingId: String?,
        kind: String,
        title: String,
        issuer: String,
        date: String,
        description: String,
        link: String,
        photoFile: String
    ): String? {
        if (title.isBlank()) return "Please enter a title."
        val cleanLink = link.trim()
        if (cleanLink.isNotEmpty() &&
            !cleanLink.startsWith("http://") && !cleanLink.startsWith("https://")
        ) {
            return "The link must start with http:// or https://"
        }

        val old = items.firstOrNull { it.id == existingId }
        val item = Credential(
            id = existingId ?: UUID.randomUUID().toString(),
            kind = kind,
            title = title.trim(),
            issuer = issuer.trim(),
            date = date.trim(),
            description = description.trim(),
            link = cleanLink,
            photoFile = photoFile,
            createdAt = old?.createdAt ?: System.currentTimeMillis()
        )

        // If the photo was changed or removed, delete the old photo file
        if (old != null && old.photoFile.isNotBlank() && old.photoFile != photoFile) {
            deleteImage(old.photoFile)
        }

        items = if (old == null) {
            listOf(item) + items          // newest first
        } else {
            items.map { if (it.id == existingId) item else it }
        }
        persist()
        return null
    }

    fun delete(id: String) {
        val old = items.firstOrNull { it.id == id }
        if (old != null) deleteImage(old.photoFile)
        items = items.filter { it.id != id }
        persist()
    }
}
