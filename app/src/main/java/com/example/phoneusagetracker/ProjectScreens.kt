package com.example.phoneusagetracker

import android.content.Context
import android.content.Intent
import android.net.Uri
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
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

private val ErrorRed = Color(0xFFFF8A80)

// The color that goes with each status
fun statusColor(status: String): Color {
    return when (status) {
        "Idea" -> Color(0xFFFFB74D)
        "In progress" -> Cyan
        "Done" -> Color(0xFF66BB6A)
        else -> BlueAccent
    }
}

// A small rounded label. Used for the status and for the filter buttons.
@Composable
fun StatusChip(status: String, selected: Boolean = true, onClick: (() -> Unit)? = null) {
    val color = statusColor(status)
    val shape = RoundedCornerShape(50)
    val base = Modifier
        .clip(shape)
        .background(if (selected) color.copy(alpha = 0.22f) else GlassFill)
        .border(1.dp, if (selected) color else GlassBorder, shape)
    val clickable = if (onClick != null) base.clickable(onClick = onClick) else base

    Box(modifier = clickable.padding(horizontal = 12.dp, vertical = 6.dp)) {
        Text(
            text = status,
            color = if (selected) color else TextSoft,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold
        )
    }
}

// A multi-line text box in the same glass style as GlassField
@Composable
fun GlassTextArea(value: String, onValueChange: (String) -> Unit, placeholder: String) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder, color = TextSoft) },
        minLines = 3,
        maxLines = 8,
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

// A friendly message when a list has nothing in it
@Composable
fun EmptyHint(emoji: String, title: String, message: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 40.dp, horizontal = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = emoji, style = MaterialTheme.typography.displayMedium)
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = title,
            color = Color.White,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(text = message, color = TextSoft, textAlign = TextAlign.Center)
    }
}

@Composable
private fun SectionLabel(text: String) {
    Text(
        text = text,
        color = Cyan,
        style = MaterialTheme.typography.labelLarge,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(top = 18.dp, bottom = 6.dp)
    )
}

private fun openLink(context: Context, url: String) {
    try {
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url.trim())))
    } catch (e: Exception) {
        // If no app can open the link, nothing happens
    }
}

// ---------- PROJECTS TAB: the list ----------
// loadImage turns a saved photo name into a picture (the preview has no photos).

@Composable
fun ProjectsTab(
    projects: List<Project>,
    onAdd: () -> Unit,
    onOpen: (String) -> Unit,
    modifier: Modifier = Modifier,
    loadImage: (String) -> ImageBitmap? = { null }
) {
    var filter by remember { mutableStateOf("All") }
    val shown = if (filter == "All") projects else projects.filter { it.status == filter }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { GradientButton(text = "+ Add project", onClick = onAdd) }

        if (projects.isNotEmpty()) {
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    (listOf("All") + projectStatuses).forEach { label ->
                        StatusChip(
                            status = label,
                            selected = filter == label,
                            onClick = { filter = label }
                        )
                    }
                }
            }
        }

        if (projects.isEmpty()) {
            item {
                EmptyHint(
                    emoji = "📁",
                    title = "No projects yet",
                    message = "Add your first project with its photo, links, tools and notes."
                )
            }
        } else if (shown.isEmpty()) {
            item { Text(text = "No projects with this status.", color = TextSoft) }
        } else {
            items(shown, key = { it.id }) { project ->
                ProjectCard(
                    project = project,
                    onClick = { onOpen(project.id) },
                    loadImage = loadImage
                )
            }
        }
    }
}

@Composable
fun ProjectCard(
    project: Project,
    onClick: () -> Unit,
    loadImage: (String) -> ImageBitmap? = { null }
) {
    val photo = remember(project.photoFile) {
        if (project.photoFile.isBlank()) null else loadImage(project.photoFile)
    }

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = GlassFill),
        border = BorderStroke(1.dp, GlassBorder),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Column {
            // The app photo, as a wide picture at the top of the card
            if (photo != null) {
                Image(
                    bitmap = photo,
                    contentDescription = project.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                )
            }
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = project.title,
                        color = Color.White,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    StatusChip(status = project.status)
                }
                if (project.description.isNotBlank()) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = project.description,
                        color = TextSoft,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                if (project.tags.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = project.tags.joinToString("  ·  "),
                        color = Cyan,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}

// ---------- ONE PROJECT: the details ----------

@Composable
fun ProjectDetailScreen(
    project: Project,
    onBack: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    loadImage: (String) -> ImageBitmap? = { null }
) {
    val context = LocalContext.current
    var confirmDelete by remember { mutableStateOf(false) }
    val photo = remember(project.photoFile) {
        if (project.photoFile.isBlank()) null else loadImage(project.photoFile)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        BackHeader(title = "Project", onBack = onBack)

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            if (photo != null) {
                Image(
                    bitmap = photo,
                    contentDescription = project.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clip(RoundedCornerShape(20.dp))
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            Text(
                text = project.title,
                color = Color.White,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                StatusChip(status = project.status)
                if (project.startDate.isNotBlank()) {
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(text = "Started ${project.startDate}", color = TextSoft)
                }
            }

            if (project.description.isNotBlank()) {
                SectionLabel("About")
                Text(text = project.description, color = Color.White)
            }

            if (project.links.isNotEmpty()) {
                SectionLabel("Links")
                project.links.forEach { link ->
                    val shape = RoundedCornerShape(16.dp)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(shape)
                            .background(GlassFill)
                            .border(1.dp, GlassBorder, shape)
                            .clickable { openLink(context, link.url) }
                            .padding(14.dp)
                    ) {
                        Column {
                            Text(
                                text = link.label,
                                color = Color.White,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = link.url,
                                color = Cyan,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }

            if (project.tags.isNotEmpty()) {
                SectionLabel("Tools and tags")
                Text(text = project.tags.joinToString("  ·  "), color = Color.White)
            }

            if (project.notes.isNotBlank()) {
                SectionLabel("Notes")
                Text(text = project.notes, color = Color.White)
            }

            Spacer(modifier = Modifier.height(28.dp))
            GradientButton(text = "Edit project", onClick = onEdit)
            Spacer(modifier = Modifier.height(12.dp))
            val deleteShape = RoundedCornerShape(27.dp)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .clip(deleteShape)
                    .background(GlassFill)
                    .border(1.dp, ErrorRed, deleteShape)
                    .clickable { confirmDelete = true },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Delete project",
                    color = ErrorRed,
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
            title = { Text(text = "Delete this project?", color = Color.White) },
            text = { Text(text = "This cannot be undone.", color = TextSoft) },
            confirmButton = {
                TextButton(onClick = {
                    confirmDelete = false
                    onDelete()
                }) {
                    Text(text = "Delete", color = ErrorRed)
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

// ---------- ADD OR EDIT A PROJECT ----------

@Composable
fun ProjectFormScreen(existing: Project?, state: FolioState, onDone: () -> Unit) {
    // Put each saved link into the right box: GitHub, live demo, or other
    val oldLinks = existing?.links.orEmpty()
    val oldGithub = oldLinks.firstOrNull { it.label.contains("git", ignoreCase = true) }
    val oldDemo = oldLinks.firstOrNull {
        it !== oldGithub && (
                it.label.contains("demo", ignoreCase = true) ||
                        it.label.contains("live", ignoreCase = true) ||
                        it.label.contains("site", ignoreCase = true) ||
                        it.label.contains("web", ignoreCase = true)
                )
    }
    val oldOther = oldLinks.firstOrNull { it !== oldGithub && it !== oldDemo }

    var title by remember { mutableStateOf(existing?.title ?: "") }
    var description by remember { mutableStateOf(existing?.description ?: "") }
    var status by remember { mutableStateOf(existing?.status ?: "In progress") }
    var githubUrl by remember { mutableStateOf(oldGithub?.url ?: "") }
    var demoUrl by remember { mutableStateOf(oldDemo?.url ?: "") }
    var otherUrl by remember { mutableStateOf(oldOther?.url ?: "") }
    var tags by remember { mutableStateOf(existing?.tags?.joinToString(", ") ?: "") }
    var startDate by remember { mutableStateOf(existing?.startDate ?: "") }
    var notes by remember { mutableStateOf(existing?.notes ?: "") }
    var error by remember { mutableStateOf<String?>(null) }

    // The app photo. originalPhoto is the one already saved with this project.
    val originalPhoto = existing?.photoFile ?: ""
    var photoFile by remember { mutableStateOf(originalPhoto) }
    val photo = remember(photoFile) { state.loadImage(photoFile) }
    val pickPhoto = rememberPhotoPicker { uri ->
        val newName = state.savePhoto(uri)
        if (newName == null) {
            error = "Could not use that photo. Please try another one."
        } else {
            // A photo picked earlier but not saved yet is no longer needed
            if (photoFile != originalPhoto) state.discardPhoto(photoFile)
            photoFile = newName
        }
    }

    // An idea has no links and no start date yet
    val started = status != "Idea"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
    ) {
        BackHeader(
            title = if (existing == null) "New project" else "Edit project",
            onBack = {
                // Leaving without saving: throw away a photo picked just now
                if (photoFile != originalPhoto) state.discardPhoto(photoFile)
                onDone()
            }
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            // App photo
            PhotoBox(
                photo = photo,
                hint = "+ Add an app photo\n(screenshot or cover, optional)",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp),
                onClick = pickPhoto
            )
            if (photo != null) {
                Text(
                    text = "Remove photo",
                    color = ErrorRed,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier
                        .clickable {
                            if (photoFile != originalPhoto) state.discardPhoto(photoFile)
                            photoFile = ""
                        }
                        .padding(vertical = 10.dp)
                )
            }
            Spacer(modifier = Modifier.height(14.dp))

            GlassField(title, { title = it }, "Project title")
            Spacer(modifier = Modifier.height(12.dp))
            GlassTextArea(description, { description = it }, "Short description")

            SectionLabel("Status")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                projectStatuses.forEach { option ->
                    StatusChip(
                        status = option,
                        selected = status == option,
                        onClick = { status = option }
                    )
                }
            }

            // Links only appear once the project has started
            if (started) {
                SectionLabel("Links (all optional)")
                GlassField(githubUrl, { githubUrl = it }, "GitHub link, https://github.com/...")
                Spacer(modifier = Modifier.height(10.dp))
                GlassField(demoUrl, { demoUrl = it }, "Live demo or website link")
                Spacer(modifier = Modifier.height(10.dp))
                GlassField(otherUrl, { otherUrl = it }, "Other link")
                Spacer(modifier = Modifier.height(14.dp))
            } else {
                Spacer(modifier = Modifier.height(14.dp))
            }

            GlassField(tags, { tags = it }, "Tools and tags, separated by commas")
            Spacer(modifier = Modifier.height(12.dp))
            if (started) {
                GlassField(startDate, { startDate = it }, "Started, for example Oct 2026")
                Spacer(modifier = Modifier.height(12.dp))
            }
            GlassTextArea(notes, { notes = it }, "Notes: what you learned, what is left")

            if (error != null) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(text = error ?: "", color = ErrorRed)
            }

            Spacer(modifier = Modifier.height(20.dp))
            GradientButton(
                text = "Save",
                onClick = {
                    val links = if (started) {
                        listOf(
                            ProjectLink("GitHub", githubUrl),
                            ProjectLink("Live demo", demoUrl),
                            ProjectLink("Link", otherUrl)
                        )
                    } else {
                        emptyList()
                    }
                    error = state.saveProject(
                        existing?.id,
                        title,
                        description,
                        status,
                        links,
                        tags,
                        if (started) startDate else "",
                        notes,
                        photoFile
                    )
                    if (error == null) onDone()
                }
            )
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}