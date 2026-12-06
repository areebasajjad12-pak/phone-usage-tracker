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
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// ---------- HOME TAB ----------
// Greeting, the card, three tiles, then a summary of everything else.

@Composable
fun HomeTab(
    state: FolioState,
    projects: List<Project>,
    entries: List<JournalEntry>,
    apps: List<AppUsage>,
    accessGranted: Boolean,
    trackingOn: Boolean,
    phoneTimeText: String,
    onEditProfile: () -> Unit,
    onOpenProject: (String) -> Unit,
    onOpenEntry: (String) -> Unit,
    onSeeProjects: () -> Unit,
    onSeeJournal: () -> Unit,
    onSeeUsage: () -> Unit,
    onAddProject: () -> Unit,
    onAddEntry: () -> Unit,
    modifier: Modifier = Modifier
) {
    val profile = state.profile ?: Profile()
    val incomplete = profile.university.isBlank() || profile.course.isBlank()
    // Loads my photo from the phone (nothing in the preview)
    val photo = remember(profile.photoFile) { state.loadImage(profile.photoFile) }

    val streak = journalStreak(entries)
    val continueProject = projects.firstOrNull { it.status == "In progress" }
    val recentProjects = projects.take(3)
    val recentEntries = entries.take(2)

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Greeting
        item { HomeGreeting(name = profile.name) }

        // The card
        item { ProfileCard(profile = profile, photo = photo, onEdit = onEditProfile) }

        if (incomplete) {
            item {
                GlassCard {
                    Text(
                        text = "Complete your card",
                        color = Ink,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Add your university, course and a photo so the card feels like yours.",
                        color = TextSoft,
                        style = MaterialTheme.typography.bodySmall
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    GradientButton(text = "Edit profile", onClick = onEditProfile)
                }
            }
        }

        // Three even tiles
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatTile(
                    emoji = "📁",
                    value = projects.size.toString(),
                    label = "Projects",
                    modifier = Modifier.weight(1f)
                )
                StatTile(
                    emoji = "🔥",
                    value = streak.toString(),
                    label = "Day streak",
                    modifier = Modifier.weight(1f)
                )
                StatTile(
                    emoji = "📱",
                    value = phoneTimeText,
                    label = "Today",
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Continue working: my latest project that is in progress
        if (continueProject != null) {
            item {
                ContinueCard(
                    project = continueProject,
                    onClick = { onOpenProject(continueProject.id) }
                )
            }
        }

        // Recent projects
        item {
            SectionHeader(
                title = "Recent projects",
                action = if (projects.isNotEmpty()) "See all" else null,
                onAction = onSeeProjects
            )
        }
        if (recentProjects.isEmpty()) {
            item {
                HomeEmpty(
                    text = "No projects yet. Add one to show what you are building.",
                    buttonText = "+ Add project",
                    onClick = onAddProject
                )
            }
        } else {
            items(recentProjects, key = { "p" + it.id }) { project ->
                MiniProjectRow(project = project, onClick = { onOpenProject(project.id) })
            }
        }

        // Recent journal
        item {
            SectionHeader(
                title = "Recent journal",
                action = if (entries.isNotEmpty()) "See all" else null,
                onAction = onSeeJournal
            )
        }
        if (recentEntries.isEmpty()) {
            item {
                HomeEmpty(
                    text = "Nothing written yet. A few lines about your day is enough.",
                    buttonText = "+ New entry",
                    onClick = onAddEntry
                )
            }
        } else {
            items(recentEntries, key = { "j" + it.id }) { entry ->
                MiniJournalRow(entry = entry, onClick = { onOpenEntry(entry.id) })
            }
        }

        // Your week
        item { SectionHeader(title = "Your week") }
        item { WeekStrip(entries = entries) }

        // Usage today
        item {
            SectionHeader(
                title = "Usage today",
                action = "See usage",
                onAction = onSeeUsage
            )
        }
        item {
            UsageGlance(
                apps = apps,
                accessGranted = accessGranted,
                trackingOn = trackingOn,
                onSeeUsage = onSeeUsage
            )
        }
    }
}

// How many days in a row I wrote an entry. Today does not break the streak until the day ends.
private fun journalStreak(entries: List<JournalEntry>): Int {
    val days = entries.map { it.dateMillis }.toSet()
    var day = startOfDay(System.currentTimeMillis())
    if (day !in days) day = addDays(day, -1)
    var count = 0
    while (day in days) {
        count++
        day = addDays(day, -1)
    }
    return count
}

// ---------- SMALL PIECES ----------

// "Good evening, Areeba" and today's date, at the top of Home
@Composable
private fun HomeGreeting(name: String) {
    val hour = java.util.Calendar.getInstance().get(java.util.Calendar.HOUR_OF_DAY)
    val hello = when {
        hour < 5 -> "Good night"
        hour < 12 -> "Good morning"
        hour < 17 -> "Good afternoon"
        hour < 21 -> "Good evening"
        else -> "Good night"
    }
    val first = name.trim().split(" ").firstOrNull().orEmpty()
    val today = SimpleDateFormat("EEEE, d MMMM", Locale.getDefault()).format(Date())

    Column {
        Text(
            text = if (first.isBlank()) hello else "$hello, $first",
            color = Ink,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Medium
        )
        Text(
            text = today,
            color = TextSoft,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

// A small box with an icon, a number and a label. All tiles have the same height.
@Composable
fun StatTile(emoji: String, value: String, label: String, modifier: Modifier = Modifier) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = GlassFill),
        border = BorderStroke(1.dp, GlassBorder),
        modifier = modifier.height(100.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = emoji)
            Column {
                Text(
                    text = value,
                    color = Ink,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1
                )
                Text(
                    text = label,
                    color = TextSoft,
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
private fun ContinueCard(project: Project, onClick: () -> Unit) {
    val shape = RoundedCornerShape(28.dp)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(GlassFill)
            .border(1.dp, GlassBorder, shape)
            .clickable(onClick = onClick)
            .padding(18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "Continue working",
                color = TextSoft,
                style = MaterialTheme.typography.bodySmall
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = project.title,
                color = Ink,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (project.tags.isNotEmpty()) {
                Text(
                    text = project.tags.take(3).joinToString("  ·  "),
                    color = Cyan,
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        Spacer(modifier = Modifier.width(12.dp))
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(Ink),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "↗", color = Color.White, style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Composable
private fun SectionHeader(title: String, action: String? = null, onAction: () -> Unit = {}) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            color = Ink,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.weight(1f)
        )
        if (action != null) {
            Text(
                text = action,
                color = Cyan,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier
                    .clickable(onClick = onAction)
                    .padding(8.dp)
            )
        }
    }
}

// Shown in a section that has nothing in it yet
@Composable
private fun HomeEmpty(text: String, buttonText: String, onClick: () -> Unit) {
    GlassCard {
        Text(text = text, color = TextSoft)
        Spacer(modifier = Modifier.height(12.dp))
        GradientButton(text = buttonText, onClick = onClick)
    }
}

@Composable
private fun MiniProjectRow(project: Project, onClick: () -> Unit) {
    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = GlassFill),
        border = BorderStroke(1.dp, GlassBorder),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = project.title,
                    color = Ink,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (project.tags.isNotEmpty()) {
                    Text(
                        text = project.tags.take(3).joinToString("  ·  "),
                        color = Cyan,
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            Spacer(modifier = Modifier.width(8.dp))
            StatusChip(status = project.status)
        }
    }
}

@Composable
private fun MiniJournalRow(entry: JournalEntry, onClick: () -> Unit) {
    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = GlassFill),
        border = BorderStroke(1.dp, GlassBorder),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = entry.mood.ifBlank { "📝" },
                style = MaterialTheme.typography.headlineSmall
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = formatDate(entry.dateMillis),
                    color = Cyan,
                    style = MaterialTheme.typography.labelLarge
                )
                Text(
                    text = entry.title.ifBlank { entry.text },
                    color = Ink,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

// The last 7 days: a mood circle for each day I wrote, a dot for the others
@Composable
private fun WeekStrip(entries: List<JournalEntry>) {
    val today = startOfDay(System.currentTimeMillis())
    val days = (6 downTo 0).map { addDays(today, -it) }
    val dayFormat = remember { SimpleDateFormat("EEE", Locale.getDefault()) }
    val count = entries.count { it.dateMillis >= days.first() }

    GlassCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            days.forEach { day ->
                val entry = entries.firstOrNull { it.dateMillis == day }
                val isToday = day == today
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(if (entry != null) Color(0xCCFFFFFF) else Color(0x4DFFFFFF))
                            .border(
                                if (isToday) 1.5.dp else 1.dp,
                                if (isToday) Ink else GlassBorder,
                                CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (entry != null) entry.mood.ifBlank { "✓" } else "·",
                            color = TextSoft
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = dayFormat.format(Date(day)).take(3),
                        color = TextSoft,
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "$count ${if (count == 1) "entry" else "entries"} in the last 7 days",
            color = TextSoft,
            style = MaterialTheme.typography.bodySmall
        )
    }
}

// My top apps today as small bars (or a message when there is nothing to show)
@Composable
private fun UsageGlance(
    apps: List<AppUsage>,
    accessGranted: Boolean,
    trackingOn: Boolean,
    onSeeUsage: () -> Unit
) {
    if (!accessGranted) {
        HomeEmpty(
            text = "Allow Usage Access to see where your time goes.",
            buttonText = "Open Usage",
            onClick = onSeeUsage
        )
        return
    }
    if (!trackingOn) {
        GlassCard {
            Text(
                text = "Tracking is paused. Turn it back on in Settings (the gear icon).",
                color = TextSoft
            )
        }
        return
    }

    val top = apps.sortedByDescending { it.minutes }.take(4)
    GlassCard {
        if (top.isEmpty()) {
            Text(
                text = "No usage yet today. Use some apps, then open the Usage tab and tap Refresh.",
                color = TextSoft
            )
        } else {
            val maxMinutes = top.first().minutes.coerceAtLeast(1)
            top.forEachIndexed { index, app ->
                if (index > 0) Spacer(modifier = Modifier.height(12.dp))
                UsageGlanceRow(app = app, fraction = app.minutes.toFloat() / maxMinutes)
            }
        }
    }
}

@Composable
private fun UsageGlanceRow(app: AppUsage, fraction: Float) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        if (app.icon != null) {
            Image(
                bitmap = app.icon,
                contentDescription = app.name,
                modifier = Modifier
                    .size(32.dp)
                    .clip(RoundedCornerShape(8.dp))
            )
        } else {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(app.color),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = app.name.first().toString(),
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        Spacer(modifier = Modifier.width(10.dp))
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = app.name,
                    color = Ink,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = formatMinutes(app.minutes),
                    color = TextSoft,
                    style = MaterialTheme.typography.bodySmall
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(50))
                    .background(Color(0x1A23262F))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(fraction)
                        .height(6.dp)
                        .clip(RoundedCornerShape(50))
                        .background(app.color)
                )
            }
        }
    }
}