package com.example.phoneusagetracker

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

// ---------- MAIN APP WITH BOTTOM MENU ----------

data class TabItem(val label: String, val emoji: String)

val tabs = listOf(
    TabItem("Usage", "📱"),
    TabItem("Reports", "📊"),
    TabItem("Student", "🎓"),
    TabItem("Settings", "⚙️")
)

@Composable
fun MainApp(onManagePermission: () -> Unit) {
    val context = LocalContext.current
    val inPreview = LocalInspectionMode.current
    // In the real app the settings are saved on the phone; in the preview they are not
    val settings = remember { SettingsState(if (inPreview) null else context) }
    var selectedTab by remember { mutableIntStateOf(0) }

    // The apps used today. The preview shows sample apps, the real app shows real ones.
    var apps by remember { mutableStateOf(if (inPreview) sampleApps else emptyList<AppUsage>()) }
    var loading by remember { mutableStateOf(!inPreview) }
    val scope = rememberCoroutineScope()

    // Reads today's usage in the background, then updates the screen
    val refresh: () -> Unit = {
        scope.launch {
            loading = true
            apps = withContext(Dispatchers.IO) { loadTodayUsage(context) }
            loading = false
        }
    }

    // Load once when the dashboard opens
    LaunchedEffect(Unit) {
        if (!inPreview) refresh()
    }

    GradientBackground(brush = innerBrush) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = Color.Transparent,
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
                0 -> {
                    if (settings.trackingOn) {
                        UsageScreen(
                            apps = apps.filter { it.packageName !in settings.hiddenApps },
                            loading = loading,
                            onRefresh = refresh,
                            modifier = Modifier.padding(innerPadding)
                        )
                    } else {
                        PausedScreen(
                            onGoToSettings = { selectedTab = 3 },
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }
                1 -> ComingSoonScreen(
                    title = "Reports",
                    message = "Charts and weekly reports will appear here.",
                    modifier = Modifier.padding(innerPadding)
                )
                2 -> StudentScreen(modifier = Modifier.padding(innerPadding))
                else -> SettingsScreen(
                    settings = settings,
                    apps = apps,
                    onManagePermission = onManagePermission,
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}

// ---------- USAGE TAB ----------

@Composable
fun UsageScreen(
    apps: List<AppUsage>,
    loading: Boolean,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier
) {
    val sorted = apps.sortedByDescending { it.minutes }
    val total = sorted.sumOf { it.minutes }
    val maxMinutes = sorted.firstOrNull()?.minutes ?: 1

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Title on the left, Refresh button on the right
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Today",
                    color = Color.White,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(GlassFill)
                        .clickable(onClick = onRefresh)
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = if (loading) "Reading..." else "↻ Refresh",
                        color = Cyan,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
        if (sorted.isEmpty()) {
            item {
                GlassCard {
                    Text(
                        text = if (loading) {
                            "Reading your usage..."
                        } else {
                            "Nothing to show yet. Use some apps, then tap Refresh. " +
                                    "If you hid apps, turn them on in Settings."
                        },
                        color = TextSoft
                    )
                }
            }
        } else {
            item { TotalCard(totalMinutes = total, topApp = sorted.first().name) }
            item {
                Text(
                    text = "Your apps",
                    color = Color.White,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            items(sorted) { app ->
                AppRow(app = app, fraction = app.minutes.toFloat() / maxMinutes)
            }
        }
    }
}

// Shown on the Usage tab when the master switch is off
@Composable
fun PausedScreen(onGoToSettings: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(28.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "⏸️", style = MaterialTheme.typography.displayMedium)
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Tracking is paused",
            color = Color.White,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Your usage is hidden while tracking is off. Turn it back on in Settings.",
            color = TextSoft,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(24.dp))
        GradientButton(text = "Go to Settings", onClick = onGoToSettings)
    }
}

// Big card at the top with today's total time
@Composable
fun TotalCard(totalMinutes: Int, topApp: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(
                Brush.linearGradient(listOf(Color(0xFF2B5CFF), Color(0xFF00A3C4)))
            )
            .padding(24.dp)
    ) {
        Column {
            Text(
                text = "Today's screen time",
                color = Color.White.copy(alpha = 0.85f),
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = formatMinutes(totalMinutes),
                color = Color.White,
                style = MaterialTheme.typography.displaySmall,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Most used: $topApp",
                color = Color.White,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

// One row: icon (or a colored circle with a letter), name, time, and a progress bar
@Composable
fun AppRow(app: AppUsage, fraction: Float) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = GlassFill),
        border = BorderStroke(1.dp, GlassBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (app.icon != null) {
                    Image(
                        bitmap = app.icon,
                        contentDescription = app.name,
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(app.color),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = app.name.first().toString(),
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = app.name,
                    color = Color.White,
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = formatMinutes(app.minutes),
                    color = TextSoft,
                    style = MaterialTheme.typography.titleMedium
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(RoundedCornerShape(50))
                    .background(Color(0x22FFFFFF))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(fraction)
                        .height(10.dp)
                        .clip(RoundedCornerShape(50))
                        .background(app.color)
                )
            }
        }
    }
}

// ---------- SETTINGS TAB ----------

@Composable
fun SettingsScreen(
    settings: SettingsState,
    apps: List<AppUsage>,
    onManagePermission: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "Settings",
                color = Color.White,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
        }

        // Master switch
        item {
            GlassCard {
                SwitchRow(
                    title = "Track my app usage",
                    subtitle = "When off, the dashboard is paused and hidden.",
                    checked = settings.trackingOn,
                    onChange = { settings.setTracking(it) }
                )
            }
        }

        // Real Android permission
        item {
            GlassCard {
                Text(
                    text = "Phone permission",
                    color = Color.White,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Android keeps the real Usage Access switch. " +
                            "To turn it off completely, open the phone settings.",
                    color = TextSoft,
                    style = MaterialTheme.typography.bodySmall
                )
                Spacer(modifier = Modifier.height(14.dp))
                GradientButton(text = "Manage in phone settings", onClick = onManagePermission)
            }
        }

        // One switch per app used today
        item {
            Text(
                text = "Apps to show",
                color = Color.White,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
        if (apps.isEmpty()) {
            item {
                Text(
                    text = "Apps you use today will appear here.",
                    color = TextSoft
                )
            }
        } else {
            items(apps.sortedBy { it.name.lowercase() }) { app ->
                GlassCard {
                    SwitchRow(
                        title = app.name,
                        subtitle = null,
                        checked = app.packageName !in settings.hiddenApps,
                        onChange = { show -> settings.setAppHidden(app.packageName, !show) }
                    )
                }
            }
        }
    }
}

// ---------- STUDENT TAB (design preview with placeholder text) ----------

@Composable
fun StudentScreen(modifier: Modifier = Modifier) {
    val maxMinutes = sampleActivities.maxOf { it.minutes }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "Student",
                color = Color.White,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
        }
        item { StudentCard() }
        item {
            Text(
                text = "Today's activity",
                color = Color.White,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
        items(sampleActivities) { activity ->
            AppRow(app = activity, fraction = activity.minutes.toFloat() / maxMinutes)
        }
    }
}

@Composable
fun StudentCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(
                Brush.linearGradient(listOf(Color(0xFF1E6BFF), Color(0xFF7C4DFF)))
            )
            .padding(24.dp)
    ) {
        Column {
            Text(
                text = "STUDENT CARD",
                color = Color.White.copy(alpha = 0.85f),
                style = MaterialTheme.typography.labelLarge
            )
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "Your Name",
                color = Color.White,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Your University", color = Color.White.copy(alpha = 0.9f))
            Text(text = "Your Course", color = Color.White.copy(alpha = 0.9f))
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "ID  0000-0000",
                color = Color.White,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

// ---------- PLACEHOLDER TAB ----------

@Composable
fun ComingSoonScreen(title: String, message: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            color = Color.White,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(text = message, color = TextSoft, textAlign = TextAlign.Center)
    }
}