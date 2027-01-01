
package com.example.phoneusagetracker

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// Opens from the gear icon in the top corner
@Composable
fun SettingsScreen(
    state: FolioState,
    settings: SettingsState,
    apps: List<AppUsage>,
    onBack: () -> Unit,
    onEditProfile: () -> Unit,
    onManagePermission: () -> Unit,
    onLogout: () -> Unit
) {
    val profile = state.profile ?: Profile()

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
                StickerCard(containerColor = StickerSky) {
                    Text(
                        text = profile.name.ifBlank { "Your name" },
                        color = Ink,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = profile.email,
                        color = InkSoft,
                        style = MaterialTheme.typography.bodySmall
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    FolioButton(text = "Edit profile", onClick = onEditProfile)
                }
            }

            // Master switch for phone usage
            item {
                StickerCard(containerColor = StickerMint) {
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
                StickerCard(containerColor = StickerPeach) {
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
                        color = InkSoft,
                        style = MaterialTheme.typography.bodySmall
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    FolioButton(text = "Manage in phone settings", onClick = onManagePermission)
                }
            }

            // One switch per app used today
            item {
                Text(
                    text = "Apps to show",
                    color = Ink,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            if (apps.isEmpty()) {
                item {
                    Text(
                        text = "Apps you use today will appear here.",
                        color = InkSoft
                    )
                }
            } else {
                items(apps.sortedBy { it.name.lowercase() }) { app ->
                    StickerCard {
                        SwitchRow(
                            title = app.name,
                            subtitle = null,
                            checked = app.packageName !in settings.hiddenApps,
                            onChange = { show -> settings.setAppHidden(app.packageName, !show) }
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
                        .background(PaperCard)
                        .border(1.5.dp, ErrorInk, RoundedCornerShape(27.dp))
                        .clickable(onClick = onLogout),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Log out",
                        color = ErrorInk,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}