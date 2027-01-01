package com.example.phoneusagetracker

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.media.ExifInterface
import android.net.Uri
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream
import java.util.UUID

// Saves and loads my data on the phone, inside the app's private folder
class Storage(context: Context) {
    private val appContext = context.applicationContext
    private val profileFile = File(context.filesDir, "profile.json")
    private val projectsFile = File(context.filesDir, "projects.json")
    private val imagesDir = File(context.filesDir, "images").apply { mkdirs() }
    private val prefs = context.getSharedPreferences("session", Context.MODE_PRIVATE)

    // ---------- PROFILE ----------

    fun loadProfile(): Profile? {
        if (!profileFile.exists()) return null
        return try {
            val json = JSONObject(profileFile.readText())
            Profile(
                name = json.optString("name"),
                email = json.optString("email"),
                university = json.optString("university"),
                course = json.optString("course"),
                semester = json.optString("semester"),
                bio = json.optString("bio"),
                studentId = json.optString("studentId"),
                showStudentId = json.optBoolean("showStudentId", false),
                photoFile = json.optString("photoFile"),
                passwordSalt = json.optString("passwordSalt"),
                passwordHash = json.optString("passwordHash")
            )
        } catch (e: Exception) {
            null
        }
    }

    fun saveProfile(profile: Profile) {
        try {
            val json = JSONObject()
            json.put("name", profile.name)
            json.put("email", profile.email)
            json.put("university", profile.university)
            json.put("course", profile.course)
            json.put("semester", profile.semester)
            json.put("bio", profile.bio)
            json.put("studentId", profile.studentId)
            json.put("showStudentId", profile.showStudentId)
            json.put("photoFile", profile.photoFile)
            json.put("passwordSalt", profile.passwordSalt)
            json.put("passwordHash", profile.passwordHash)
            profileFile.writeText(json.toString())
        } catch (e: Exception) {
            // If saving fails, the app keeps working with what is on screen
        }
    }

    // ---------- PROJECTS ----------

    fun loadProjects(): List<Project> {
        if (!projectsFile.exists()) return emptyList()
        return try {
            val array = JSONArray(projectsFile.readText())
            val result = ArrayList<Project>()
            for (i in 0 until array.length()) {
                val o = array.getJSONObject(i)

                val linksArray = o.optJSONArray("links") ?: JSONArray()
                val links = ArrayList<ProjectLink>()
                for (j in 0 until linksArray.length()) {
                    val l = linksArray.getJSONObject(j)
                    links.add(ProjectLink(label = l.optString("label"), url = l.optString("url")))
                }

                val tagsArray = o.optJSONArray("tags") ?: JSONArray()
                val tags = ArrayList<String>()
                for (j in 0 until tagsArray.length()) {
                    tags.add(tagsArray.getString(j))
                }

                result.add(
                    Project(
                        id = o.getString("id"),
                        title = o.optString("title"),
                        description = o.optString("description"),
                        status = o.optString("status", "In progress"),
                        links = links,
                        tags = tags,
                        startDate = o.optString("startDate"),
                        notes = o.optString("notes"),
                        photoFile = o.optString("photoFile"),
                        createdAt = o.optLong("createdAt", 0L)
                    )
                )
            }
            result
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun saveProjects(projects: List<Project>) {
        try {
            val array = JSONArray()
            for (p in projects) {
                val o = JSONObject()
                o.put("id", p.id)
                o.put("title", p.title)
                o.put("description", p.description)
                o.put("status", p.status)

                val linksArray = JSONArray()
                for (l in p.links) {
                    val lo = JSONObject()
                    lo.put("label", l.label)
                    lo.put("url", l.url)
                    linksArray.put(lo)
                }
                o.put("links", linksArray)

                val tagsArray = JSONArray()
                for (t in p.tags) tagsArray.put(t)
                o.put("tags", tagsArray)

                o.put("startDate", p.startDate)
                o.put("notes", p.notes)
                o.put("photoFile", p.photoFile)
                o.put("createdAt", p.createdAt)
                array.put(o)
            }
            projectsFile.writeText(array.toString())
        } catch (e: Exception) {
            // If saving fails, the app keeps working with what is on screen
        }
    }

    // ---------- PHOTOS ----------

    // Copies a photo I picked into the app's private folder, made smaller
    // (longest side 1024 pixels). Returns the file name, or null if it failed.
    fun saveImage(uri: Uri): String? {
        return try {
            val resolver = appContext.contentResolver

            // First look only at the size, so a huge photo does not fill the memory
            val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            resolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, bounds) }
            var sample = 1
            while (bounds.outWidth / sample > 2048 || bounds.outHeight / sample > 2048) {
                sample *= 2
            }

            val options = BitmapFactory.Options().apply { inSampleSize = sample }
            val decoded = resolver.openInputStream(uri)?.use {
                BitmapFactory.decodeStream(it, null, options)
            } ?: return null

            // Phones often store photos sideways, so read the rotation and fix it
            val rotation = resolver.openInputStream(uri)?.use { stream ->
                val orientation = ExifInterface(stream).getAttributeInt(
                    ExifInterface.TAG_ORIENTATION,
                    ExifInterface.ORIENTATION_NORMAL
                )
                when (orientation) {
                    ExifInterface.ORIENTATION_ROTATE_90 -> 90f
                    ExifInterface.ORIENTATION_ROTATE_180 -> 180f
                    ExifInterface.ORIENTATION_ROTATE_270 -> 270f
                    else -> 0f
                }
            } ?: 0f

            val longest = maxOf(decoded.width, decoded.height)
            val scale = if (longest > 1024) 1024f / longest else 1f
            val matrix = Matrix().apply {
                postRotate(rotation)
                postScale(scale, scale)
            }
            val finalBitmap = Bitmap.createBitmap(
                decoded, 0, 0, decoded.width, decoded.height, matrix, true
            )

            val name = "img_" + UUID.randomUUID().toString() + ".jpg"
            FileOutputStream(File(imagesDir, name)).use { out ->
                finalBitmap.compress(Bitmap.CompressFormat.JPEG, 85, out)
            }
            name
        } catch (e: Exception) {
            null
        }
    }

    fun loadImage(fileName: String): ImageBitmap? {
        if (fileName.isBlank()) return null
        return try {
            val file = File(imagesDir, fileName)
            if (file.exists()) {
                BitmapFactory.decodeFile(file.absolutePath)?.asImageBitmap()
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }

    fun deleteImage(fileName: String) {
        if (fileName.isBlank()) return
        try {
            File(imagesDir, fileName).delete()
        } catch (e: Exception) {
            // Nothing to do if the file cannot be deleted
        }
    }

    // ---------- SESSION ----------

    // Remembers whether I am logged in, so I do not log in every time
    fun isLoggedIn(): Boolean = prefs.getBoolean("logged_in", false)

    fun setLoggedIn(value: Boolean) {
        prefs.edit().putBoolean("logged_in", value).apply()
    }

    // ---------- BACKUP & EXPORT ----------

    fun exportBackupJson(
        profile: Profile?,
        projects: List<Project>,
        journalEntries: List<JournalEntry>,
        credentials: List<Credential>
    ): String {
        val root = JSONObject()
        root.put("version", 1)
        root.put("exportedAt", System.currentTimeMillis())

        if (profile != null) {
            val pObj = JSONObject()
            pObj.put("name", profile.name)
            pObj.put("email", profile.email)
            pObj.put("university", profile.university)
            pObj.put("course", profile.course)
            pObj.put("semester", profile.semester)
            pObj.put("bio", profile.bio)
            pObj.put("studentId", profile.studentId)
            pObj.put("showStudentId", profile.showStudentId)
            pObj.put("photoFile", profile.photoFile)
            root.put("profile", pObj)
        }

        val projArray = JSONArray()
        for (p in projects) {
            val o = JSONObject()
            o.put("id", p.id)
            o.put("title", p.title)
            o.put("description", p.description)
            o.put("status", p.status)
            val linksArray = JSONArray()
            for (l in p.links) {
                val lo = JSONObject()
                lo.put("label", l.label)
                lo.put("url", l.url)
                linksArray.put(lo)
            }
            o.put("links", linksArray)
            val tagsArray = JSONArray()
            for (t in p.tags) tagsArray.put(t)
            o.put("tags", tagsArray)
            o.put("startDate", p.startDate)
            o.put("notes", p.notes)
            o.put("photoFile", p.photoFile)
            o.put("createdAt", p.createdAt)
            projArray.put(o)
        }
        root.put("projects", projArray)

        val jArray = JSONArray()
        for (j in journalEntries) {
            val o = JSONObject()
            o.put("id", j.id)
            o.put("dateMillis", j.dateMillis)
            o.put("title", j.title)
            o.put("text", j.text)
            o.put("mood", j.mood)
            o.put("createdAt", j.createdAt)
            jArray.put(o)
        }
        root.put("journal", jArray)

        val cArray = JSONArray()
        for (c in credentials) {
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
            cArray.put(o)
        }
        root.put("credentials", cArray)

        return root.toString(2)
    }
}