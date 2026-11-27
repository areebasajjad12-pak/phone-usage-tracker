package com.example.phoneusagetracker

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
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

// ---------- THE MAIN APP: 5 tabs, top bar with a gear ----------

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

    var selectedTab by remember { mutableIntStateOf(0) }

    // Screens that open on top of the tabs
    var showSettings by remember { mutableStateOf(false) }
    var showEditProfile by remember { mutableStateOf(false) }
    var showProjectForm by remember { mutableStateOf(false) }
    var openProjectId by remember { mutableStateOf<String?>(null) }
    var editingProjectId by remember { mutableStateOf<String?>(null) }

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

    val openProject = state.projects.firstOrNull { it.id == openProjectId }

    // The phone's Back button closes the screens that open on top of the tabs
    if (!inPreview) {
        BackHandler(
            enabled = showSettings || showEditProfile || showProjectForm || openProject != null
        ) {
            if (showProjectForm) {
                showProjectForm = false
                editingProjectId = null
            } else if (openProject != null) {
                openProjectId = null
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
        } else {
            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = Color.Transparent,
                topBar = {
                    TopBar(
                        title = if (selectedTab == 0) "Folio" else tabs[selectedTab].label,
                        onGear = { showSettings = true }
                    )
                },
                bottomBar = {
                    NavigationBar(containerColor = Color(0xCC050B1F)) {
                        tabs.forEachIndexed { index, tab ->
                            NavigationBarItem(
                                selected = selectedTab == index,
                                onClick = { selectedTab = index },
                                icon = { Text(tab.emoji) },
                                label = { Text(tab.label) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedTextColor = Cyan,
                                    unselectedTextColor = TextSoft,
                                    indicatorColor = Color(0x331E6BFF)
                                )
                            )
                        }
                    }
                }
            ) { innerPadding ->
                when (selectedTab) {
                    0 -> HomeTab(
                        state = state,
                        projectCount = state.projects.size,
                        journalThisWeek = 0,
                        phoneTimeText = phoneTimeText,
                        onEditProfile = { showEditProfile = true },
                        modifier = Modifier.padding(innerPadding)
                    )
                    1 -> ProjectsTab(
                        projects = state.projects,
                        onAdd = {
                            editingProjectId = null
                            showProjectForm = true
                        },
                        onOpen = { id -> openProjectId = id },
                        loadImage = { name -> state.loadImage(name) },
                        modifier = Modifier.padding(innerPadding)
                    )
                    2 -> ComingSoonScreen(
                        emoji = "📓",
                        message = "Your journal will live here. Coming in the next update.",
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
                    else -> ComingSoonScreen(
                        emoji = "✨",
                        message = "Achievements and certificates will appear here.",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

// Title on the left, gear icon on the right
@Composable
fun TopBar(title: String, onGear: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 20.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            color = Color.White,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f)
        )
        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(CircleShape)
                .background(GlassFill)
                .clickable(onClick = onGear),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "⚙️")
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