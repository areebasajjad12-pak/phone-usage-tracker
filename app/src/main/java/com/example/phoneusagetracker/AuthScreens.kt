package com.example.phoneusagetracker

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp

private val ErrorColor = ErrorInk

// ---------- WELCOME SCREEN ----------

@Composable
fun WelcomeScreen(onStart: () -> Unit) {
    PaperBackground {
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
                text = "YOUR PERSONAL STUDENT SPACE",
                color = InkSoft,
                style = MaterialTheme.typography.labelLarge
            )
            Spacer(modifier = Modifier.height(14.dp))
            Row(horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp)) {
                StickerBadge("projects", StickerPink)
                StickerBadge("journal", StickerMint)
                StickerBadge("phone time", StickerSky)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = buildAnnotatedString {
                    append("Your Student\n")
                    withStyle(SpanStyle(color = FolioBlue)) { append("Life") }
                    append("\nin One Place!")
                },
                color = Ink,
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Your profile, projects, journal and phone time, together in Folio.",
                color = InkSoft
            )
            Spacer(modifier = Modifier.height(32.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Get started",
                    color = InkSoft,
                    modifier = Modifier.weight(1f)
                )
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(CircleShape)
                        .background(Butter)
                        .border(1.5.dp, Ink, CircleShape)
                        .clickable(onClick = onStart),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "→",
                        color = Ink,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

// ---------- LOGIN SCREEN ----------
// onLogin returns an error message, or null when the login worked.

@Composable
fun LoginScreen(
    onLogin: (String, String) -> String?,
    onCreateAccount: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }

    PaperBackground {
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
                text = "Hi there!",
                color = Ink,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Log in to your Folio.", color = InkSoft)
            Spacer(modifier = Modifier.height(28.dp))
            PaperField(email, { email = it }, "Email address")
            Spacer(modifier = Modifier.height(12.dp))
            PaperField(password, { password = it }, "Password", isPassword = true)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Forgot Password?",
                color = FolioBlue,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier
                    .align(Alignment.End)
                    .clickable {
                        error = "There is no password recovery yet. " +
                                "Reinstalling the app erases your data and lets you start again."
                    }
            )
            if (error != null) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(text = error ?: "", color = ErrorColor, textAlign = TextAlign.Center)
            }
            Spacer(modifier = Modifier.height(24.dp))
            FolioButton(
                text = "Log in",
                onClick = { error = onLogin(email, password) }
            )
            Spacer(modifier = Modifier.height(20.dp))
            Row {
                Text(text = "Create an account? ", color = InkSoft)
                Text(
                    text = "Sign Up",
                    color = FolioBlue,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable(onClick = onCreateAccount)
                )
            }
        }
    }
}

// ---------- CREATE ACCOUNT SCREEN ----------
// onSubmit returns an error message, or null when the account was created.

@Composable
fun SignupScreen(
    onSubmit: (String, String, String) -> String?,
    onLogin: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }

    PaperBackground {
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
                text = "Start your Folio",
                color = Ink,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Your account stays on this phone. Choose a password of at least 6 characters.",
                color = InkSoft,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(28.dp))
            PaperField(name, { name = it }, "Full name")
            Spacer(modifier = Modifier.height(12.dp))
            PaperField(email, { email = it }, "Email address")
            Spacer(modifier = Modifier.height(12.dp))
            PaperField(password, { password = it }, "Password", isPassword = true)
            if (error != null) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(text = error ?: "", color = ErrorColor, textAlign = TextAlign.Center)
            }
            Spacer(modifier = Modifier.height(24.dp))
            FolioButton(
                text = "Continue",
                onClick = { error = onSubmit(name, email, password) }
            )
            Spacer(modifier = Modifier.height(20.dp))
            Row {
                Text(text = "Have an account? ", color = InkSoft)
                Text(
                    text = "Log in",
                    color = FolioBlue,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable(onClick = onLogin)
                )
            }
        }
    }
}