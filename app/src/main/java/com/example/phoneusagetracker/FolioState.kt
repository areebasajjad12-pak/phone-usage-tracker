package com.example.phoneusagetracker

import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.ImageBitmap
import java.util.UUID

// Holds my profile, projects and login state. Screens read from here.
// In previews, storage is null and nothing is saved.
class FolioState(
    private val storage: Storage?,
    previewProfile: Profile? = null,
    previewProjects: List<Project>? = null
) {

    var profile by mutableStateOf<Profile?>(previewProfile ?: storage?.loadProfile())
        private set

    var loggedIn by mutableStateOf(previewProfile != null || (storage?.isLoggedIn() ?: false))
        private set

    var projects by mutableStateOf<List<Project>>(
        previewProjects ?: storage?.loadProjects() ?: emptyList()
    )
        private set

    // Each function below returns an error message, or null when it worked

    fun createAccount(name: String, email: String, password: String): String? {
        if (profile != null) return "An account already exists on this phone. Please log in."
        if (name.isBlank()) return "Please enter your name."
        if (!isValidEmail(email)) return "Please enter a valid email address."
        if (password.length < 6) return "The password needs at least 6 characters."

        val salt = newSalt()
        val created = Profile(
            name = name.trim(),
            email = email.trim().lowercase(),
            passwordSalt = salt,
            passwordHash = hashPassword(password, salt)
        )
        storage?.saveProfile(created)
        storage?.setLoggedIn(true)
        profile = created
        loggedIn = true
        return null
    }

    fun login(email: String, password: String): String? {
        val saved = profile ?: return "No account on this phone yet. Please create one."
        if (!isValidEmail(email)) return "Please enter a valid email address."
        if (password.isEmpty()) return "Please enter your password."

        val sameEmail = saved.email == email.trim().lowercase()
        val samePassword = hashPassword(password, saved.passwordSalt) == saved.passwordHash
        if (!sameEmail || !samePassword) return "Email or password is not correct."

        storage?.setLoggedIn(true)
        loggedIn = true
        return null
    }

    fun logout() {
        storage?.setLoggedIn(false)
        loggedIn = false
    }

    fun updateProfile(
        name: String,
        email: String,
        university: String,
        course: String,
        semester: String,
        bio: String,
        studentId: String,
        showStudentId: Boolean
    ): String? {
        val current = profile ?: return "No profile found."
        if (name.isBlank()) return "Please enter your name."
        if (!isValidEmail(email)) return "Please enter a valid email address."

        val updated = current.copy(
            name = name.trim(),
            email = email.trim().lowercase(),
            university = university.trim(),
            course = course.trim(),
            semester = semester.trim(),
            bio = bio.trim(),
            studentId = studentId.trim(),
            showStudentId = showStudentId
        )
        storage?.saveProfile(updated)
        profile = updated
        return null
    }

    // ---------- PHOTOS ----------

    fun loadImage(fileName: String): ImageBitmap? = storage?.loadImage(fileName)

    // Saves a picked photo and returns its file name (or null if it failed)
    fun savePhoto(uri: Uri): String? = storage?.saveImage(uri)

    // Throws away a photo file that is no longer needed
    fun discardPhoto(fileName: String) {
        storage?.deleteImage(fileName)
    }

    // Sets the profile photo right away. Returns an error message, or null when it worked.
    fun setProfilePhoto(uri: Uri): String? {
        val current = profile ?: return "No profile found."
        val newFile = storage?.saveImage(uri)
            ?: return "Could not use that photo. Please try another one."
        storage?.deleteImage(current.photoFile)
        val updated = current.copy(photoFile = newFile)
        storage?.saveProfile(updated)
        profile = updated
        return null
    }

    fun removeProfilePhoto() {
        val current = profile ?: return
        storage?.deleteImage(current.photoFile)
        val updated = current.copy(photoFile = "")
        storage?.saveProfile(updated)
        profile = updated
    }

    // ---------- PROJECTS ----------

    // Adds a new project (existingId is null) or updates one. Returns an error or null.
    fun saveProject(
        existingId: String?,
        title: String,
        description: String,
        status: String,
        links: List<ProjectLink>,
        tagsText: String,
        startDate: String,
        notes: String,
        photoFile: String
    ): String? {
        if (title.isBlank()) return "Please enter a project title."

        // Keep only links that have an address, and give them a name if missing
        val cleanLinks = links
            .filter { it.url.isNotBlank() }
            .map {
                ProjectLink(
                    label = it.label.trim().ifBlank { "Link" },
                    url = it.url.trim()
                )
            }
        for (link in cleanLinks) {
            if (!link.url.startsWith("http://") && !link.url.startsWith("https://")) {
                return "Links must start with http:// or https://"
            }
        }

        val tags = tagsText.split(",")
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .distinct()

        val old = projects.firstOrNull { it.id == existingId }
        val project = Project(
            id = existingId ?: UUID.randomUUID().toString(),
            title = title.trim(),
            description = description.trim(),
            status = status,
            links = cleanLinks,
            tags = tags,
            startDate = startDate.trim(),
            notes = notes.trim(),
            photoFile = photoFile,
            createdAt = old?.createdAt ?: System.currentTimeMillis()
        )

        // If the photo was changed or removed, delete the old photo file
        if (old != null && old.photoFile.isNotBlank() && old.photoFile != photoFile) {
            storage?.deleteImage(old.photoFile)
        }

        projects = if (old == null) {
            listOf(project) + projects      // newest first
        } else {
            projects.map { if (it.id == existingId) project else it }
        }
        storage?.saveProjects(projects)
        return null
    }

    fun deleteProject(id: String) {
        val old = projects.firstOrNull { it.id == id }
        if (old != null) storage?.deleteImage(old.photoFile)
        projects = projects.filter { it.id != id }
        storage?.saveProjects(projects)
    }

    fun exportBackupJson(journalEntries: List<JournalEntry>, credentials: List<Credential>): String {
        return storage?.exportBackupJson(profile, projects, journalEntries, credentials)
            ?: ""
    }
}