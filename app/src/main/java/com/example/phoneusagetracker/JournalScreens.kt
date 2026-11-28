package com.example.phoneusagetracker

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

private val JournalRed = Color(0xFFFF8A80)

// ---------- JOURNAL TAB: the list ----------

@Composable
fun JournalTab(
    entries: List<JournalEntry>,
    onAdd: () -> Unit,
    onOpen: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { GradientButton(text = "+ New entry", onClick = onAdd) }

        if (entries.isEmpty()) {
            item {
                EmptyHint(
                    emoji = "📓",
                    title = "No entries yet",
                    message = "Write about your day, what you learned, or how you feel."
                )
            }
        } else {
            items(entries, key = { it.id }) { entry ->
                JournalCard(entry = entry, onClick = { onOpen(entry.id) })
            }
        }
    }
}

@Composable
fun JournalCard(entry: JournalEntry, onClick: () -> Unit) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = GlassFill),
        border = BorderStroke(1.dp, GlassBorder),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            Text(
                text = entry.mood.ifBlank { "📝" },
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = formatDate(entry.dateMillis),
                    color = Cyan,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold
                )
                if (entry.title.isNotBlank()) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = entry.title,
                        color = Color.White,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = entry.text,
                    color = TextSoft,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

// ---------- ONE ENTRY: reading it ----------

@Composable
fun JournalDetailScreen(
    entry: JournalEntry,
    onBack: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    var confirmDelete by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        BackHeader(title = "Journal entry", onBack = onBack)

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (entry.mood.isNotBlank()) {
                    Text(text = entry.mood, style = MaterialTheme.typography.displaySmall)
                    Spacer(modifier = Modifier.width(12.dp))
                }
                Text(
                    text = formatDate(entry.dateMillis),
                    color = Cyan,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }

            if (entry.title.isNotBlank()) {
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = entry.title,
                    color = Color.White,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(14.dp))
            Text(text = entry.text, color = Color.White)

            Spacer(modifier = Modifier.height(28.dp))
            GradientButton(text = "Edit entry", onClick = onEdit)
            Spacer(modifier = Modifier.height(12.dp))
            val deleteShape = RoundedCornerShape(27.dp)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .clip(deleteShape)
                    .background(GlassFill)
                    .border(1.dp, JournalRed, deleteShape)
                    .clickable { confirmDelete = true },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Delete entry",
                    color = JournalRed,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleMedium
                )
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }

    if (confirmDelete) {
        AlertDialog(
            onDismissRequest = { confirmDelete = false },
            containerColor = Color(0xFF0E1A3D),
            title = { Text(text = "Delete this entry?", color = Color.White) },
            text = { Text(text = "This cannot be undone.", color = TextSoft) },
            confirmButton = {
                TextButton(onClick = {
                    confirmDelete = false
                    onDelete()
                }) {
                    Text(text = "Delete", color = JournalRed)
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmDelete = false }) {
                    Text(text = "Cancel", color = Cyan)
                }
            }
        )
    }
}

// ---------- ADD OR EDIT AN ENTRY ----------

@Composable
fun JournalFormScreen(existing: JournalEntry?, journal: JournalState, onDone: () -> Unit) {
    val today = startOfDay(System.currentTimeMillis())

    var dateMillis by remember { mutableStateOf(existing?.dateMillis ?: today) }
    var mood by remember { mutableStateOf(existing?.mood ?: "") }
    var title by remember { mutableStateOf(existing?.title ?: "") }
    var text by remember { mutableStateOf(existing?.text ?: "") }
    var error by remember { mutableStateOf<String?>(null) }

    val canGoForward = dateMillis < today

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
    ) {
        BackHeader(
            title = if (existing == null) "New entry" else "Edit entry",
            onBack = onDone
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            // Date with arrows to move a day back or forward
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                DayArrow(label = "‹", enabled = true) { dateMillis = addDays(dateMillis, -1) }
                Text(
                    text = formatDate(dateMillis),
                    color = Color.White,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1f)
                )
                DayArrow(label = "›", enabled = canGoForward) { dateMillis = addDays(dateMillis, 1) }
            }

            // Mood
            Spacer(modifier = Modifier.height(18.dp))
            Text(
                text = "How was your day?",
                color = Cyan,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                journalMoods.forEach { option ->
                    val selected = mood == option
                    val shape = RoundedCornerShape(16.dp)
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(shape)
                            .background(if (selected) Cyan.copy(alpha = 0.22f) else GlassFill)
                            .border(1.dp, if (selected) Cyan else GlassBorder, shape)
                            .clickable { mood = if (selected) "" else option },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = option, style = MaterialTheme.typography.headlineSmall)
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))
            GlassField(title, { title = it }, "Title (optional)")
            Spacer(modifier = Modifier.height(12.dp))
            GlassTextArea(text, { text = it }, "Write about your day...")

            if (error != null) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(text = error ?: "", color = JournalRed)
            }

            Spacer(modifier = Modifier.height(20.dp))
            GradientButton(
                text = "Save",
                onClick = {
                    error = journal.save(existing?.id, dateMillis, title, text, mood)
                    if (error == null) onDone()
                }
            )
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

// A round arrow button used to change the date
@Composable
private fun DayArrow(label: String, enabled: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(42.dp)
            .clip(CircleShape)
            .background(GlassFill)
            .clickable(enabled = enabled, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            color = if (enabled) Color.White else Color(0x44FFFFFF),
            style = MaterialTheme.typography.titleLarge
        )
    }
}