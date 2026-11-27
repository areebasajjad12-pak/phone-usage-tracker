package com.example.phoneusagetracker

import java.security.MessageDigest
import java.security.SecureRandom

// Everything about me that is shown on the profile card
data class Profile(
    val name: String = "",
    val email: String = "",
    val university: String = "",
    val course: String = "",
    val semester: String = "",
    val bio: String = "",
    val studentId: String = "",
    val showStudentId: Boolean = false,
    val photoFile: String = "",
    // Used to check the password at login. The password itself is never saved.
    val passwordSalt: String = "",
    val passwordHash: String = ""
)

// ---------- PROJECTS ----------

// A link on a project, for example label "GitHub" and url "https://github.com/..."
data class ProjectLink(
    val label: String = "",
    val url: String = ""
)

data class Project(
    val id: String,
    val title: String,
    val description: String = "",
    val photoFile: String = "",
    val status: String = "In progress",
    val links: List<ProjectLink> = emptyList(),
    val tags: List<String> = emptyList(),
    val startDate: String = "",      // free text, for example "Oct 2026"
    val notes: String = "",
    val createdAt: Long = 0L
)

val projectStatuses = listOf("Idea", "In progress", "Done")

// ---------- HELPERS ----------

private val emailPattern = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

fun isValidEmail(email: String): Boolean = emailPattern.matches(email.trim())

// A random piece of text mixed into the password before it is scrambled
fun newSalt(): String {
    val bytes = ByteArray(16)
    SecureRandom().nextBytes(bytes)
    return bytes.joinToString("") { "%02x".format(it) }
}

// Scrambles the password so the real one never has to be stored
fun hashPassword(password: String, salt: String): String {
    val digest = MessageDigest.getInstance("SHA-256")
    val bytes = digest.digest((salt + password).toByteArray())
    return bytes.joinToString("") { "%02x".format(it) }
}

// "Student Name" becomes "SN"
fun initialsOf(name: String): String {
    return name.trim()
        .split(" ")
        .filter { it.isNotBlank() }
        .take(2)
        .joinToString("") { it.first().uppercase() }
        .ifBlank { "?" }
}