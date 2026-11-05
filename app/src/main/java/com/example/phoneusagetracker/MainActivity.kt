package com.example.phoneusagetracker

import android.app.AppOpsManager
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.os.Process
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// ---------- WHICH SCREEN IS SHOWING ----------

enum class Screen { WELCOME, LOGIN, SIGNUP, HOME }

class MainActivity : ComponentActivity() {

    // Remembers if Usage Access is on. The screen updates when this changes.
    private var accessGranted by mutableStateOf(false)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Dark status bar and navigation bar so white icons stay visible
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.Transparent.toArgb()),
            navigationBarStyle = SystemBarStyle.dark(Color.Transparent.toArgb())
        )
        setContent {
            AppTheme {
                AppRoot(
                    accessGranted = accessGranted,
                    onOpenSettings = {
                        startActivity(Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS))
                    }
                )
            }
        }
    }

    // Runs every time the app comes back to the screen,
    // so it notices when I turn the permission on or off in phone Settings.
    override fun onResume() {
        super.onResume()
        accessGranted = hasUsageAccess(this)
    }
}

// ---------- PERMISSION CHECK ----------

// Asks Android: has the user given this app "Usage Access"?
fun hasUsageAccess(context: Context): Boolean {
    val appOps = context.getSystemService(Context.APP_OPS_SERVICE) as AppOpsManager

    val mode = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
        appOps.unsafeCheckOpNoThrow(
            AppOpsManager.OPSTR_GET_USAGE_STATS,
            Process.myUid(),
            context.packageName
        )
    } else {
        @Suppress("DEPRECATION")
        appOps.checkOpNoThrow(
            AppOpsManager.OPSTR_GET_USAGE_STATS,
            Process.myUid(),
            context.packageName
        )
    }

    return mode == AppOpsManager.MODE_ALLOWED
}

// ---------- MY APP SETTINGS (saved on the phone) ----------

// Holds the master switch and the list of hidden apps.
// The values are saved in the phone's memory so they survive closing the app.
// In the preview there is no saving (context is null).
class SettingsState(context: Context?) {
    private val prefs = context?.getSharedPreferences("app_settings", Context.MODE_PRIVATE)

    // true = the dashboard is on, false = tracking is paused
    var trackingOn by mutableStateOf(prefs?.getBoolean("tracking_on", true) ?: true)
        private set

    // names of apps the user chose to hide from the dashboard
    var hiddenApps by mutableStateOf<Set<String>>(
        prefs?.getStringSet("hidden_apps", emptySet())?.toSet() ?: emptySet()
    )
        private set

    fun setTracking(on: Boolean) {
        trackingOn = on
        prefs?.edit()?.putBoolean("tracking_on", on)?.apply()
    }

    fun setAppHidden(appName: String, hidden: Boolean) {
        hiddenApps = if (hidden) hiddenApps + appName else hiddenApps - appName
        prefs?.edit()?.putStringSet("hidden_apps", hiddenApps.toMutableSet())?.apply()
    }
}

// ---------- COLORS (from the reference design) ----------

val NavyDark = Color(0xFF050B1F)
val NavyMid = Color(0xFF0B2A8A)
val SkyGlow = Color(0xFF4FA3FF)
val Cyan = Color(0xFF56E0E0)
val BlueAccent = Color(0xFF6C8CFF)
val GlassFill = Color(0x14FFFFFF)
val GlassBorder = Color(0x26FFFFFF)
val TextSoft = Color(0xFFB8C4E6)

// Glowing background for welcome / login / create account
val glowBrush = Brush.verticalGradient(listOf(SkyGlow, NavyMid, NavyDark, NavyDark))

// Calmer, darker background for the dashboard screens
val innerBrush = Brush.verticalGradient(listOf(Color(0xFF0A1A4A), NavyDark))

// Blue to cyan, used on buttons
val accentBrush = Brush.horizontalGradient(listOf(BlueAccent, Cyan))

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    val colors = darkColorScheme(
        primary = BlueAccent,
        onPrimary = NavyDark,
        background = NavyDark,
        onBackground = Color.White,
        surface = NavyDark,
        onSurface = Color.White,
        onSurfaceVariant = TextSoft
    )
    MaterialTheme(colorScheme = colors, content = content)
}

// ---------- APP FLOW: Welcome -> Login / Create account -> Home ----------

@Composable
fun AppRoot(accessGranted: Boolean, onOpenSettings: () -> Unit) {
    var screen by remember { mutableStateOf(Screen.WELCOME) }

    when (screen) {
        Screen.WELCOME -> WelcomeScreen(onStart = { screen = Screen.LOGIN })
        Screen.LOGIN -> LoginScreen(
            onLogin = { screen = Screen.HOME },
            onCreateAccount = { screen = Screen.SIGNUP }
        )
        Screen.SIGNUP -> SignupScreen(
            onContinue = { screen = Screen.HOME },
            onLogin = { screen = Screen.LOGIN }
        )
        Screen.HOME -> {
            if (accessGranted) {
                MainApp(onManagePermission = onOpenSettings)
            } else {
                PermissionScreen(onOpenSettings = onOpenSettings)
            }
        }
    }
}

// ---------- SMALL REUSABLE PIECES ----------

@Composable
fun GradientBackground(brush: Brush = glowBrush, content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brush)
    ) {
        content()
    }
}

@Composable
fun BrandLogo() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(accentBrush),
            contentAlignment = Alignment.Center
        ) {
            Text("P", color = NavyDark, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = "Phone Usage",
            color = Color.White,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun GradientButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp)
            .clip(RoundedCornerShape(27.dp))
            .background(accentBrush)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = NavyDark,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleMedium
        )
    }
}

@Composable
fun GlassField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    isPassword: Boolean = false
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder, color = TextSoft) },
        singleLine = true,
        visualTransformation = if (isPassword) PasswordVisualTransformation()
        else VisualTransformation.None,
        shape = RoundedCornerShape(16.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = GlassFill,
            unfocusedContainerColor = GlassFill,
            focusedBorderColor = Cyan,
            unfocusedBorderColor = GlassBorder,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            cursorColor = Cyan
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

// A see-through card used on the Settings screen
@Composable
fun GlassCard(content: @Composable () -> Unit) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = GlassFill),
        border = BorderStroke(1.dp, GlassBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            content()
        }
    }
}

// A title on the left and an on/off switch on the right
@Composable
fun SwitchRow(
    title: String,
    subtitle: String?,
    checked: Boolean,
    onChange: (Boolean) -> Unit
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                color = Color.White,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    color = TextSoft,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
        Spacer(modifier = Modifier.width(12.dp))
        Switch(
            checked = checked,
            onCheckedChange = onChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = NavyDark,
                checkedTrackColor = Cyan,
                uncheckedThumbColor = TextSoft,
                uncheckedTrackColor = GlassFill,
                uncheckedBorderColor = GlassBorder
            )
        )
    }
}

// ---------- WELCOME SCREEN ----------

@Composable
fun WelcomeScreen(onStart: () -> Unit) {
    GradientBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(28.dp)
        ) {
            BrandLogo()
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = "CONNECT YOUR DAY",
                color = TextSoft,
                style = MaterialTheme.typography.labelLarge
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = buildAnnotatedString {
                    append("Know Your\n")
                    withStyle(SpanStyle(color = Cyan)) { append("Time") }
                    append("\nBetter!")
                },
                color = Color.White,
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "See which apps take your day, and keep your student life in one place.",
                color = TextSoft
            )
            Spacer(modifier = Modifier.height(32.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Get started",
                    color = TextSoft,
                    modifier = Modifier.weight(1f)
                )
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(CircleShape)
                        .background(accentBrush)
                        .clickable(onClick = onStart),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "→",
                        color = NavyDark,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

// ---------- LOGIN SCREEN (design only: no real password check yet) ----------

@Composable
fun LoginScreen(onLogin: () -> Unit, onCreateAccount: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    GradientBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            BrandLogo()
            Spacer(modifier = Modifier.height(72.dp))
            Text(
                text = "Hi There!",
                color = Color.White,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Please enter required details.", color = TextSoft)
            Spacer(modifier = Modifier.height(28.dp))
            GlassField(email, { email = it }, "Email address")
            Spacer(modifier = Modifier.height(12.dp))
            GlassField(password, { password = it }, "Password", isPassword = true)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Forgot Password?",
                color = Cyan,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.align(Alignment.End)
            )
            Spacer(modifier = Modifier.height(24.dp))
            GradientButton(text = "Log in", onClick = onLogin)
            Spacer(modifier = Modifier.height(20.dp))
            Row {
                Text(text = "Create an account? ", color = TextSoft)
                Text(
                    text = "Sign Up",
                    color = Cyan,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable(onClick = onCreateAccount)
                )
            }
        }
    }
}

// ---------- CREATE ACCOUNT SCREEN (design only) ----------

@Composable
fun SignupScreen(onContinue: () -> Unit, onLogin: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    GradientBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            BrandLogo()
            Spacer(modifier = Modifier.height(72.dp))
            Text(
                text = "Create an Account",
                color = Color.White,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Add your details and set a password.",
                color = TextSoft,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(28.dp))
            GlassField(name, { name = it }, "Full name")
            Spacer(modifier = Modifier.height(12.dp))
            GlassField(email, { email = it }, "Email address")
            Spacer(modifier = Modifier.height(12.dp))
            GlassField(password, { password = it }, "Password", isPassword = true)
            Spacer(modifier = Modifier.height(24.dp))
            GradientButton(text = "Continue", onClick = onContinue)
            Spacer(modifier = Modifier.height(20.dp))
            Row {
                Text(text = "Have an account? ", color = TextSoft)
                Text(
                    text = "Log in",
                    color = Cyan,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable(onClick = onLogin)
                )
            }
        }
    }
}

// ---------- PERMISSION SCREEN ----------

@Composable
fun PermissionScreen(onOpenSettings: () -> Unit) {
    GradientBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(28.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Allow Usage Access",
                color = Color.White,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "To show which apps you use the most, this app needs Usage Access. " +
                        "Tap the button, find this app in the list, and turn it on. " +
                        "Your data stays on your phone.",
                color = TextSoft,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(32.dp))
            GradientButton(text = "Open Settings", onClick = onOpenSettings)
        }
    }
}

// ---------- FAKE SAMPLE DATA (real data comes later) ----------

data class AppUsage(val name: String, val minutes: Int, val color: Color)

val sampleApps = listOf(
    AppUsage("Instagram", 130, Color(0xFFE1306C)),
    AppUsage("WhatsApp", 105, Color(0xFF25A244)),
    AppUsage("YouTube", 55, Color(0xFFE53935)),
    AppUsage("Chrome", 40, Color(0xFF1E88E5)),
    AppUsage("Spotify", 25, Color(0xFF00A86B))
)

val sampleActivities = listOf(
    AppUsage("Study", 180, Cyan),
    AppUsage("Projects", 120, BlueAccent),
    AppUsage("Extra activities", 45, Color(0xFFFFB74D))
)

// Turns 130 into "2h 10m"
fun formatMinutes(minutes: Int): String {
    val h = minutes / 60
    val m = minutes % 60
    return if (h > 0) "${h}h ${m}m" else "${m}m"
}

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
                            apps = sampleApps.filter { it.name !in settings.hiddenApps },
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
                    onManagePermission = onManagePermission,
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}

// ---------- USAGE SCREEN ----------

@Composable
fun UsageScreen(apps: List<AppUsage>, modifier: Modifier = Modifier) {
    if (apps.isEmpty()) {
        ComingSoonScreen(
            title = "Nothing to show",
            message = "All apps are hidden. Turn some on in Settings.",
            modifier = modifier
        )
    } else {
        val sorted = apps.sortedByDescending { it.minutes }
        val total = sorted.sumOf { it.minutes }
        val maxMinutes = sorted.first().minutes

        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .statusBarsPadding(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = "Today",
                    color = Color.White,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
            }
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

// One row: colored circle with first letter, name, time, and a progress bar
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

        // One switch per app
        item {
            Text(
                text = "Apps to show",
                color = Color.White,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
        items(sampleApps) { app ->
            GlassCard {
                SwitchRow(
                    title = app.name,
                    subtitle = null,
                    checked = app.name !in settings.hiddenApps,
                    onChange = { show -> settings.setAppHidden(app.name, !show) }
                )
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

// ---------- PREVIEWS (what you see in Android Studio) ----------

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "1 Welcome")
@Composable
fun WelcomePreview() {
    AppTheme { WelcomeScreen(onStart = {}) }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "2 Login")
@Composable
fun LoginPreview() {
    AppTheme { LoginScreen(onLogin = {}, onCreateAccount = {}) }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "3 Create account")
@Composable
fun SignupPreview() {
    AppTheme { SignupScreen(onContinue = {}, onLogin = {}) }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "4 Dashboard")
@Composable
fun DashboardPreview() {
    AppTheme { MainApp(onManagePermission = {}) }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "5 Student tab")
@Composable
fun StudentPreview() {
    AppTheme {
        GradientBackground(brush = innerBrush) { StudentScreen() }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "6 Settings tab")
@Composable
fun SettingsPreview() {
    AppTheme {
        GradientBackground(brush = innerBrush) {
            SettingsScreen(
                settings = remember { SettingsState(null) },
                onManagePermission = {}
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720, name = "7 Permission")
@Composable
fun PermissionPreview() {
    AppTheme { PermissionScreen(onOpenSettings = {}) }
}