package com.example.phoneusagetracker

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

// The Usage tab. It decides what to show:
// no permission -> ask for it, tracking off -> paused, otherwise the real list.
@Composable
fun UsageTab(
    accessGranted: Boolean,
    trackingOn: Boolean,
    apps: List<AppUsage>,
    hiddenApps: Set<String>,
    loading: Boolean,
    onRefresh: () -> Unit,
    onOpenUsageSettings: () -> Unit,
    onGoToSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (!accessGranted) {
        UsageAccessNeeded(onOpenSettings = onOpenUsageSettings, modifier = modifier)
    } else if (!trackingOn) {
        PausedScreen(onGoToSettings = onGoToSettings, modifier = modifier)
    } else {
        UsageScreen(
            apps = apps.filter { it.packageName !in hiddenApps },
            loading = loading,
            onRefresh = onRefresh,
            modifier = modifier
        )
    }
}

// Shown on the Usage tab until Usage Access is turned on
@Composable
fun UsageAccessNeeded(onOpenSettings: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(28.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Allow Usage Access",
            color = Ink,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "To show which apps you use the most, Folio needs Usage Access. " +
                    "Tap the button, find Folio in the list, and turn it on. " +
                    "Your usage stays on your phone.",
            color = TextSoft,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(24.dp))
        GradientButton(text = "Open Settings", onClick = onOpenSettings)
    }
}

@Composable
fun UsageScreen(
    apps: List<AppUsage>,
    loading: Boolean,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier
) {
    val sorted = apps.sortedByDescending { it.minutes }
    val total = sorted.sumOf { it.minutes }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Title on the left, Refresh button on the right
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Today so far",
                        color = Ink,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Where did the day go?",
                        color = TextSoft,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(Butter)
                        .border(1.5.dp, GlassBorder, RoundedCornerShape(20.dp))
                        .clickable(onClick = onRefresh)
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = if (loading) "Reading..." else "Refresh",
                        color = OnStrong,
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
            item { TotalCard(totalMinutes = total, topApp = sorted.first().name, topMinutes = sorted.first().minutes) }
            item {
                Column(modifier = Modifier.padding(top = 8.dp)) {
                    Text(
                        text = "Your apps",
                        color = Ink,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Bars show each app's share of today.",
                        color = TextSoft,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
            items(sorted) { app ->
                AppRow(app = app, fraction = if (total > 0) app.minutes.toFloat() / total else 0f)
            }
        }
    }
}

// Shown on the Usage tab when the tracking switch is off
@Composable
fun PausedScreen(onGoToSettings: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(28.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        IconBubble(icon = IconKind.PAUSE)
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Tracking is taking a break",
            color = Ink,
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
fun TotalCard(totalMinutes: Int, topApp: String, topMinutes: Int = 0) {
  Box(modifier = Modifier.fillMaxWidth().padding(end = 3.dp, bottom = 3.dp)) {
    Box(
        modifier = Modifier
            .matchParentSize()
            .offset(x = 3.dp, y = 3.dp)
            .clip(RoundedCornerShape(28.dp))
            .background(Ink)
    )
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(Brush.linearGradient(listOf(HeroA, HeroB)))
            .border(1.5.dp, GlassBorder, RoundedCornerShape(28.dp))
            .padding(24.dp)
    ) {
        Column {
            Text(
                text = "Today's screen time",
                color = OnCard.copy(alpha = 0.85f),
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = formatMinutes(totalMinutes),
                color = OnCard,
                style = MaterialTheme.typography.displaySmall,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = if (topMinutes > 0) "$topApp is winning today - ${formatMinutes(topMinutes)} of it." else "Most used: $topApp",
                color = OnCard,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
  }
}

// One row: icon (or a colored circle with a letter), name, time, and a progress bar
@Composable
fun AppRow(app: AppUsage, fraction: Float) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = stickerColor(app.name)),
        border = BorderStroke(1.5.dp, GlassBorder),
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
                    color = Ink,
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = formatMinutes(app.minutes),
                    color = Ink,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(RoundedCornerShape(50))
                    .background(ElevatedCard)
                    .border(1.5.dp, GlassBorder, RoundedCornerShape(50))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(fraction.coerceIn(0f, 1f))
                        .height(10.dp)
                        .clip(RoundedCornerShape(50))
                        .background(app.color)
                )
            }
        }
    }
}