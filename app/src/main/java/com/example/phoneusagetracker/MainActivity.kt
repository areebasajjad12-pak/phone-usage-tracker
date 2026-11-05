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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb

// Which screen the app is showing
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

// Asks Android: has the user given this app "Usage Access"?
@Suppress("DEPRECATION")
fun hasUsageAccess(context: Context): Boolean {
    val appOps = context.getSystemService(Context.APP_OPS_SERVICE) as AppOpsManager

    // Newer phones (Android 10+) and older phones use slightly different methods
    val mode = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
        appOps.unsafeCheckOpNoThrow(
            AppOpsManager.OPSTR_GET_USAGE_STATS,
            Process.myUid(),
            context.packageName
        )
    } else {
        appOps.checkOpNoThrow(
            AppOpsManager.OPSTR_GET_USAGE_STATS,
            Process.myUid(),
            context.packageName
        )
    }

    return mode == AppOpsManager.MODE_ALLOWED
}

// Decides which screen to show: Welcome -> Login / Create account -> Home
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