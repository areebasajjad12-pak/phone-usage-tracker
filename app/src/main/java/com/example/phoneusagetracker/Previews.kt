package com.example.phoneusagetracker

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview

// These only show screens inside Android Studio. They are not part of the real app.

private val previewProfile = Profile(
    name = "Student Name",
    email = "student@example.com",
    university = "Your University",
    course = "Your Course",
    semester = "Semester 1",
    bio = "A short line about me."
)

private val previewProjects = listOf(
    Project(
        id = "1",
        title = "Sample project one",
        description = "A short description of what this project does and why I built it.",
        status = "In progress",
        links = listOf(
            ProjectLink("GitHub", "https://github.com/example/one"),
            ProjectLink("Live demo", "https://example.com")
        ),
        tags = listOf("Kotlin", "Compose"),
        startDate = "Oct 2026",
        notes = "Still to do: finish the settings screen."
    ),
    Project(
        id = "2",
        title = "Sample project two",
        description = "Another example.",
        status = "Done",
        tags = listOf("React", "Go")
    ),
    Project(id = "3", title = "Sample idea", status = "Idea")
)

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "1 Welcome Light")
@Composable
fun WelcomePreview() {
    AppTheme(darkTheme = false) { WelcomeScreen(onStart = {}) }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "2 Login Light")
@Composable
fun LoginPreview() {
    AppTheme(darkTheme = false) { LoginScreen(onLogin = { _, _ -> null }, onCreateAccount = {}) }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "3 Create account Light")
@Composable
fun SignupPreview() {
    AppTheme(darkTheme = false) { SignupScreen(onSubmit = { _, _, _ -> null }, onLogin = {}) }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "4 Home Light")
@Composable
fun HomePreview() {
    AppTheme(darkTheme = false) {
        FolioApp(
            state = remember { FolioState(null, previewProfile, previewProjects) },
            accessGranted = true,
            onOpenUsageSettings = {},
            onLogout = {}
        )
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "5 Edit profile Light")
@Composable
fun EditProfilePreview() {
    AppTheme(darkTheme = false) {
        GradientBackground(brush = innerBrush) {
            EditProfileScreen(
                state = remember { FolioState(null, previewProfile) },
                onBack = {}
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "6 Settings Light")
@Composable
fun SettingsPreview() {
    AppTheme(darkTheme = false) {
        GradientBackground(brush = innerBrush) {
            SettingsScreen(
                state = remember { FolioState(null, previewProfile) },
                settings = remember { SettingsState(null) },
                journalEntries = sampleJournal,
                credentials = sampleCredentials,
                apps = sampleApps,
                onBack = {},
                onEditProfile = {},
                onManagePermission = {},
                onLogout = {}
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "7 Usage tab Light")
@Composable
fun UsageTabPreview() {
    AppTheme(darkTheme = false) {
        GradientBackground(brush = innerBrush) {
            UsageTab(
                accessGranted = true,
                trackingOn = true,
                apps = sampleApps,
                hiddenApps = emptySet(),
                loading = false,
                onRefresh = {},
                onOpenUsageSettings = {},
                onGoToSettings = {}
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "8 Usage access needed Light")
@Composable
fun UsageAccessNeededPreview() {
    AppTheme(darkTheme = false) {
        GradientBackground(brush = innerBrush) {
            UsageAccessNeeded(onOpenSettings = {})
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "9 Projects list Light")
@Composable
fun ProjectsListPreview() {
    AppTheme(darkTheme = false) {
        GradientBackground(brush = innerBrush) {
            ProjectsTab(projects = previewProjects, onAdd = {}, onOpen = {})
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "10 Projects empty Light")
@Composable
fun ProjectsEmptyPreview() {
    AppTheme(darkTheme = false) {
        GradientBackground(brush = innerBrush) {
            ProjectsTab(projects = emptyList(), onAdd = {}, onOpen = {})
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "11 Project details Light")
@Composable
fun ProjectDetailPreview() {
    AppTheme(darkTheme = false) {
        GradientBackground(brush = innerBrush) {
            ProjectDetailScreen(
                project = previewProjects.first(),
                onBack = {},
                onEdit = {},
                onDelete = {}
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "12 Project form Light")
@Composable
fun ProjectFormPreview() {
    AppTheme(darkTheme = false) {
        GradientBackground(brush = innerBrush) {
            ProjectFormScreen(
                existing = null,
                state = remember { FolioState(null, previewProfile) },
                onDone = {}
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "13 Journal list Light")
@Composable
fun JournalListPreview() {
    AppTheme(darkTheme = false) {
        GradientBackground(brush = innerBrush) {
            JournalTab(entries = sampleJournal, onAdd = {}, onOpen = {})
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "14 Journal empty Light")
@Composable
fun JournalEmptyPreview() {
    AppTheme(darkTheme = false) {
        GradientBackground(brush = innerBrush) {
            JournalTab(entries = emptyList(), onAdd = {}, onOpen = {})
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "15 Journal entry Light")
@Composable
fun JournalDetailPreview() {
    AppTheme(darkTheme = false) {
        GradientBackground(brush = innerBrush) {
            JournalDetailScreen(
                entry = sampleJournal.first(),
                onBack = {},
                onEdit = {},
                onDelete = {}
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "16 Journal form Light")
@Composable
fun JournalFormPreview() {
    AppTheme(darkTheme = false) {
        GradientBackground(brush = innerBrush) {
            JournalFormScreen(
                existing = null,
                journal = remember { JournalState(null, sampleJournal) },
                onDone = {}
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "17 More: certificates Light")
@Composable
fun MoreCertificatesPreview() {
    AppTheme(darkTheme = false) {
        GradientBackground(brush = innerBrush) {
            MoreTab(
                items = sampleCredentials,
                kind = KIND_CERTIFICATE,
                onKindChange = {},
                onAdd = {},
                onOpen = {}
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "18 More: empty Light")
@Composable
fun MoreEmptyPreview() {
    AppTheme(darkTheme = false) {
        GradientBackground(brush = innerBrush) {
            MoreTab(
                items = emptyList(),
                kind = KIND_ACHIEVEMENT,
                onKindChange = {},
                onAdd = {},
                onOpen = {}
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "19 Certificate details Light")
@Composable
fun CredentialDetailPreview() {
    AppTheme(darkTheme = false) {
        GradientBackground(brush = innerBrush) {
            CredentialDetailScreen(
                item = sampleCredentials.first(),
                onBack = {},
                onEdit = {},
                onDelete = {}
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "20 Certificate form Light")
@Composable
fun CredentialFormPreview() {
    AppTheme(darkTheme = false) {
        GradientBackground(brush = innerBrush) {
            CredentialFormScreen(
                existing = null,
                kind = KIND_CERTIFICATE,
                state = remember { FolioState(null, previewProfile) },
                creds = remember { CredentialState(null, sampleCredentials) },
                onDone = {}
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "21 Home empty Light")
@Composable
fun HomeEmptyPreview() {
    AppTheme(darkTheme = false) {
        GradientBackground(brush = innerBrush) {
            HomeTab(
                state = remember { FolioState(null, previewProfile) },
                projects = emptyList(),
                entries = emptyList(),
                apps = emptyList(),
                accessGranted = false,
                trackingOn = true,
                phoneTimeText = "—",
                onEditProfile = {},
                onOpenProject = {},
                onOpenEntry = {},
                onSeeProjects = {},
                onSeeJournal = {},
                onSeeUsage = {},
                onAddProject = {},
                onAddEntry = {}
            )
        }
    }
}

@Preview(
    showBackground = true,
    widthDp = 360,
    heightDp = 720,
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES,
    name = "22 Home Dark"
)
@Composable
fun HomeDarkPreview() {
    AppTheme(darkTheme = true) {
        FolioApp(
            state = remember { FolioState(null, previewProfile, previewProjects) },
            accessGranted = true,
            onOpenUsageSettings = {},
            onLogout = {}
        )
    }
}

@Preview(
    showBackground = true,
    widthDp = 360,
    heightDp = 720,
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES,
    name = "23 Settings Dark"
)
@Composable
fun SettingsDarkPreview() {
    AppTheme(darkTheme = true) {
        GradientBackground(brush = innerBrush) {
            SettingsScreen(
                state = remember { FolioState(null, previewProfile) },
                settings = remember { SettingsState(null) },
                journalEntries = sampleJournal,
                credentials = sampleCredentials,
                apps = sampleApps,
                onBack = {},
                onEditProfile = {},
                onManagePermission = {},
                onLogout = {}
            )
        }
    }
}