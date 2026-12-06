package com.example.phoneusagetracker

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

// Which big screen is showing
enum class Screen { WELCOME, LOGIN, SIGNUP, HOME }

// Decides the first screen:
// logged in -> Home, account exists -> Login, new phone -> Welcome
@Composable
fun AppRoot(accessGranted: Boolean, onOpenUsageSettings: () -> Unit) {
    val context = LocalContext.current
    val inPreview = LocalInspectionMode.current
    val state = remember { FolioState(if (inPreview) null else Storage(context)) }
    var screen by remember {
        mutableStateOf(
            if (state.loggedIn) Screen.HOME
            else if (state.profile != null) Screen.LOGIN
            else Screen.WELCOME
        )
    }

    when (screen) {
        Screen.WELCOME -> WelcomeScreen(
            onStart = {
                screen = if (state.profile != null) Screen.LOGIN else Screen.SIGNUP
            }
        )
        Screen.LOGIN -> LoginScreen(
            onLogin = { email, password ->
                val error = state.login(email, password)
                if (error == null) screen = Screen.HOME
                error
            },
            onCreateAccount = { screen = Screen.SIGNUP }
        )
        Screen.SIGNUP -> SignupScreen(
            onSubmit = { name, email, password ->
                val error = state.createAccount(name, email, password)
                if (error == null) screen = Screen.HOME
                error
            },
            onLogin = { screen = Screen.LOGIN }
        )
        Screen.HOME -> FolioApp(
            state = state,
            accessGranted = accessGranted,
            onOpenUsageSettings = onOpenUsageSettings,
            onLogout = {
                state.logout()
                screen = Screen.LOGIN
            }
        )
    }
}

// ---------- THE MAIN APP: 5 tabs, top bar with + and gear, floating bar ----------

data class TabItem(val label: String, val emoji: String)

val tabs = listOf(
    TabItem("Home", "🏠"),
    TabItem("Projects", "📁"),
    TabItem("Journal", "📓"),
    TabItem("Usage", "📱"),
    TabItem("More", "✨")
)

@Composable
fun FolioApp(
    state: FolioState,
    accessGranted: Boolean,
    onOpenUsageSettings: () -> Unit,
    onLogout: () -> Unit
) {
    val context = LocalContext.current
    val inPreview = LocalInspectionMode.current
    // In the real app the settings are saved on the phone; in the preview they are not
    val settings = remember { SettingsState(if (inPreview) null else context) }
    // My journal entries (saved on the phone; the preview shows sample entries)
    val journal = remember {
        JournalState(
            if (inPreview) null else context,
            if (inPreview) sampleJournal else null
        )
    }
    // My achievements and certificates
    val credentials = remember {
        CredentialState(
            if (inPreview) null else context,
            if (inPreview) sampleCredentials else null,
            deleteImage = { name -> state.discardPhoto(name) }
        )
    }

    var selectedTab by remember { mutableIntStateOf(0) }

    // Screens that open on top of the tabs
    var showSettings by remember { mutableStateOf(false) }
    var showEditProfile by remember { mutableStateOf(false) }
    var showProjectForm by remember { mutableStateOf(false) }
    var openProjectId by remember { mutableStateOf<String?>(null) }
    var editingProjectId by remember { mutableStateOf<String?>(null) }
    var showJournalForm by remember { mutableStateOf(false) }
    var openJournalId by remember { mutableStateOf<String?>(null) }
    var editingJournalId by remember { mutableStateOf<String?>(null) }
    var showCredForm by remember { mutableStateOf(false) }
    var openCredId by remember { mutableStateOf<String?>(null) }
    var editingCredId by remember { mutableStateOf<String?>(null) }
    // Which list the More tab is showing: achievements or certificates
    var moreKind by remember { mutableStateOf(KIND_ACHIEVEMENT) }

    // Today's phone usage. The preview shows sample apps, the real app shows real ones.
    var apps by remember { mutableStateOf(if (inPreview) sampleApps else emptyList<AppUsage>()) }
    var loading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    // Reads today's usage in the background, then updates the screen
    val refresh: () -> Unit = {
        if (!inPreview) {
            scope.launch {
                loading = true
                apps = withContext(Dispatchers.IO) { loadTodayUsage(context) }
                loading = false
            }
        }
    }

    // Read usage when Usage Access is on (and again if it just got turned on)
    LaunchedEffect(accessGranted) {
        if (accessGranted) refresh()
    }

    // The four things the + button can start
    val newProject: () -> Unit = {
        editingProjectId = null
        showProjectForm = true
    }
    val newEntry: () -> Unit = {
        editingJournalId = null
        showJournalForm = true
    }
    val newAchievement: () -> Unit = {
        moreKind = KIND_ACHIEVEMENT
        editingCredId = null
        showCredForm = true
    }
    val newCertificate: () -> Unit = {
        moreKind = KIND_CERTIFICATE
        editingCredId = null
        showCredForm = true
    }

    val openProject = state.projects.firstOrNull { it.id == openProjectId }
    val openEntry = journal.entries.firstOrNull { it.id == openJournalId }
    val openCred = credentials.items.firstOrNull { it.id == openCredId }

    // The phone's Back button closes the screens that open on top of the tabs
    if (!inPreview) {
        BackHandler(
            enabled = showSettings || showEditProfile || showProjectForm ||
                    openProject != null || showJournalForm || openEntry != null ||
                    showCredForm || openCred != null
        ) {
            if (showProjectForm) {
                showProjectForm = false
                editingProjectId = null
            } else if (openProject != null) {
                openProjectId = null
            } else if (showJournalForm) {
                showJournalForm = false
                editingJournalId = null
            } else if (openEntry != null) {
                openJournalId = null
            } else if (showCredForm) {
                showCredForm = false
                editingCredId = null
            } else if (openCred != null) {
                openCredId = null
            } else if (showEditProfile) {
                showEditProfile = false
            } else {
                showSettings = false
            }
        }
    }

    val visibleApps = apps.filter { it.packageName !in settings.hiddenApps }
    val phoneTimeText = when {
        !accessGranted -> "—"
        !settings.trackingOn -> "Paused"
        else -> formatMinutes(visibleApps.sumOf { it.minutes })
    }

    GradientBackground(brush = innerBrush) {
        if (showEditProfile) {
            EditProfileScreen(state = state, onBack = { showEditProfile = false })
        } else if (showSettings) {
            SettingsScreen(
                state = state,
                settings = settings,
                apps = apps,
                onBack = { showSettings = false },
                onEditProfile = { showEditProfile = true },
                onManagePermission = onOpenUsageSettings,
                onLogout = {
                    showSettings = false
                    onLogout()
                }
            )
        } else if (showProjectForm) {
            ProjectFormScreen(
                existing = state.projects.firstOrNull { it.id == editingProjectId },
                state = state,
                onDone = {
                    showProjectForm = false
                    editingProjectId = null
                }
            )
        } else if (openProject != null) {
            ProjectDetailScreen(
                project = openProject,
                loadImage = { name -> state.loadImage(name) },
                onBack = { openProjectId = null },
                onEdit = {
                    editingProjectId = openProject.id
                    showProjectForm = true
                },
                onDelete = {
                    state.deleteProject(openProject.id)
                    openProjectId = null
                }
            )
        } else if (showJournalForm) {
            JournalFormScreen(
                existing = journal.entries.firstOrNull { it.id == editingJournalId },
                journal = journal,
                onDone = {
                    showJournalForm = false
                    editingJournalId = null
                }
            )
        } else if (openEntry != null) {
            JournalDetailScreen(
                entry = openEntry,
                onBack = { openJournalId = null },
                onEdit = {
                    editingJournalId = openEntry.id
                    showJournalForm = true
                },
                onDelete = {
                    journal.delete(openEntry.id)
                    openJournalId = null
                }
            )
        } else if (showCredForm) {
            CredentialFormScreen(
                existing = credentials.items.firstOrNull { it.id == editingCredId },
                kind = moreKind,
                state = state,
                creds = credentials,
                onDone = {
                    showCredForm = false
                    editingCredId = null
                }
            )
        } else if (openCred != null) {
            CredentialDetailScreen(
                item = openCred,
                loadImage = { name -> state.loadImage(name) },
                onBack = { openCredId = null },
                onEdit = {
                    editingCredId = openCred.id
                    showCredForm = true
                },
                onDelete = {
                    credentials.delete(openCred.id)
                    openCredId = null
                }
            )
        } else {
            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = Color.Transparent,
                topBar = {
                    TopBar(
                        onNewProject = newProject,
                        onNewEntry = newEntry,
                        onNewAchievement = newAchievement,
                        onNewCertificate = newCertificate,
                        onGear = { showSettings = true }
                    )
                },
                bottomBar = {
                    FloatingBar(
                        selected = selectedTab,
                        onSelect = { selectedTab = it }
                    )
                }
            ) { innerPadding ->
                when (selectedTab) {
                    0 -> HomeTab(
                        state = state,
                        projects = state.projects,
                        entries = journal.entries,
                        apps = visibleApps,
                        accessGranted = accessGranted,
                        trackingOn = settings.trackingOn,
                        phoneTimeText = phoneTimeText,
                        onEditProfile = { showEditProfile = true },
                        onOpenProject = { id -> openProjectId = id },
                        onOpenEntry = { id -> openJournalId = id },
                        onSeeProjects = { selectedTab = 1 },
                        onSeeJournal = { selectedTab = 2 },
                        onSeeUsage = { selectedTab = 3 },
                        onAddProject = newProject,
                        onAddEntry = newEntry,
                        modifier = Modifier.padding(innerPadding)
                    )
                    1 -> ProjectsTab(
                        projects = state.projects,
                        onAdd = newProject,
                        onOpen = { id -> openProjectId = id },
                        loadImage = { name -> state.loadImage(name) },
                        modifier = Modifier.padding(innerPadding)
                    )
                    2 -> JournalTab(
                        entries = journal.entries,
                        onAdd = newEntry,
                        onOpen = { id -> openJournalId = id },
                        modifier = Modifier.padding(innerPadding)
                    )
                    3 -> UsageTab(
                        accessGranted = accessGranted,
                        trackingOn = settings.trackingOn,
                        apps = apps,
                        hiddenApps = settings.hiddenApps,
                        loading = loading,
                        onRefresh = refresh,
                        onOpenUsageSettings = onOpenUsageSettings,
                        onGoToSettings = { showSettings = true },
                        modifier = Modifier.padding(innerPadding)
                    )
                    else -> MoreTab(
                        items = credentials.items,
                        kind = moreKind,
                        onKindChange = { moreKind = it },
                        onAdd = {
                            editingCredId = null
                            showCredForm = true
                        },
                        onOpen = { id -> openCredId = id },
                        loadImage = { name -> state.loadImage(name) },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

// The bar at the top of every tab: + on the left, Folio in the middle, gear on the right
@Composable
fun TopBar(
    onNewProject: () -> Unit,
    onNewEntry: () -> Unit,
    onNewAchievement: () -> Unit,
    onNewCertificate: () -> Unit,
    onGear: () -> Unit
) {
    var menuOpen by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 20.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // The + button and the menu that opens under it
        Box {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(GlassFill)
                    .border(1.dp, GlassBorder, CircleShape)
                    .clickable { menuOpen = true },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "+",
                    color = Ink,
                    style = MaterialTheme.typography.headlineSmall
                )
            }
            DropdownMenu(
                expanded = menuOpen,
                onDismissRequest = { menuOpen = false },
                modifier = Modifier.background(Color.White)
            ) {
                DropdownMenuItem(
                    text = { Text(text = "📁  New project", color = Ink) },
                    onClick = {
                        menuOpen = false
                        onNewProject()
                    }
                )
                DropdownMenuItem(
                    text = { Text(text = "📓  New journal entry", color = Ink) },
                    onClick = {
                        menuOpen = false
                        onNewEntry()
                    }
                )
                DropdownMenuItem(
                    text = { Text(text = "🏆  New achievement", color = Ink) },
                    onClick = {
                        menuOpen = false
                        onNewAchievement()
                    }
                )
                DropdownMenuItem(
                    text = { Text(text = "🎓  New certificate", color = Ink) },
                    onClick = {
                        menuOpen = false
                        onNewCertificate()
                    }
                )
            }
        }

        Text(
            text = "Folio",
            color = Ink,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center,
            modifier = Modifier.weight(1f)
        )

        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(CircleShape)
                .background(GlassFill)
                .border(1.dp, GlassBorder, CircleShape)
                .clickable(onClick = onGear),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "⚙️")
        }
    }
}

// The floating pill at the bottom: the open tab is a dark capsule with its name
@Composable
fun FloatingBar(selected: Int, onSelect: (Int) -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(36.dp))
                .background(Color(0xCCFFFFFF))
                .border(1.dp, GlassBorder, RoundedCornerShape(36.dp))
                .padding(6.dp),
            horizontalArrangement = Arrangement.spacedBy(2.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            tabs.forEachIndexed { index, tab ->
                val active = index == selected
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(26.dp))
                        .background(if (active) Ink else Color.Transparent)
                        .clickable { onSelect(index) }
                        .padding(horizontal = if (active) 14.dp else 10.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = tab.emoji)
                    if (active) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = tab.label,
                            color = Color.White,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
    }
}

// A friendly placeholder for tabs that are not built yet
@Composable
fun ComingSoonScreen(emoji: String, message: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(28.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = emoji, style = MaterialTheme.typography.displayMedium)
        Spacer(modifier = Modifier.height(12.dp))
        Text(text = message, color = TextSoft, textAlign = TextAlign.Center)
    }
}