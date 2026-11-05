package com.example.phoneusagetracker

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