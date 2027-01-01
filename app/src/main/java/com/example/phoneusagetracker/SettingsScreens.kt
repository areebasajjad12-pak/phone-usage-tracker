package com.example.phoneusagetracker

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// Opens from the gear icon in the top corner
@Composable
fun SettingsScreen(
    state: FolioState,
    settings: SettingsState,
    journalEntries: List<JournalEntry> = emptyList(),
    credentials: List<Credential> = emptyList(),
    apps: List<AppUsage>,
    onBack: () -> Unit,
    onEditProfile: () -> Unit,
    onManagePermission: () -> Unit,
    onLogout: () -> Unit
) {
    val profile = state.profile ?: Profile()
    val context = LocalContext.current
    var exportMessage by remember { mutableStateOf<String?>(null) }

    val exportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri != null) {
            try {
                val json = state.exportBackupJson(journalEntries, credentials)
                context.contentResolver.openOutputStream(uri)?.use { out ->
                    out.write(json.toByteArray(Charsets.UTF_8))
                }
                exportMessage = "Backup saved successfully."
            } catch (e: Exception) {
                exportMessage = "Failed to save backup file."
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        BackHeader(title = "Settings", onBack = onBack)

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // My account
            item {
                GlassCard(containerColor = StickerSky) {
                    Text(
                        text = profile.name.ifBlank { "Your name" },
                        color = Ink,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = profile.email,
                        color = TextSoft,
                        style = MaterialTheme.typography.bodySmall
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    GradientButton(text = "Edit profile", onClick = onEditProfile)
                }
            }

            // Light or Dark theme choice
            item {
                GlassCard(containerColor = StickerMint) {
                    Text(
                        text = "Appearance",
                        color = Ink,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Choose your preferred appearance.",
                        color = TextSoft,
                        style = MaterialTheme.typography.bodySmall
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        StatusChip(
                            status = "Light",
                            selected = ThemeController.mode == "light",
                            onClick = { ThemeController.set(context, "light") }
                        )
                        StatusChip(
                            status = "Dark",
                            selected = ThemeController.mode == "dark",
                            onClick = { ThemeController.set(context, "dark") }
                        )
                    }
                }
            }

            // Master switch for phone usage
            item {
                GlassCard(containerColor = StickerPeach) {
                    SwitchRow(
                        title = "Track my phone usage",
                        subtitle = "When off, the Usage tab is paused and hidden.",
                        checked = settings.trackingOn,
                        onChange = { settings.setTracking(it) }
                    )
                }
            }

            // Real Android permission
            item {
                GlassCard(containerColor = StickerLilac) {
                    Text(
                        text = "Phone permission",
                        color = Ink,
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
                    color = Ink,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold,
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
                    GlassCard(containerColor = StickerPink) {
                        SwitchRow(
                            title = app.name,
                            subtitle = null,
                            checked = app.packageName !in settings.hiddenApps,
                            onChange = { show -> settings.setAppHidden(app.packageName, !show) }
                        )
                    }
                }
            }

            // Backup & Export
            item {
                GlassCard(containerColor = GlassFill) {
                    Text(
                        text = "Data & Backup",
                        color = Ink,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Export your profile, projects, journal entries, achievements, and certificates to a JSON backup file.",
                        color = TextSoft,
                        style = MaterialTheme.typography.bodySmall
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    GradientButton(
                        text = "Export Data",
                        onClick = { exportLauncher.launch("folio_backup.json") }
                    )
                    if (exportMessage != null) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = exportMessage ?: "",
                            color = if (exportMessage?.contains("fail", ignoreCase = true) == true) Danger else Cyan,
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            // Log out
            item {
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .clip(RoundedCornerShape(27.dp))
                        .background(GlassFill)
                        .border(1.5.dp, Danger, RoundedCornerShape(27.dp))
                        .clickable(onClick = onLogout),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Log out",
                        color = Danger,
                        fontWeight = FontWeight.SemiBold,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}