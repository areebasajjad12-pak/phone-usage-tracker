package com.example.phoneusagetracker

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview

// These only show screens inside Android Studio. They are not part of the real app.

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
                apps = sampleApps,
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