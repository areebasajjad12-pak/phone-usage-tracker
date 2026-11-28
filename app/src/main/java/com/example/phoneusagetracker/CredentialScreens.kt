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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

private val CredRed = Color(0xFFFF8A80)

private fun openCredLink(context: Context, url: String) {
    try {
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url.trim())))
    } catch (e: Exception) {
        // If no app can open the link, nothing happens
    }
}

// ---------- MORE TAB: achievements and certificates ----------
// loadImage turns a saved photo name into a picture (the preview has no photos).

@Composable
fun MoreTab(
    items: List<Credential>,
    kind: String,
    onKindChange: (String) -> Unit,
    onAdd: () -> Unit,
    onOpen: (String) -> Unit,
    modifier: Modifier = Modifier,
    loadImage: (String) -> ImageBitmap? = { null }
) {
    val isCert = kind == KIND_CERTIFICATE
    val shown = items.filter { it.kind == kind }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StatusChip(
                    status = "Achievements",
                    selected = !isCert,
                    onClick = { onKindChange(KIND_ACHIEVEMENT) }
                )
                StatusChip(
                    status = "Certificates",
                    selected = isCert,
                    onClick = { onKindChange(KIND_CERTIFICATE) }
                )
            }
        }

        item {
            GradientButton(
                text = if (isCert) "+ Add certificate" else "+ Add achievement",
                onClick = onAdd
            )
        }

        if (shown.isEmpty()) {
            item {
                EmptyHint(
                    emoji = if (isCert) "🎓" else "🏆",
                    title = if (isCert) "No certificates yet" else "No achievements yet",
                    message = if (isCert) {
                        "Add a certificate with its photo, issuer and link."
                    } else {
                        "Add something you are proud of, big or small."
                    }
                )
            }
        } else {
            items(shown, key = { it.id }) { item ->
                CredentialCard(item = item, onClick = { onOpen(item.id) }, loadImage = loadImage)
            }
        }
    }
}

@Composable
fun CredentialCard(
    item: Credential,
    onClick: () -> Unit,
    loadImage: (String) -> ImageBitmap? = { null }
) {
    val photo = remember(item.photoFile) {
        if (item.photoFile.isBlank()) null else loadImage(item.photoFile)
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
            if (photo != null) {
                Image(
                    bitmap = photo,
                    contentDescription = item.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                )
            }
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = item.title,
                    color = Color.White,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                val line = listOf(item.issuer, item.date)
                    .filter { it.isNotBlank() }
                    .joinToString("  ·  ")
                if (line.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = line, color = Cyan, style = MaterialTheme.typography.bodySmall)
                }
                if (item.description.isNotBlank()) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = item.description,
                        color = TextSoft,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

// ---------- ONE ITEM: the details ----------

@Composable
fun CredentialDetailScreen(
    item: Credential,
    onBack: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    loadImage: (String) -> ImageBitmap? = { null }
) {
    val context = LocalContext.current
    var confirmDelete by remember { mutableStateOf(false) }
    val photo = remember(item.photoFile) {
        if (item.photoFile.isBlank()) null else loadImage(item.photoFile)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        BackHeader(title = item.kind, onBack = onBack)

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            // The whole photo, not cropped
            if (photo != null) {
                Image(
                    bitmap = photo,
                    contentDescription = item.title,
                    contentScale = ContentScale.FillWidth,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            Text(
                text = item.title,
                color = Color.White,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            val line = listOf(item.issuer, item.date)
                .filter { it.isNotBlank() }
                .joinToString("  ·  ")
            if (line.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = line, color = Cyan, style = MaterialTheme.typography.titleSmall)
            }

            if (item.description.isNotBlank()) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(text = item.description, color = Color.White)
            }

            if (item.link.isNotBlank()) {
                Spacer(modifier = Modifier.height(16.dp))
                val shape = RoundedCornerShape(16.dp)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(shape)
                        .background(GlassFill)
                        .border(1.dp, GlassBorder, shape)
                        .clickable { openCredLink(context, item.link) }
                        .padding(14.dp)
                ) {
                    Column {
                        Text(
                            text = if (item.kind == KIND_CERTIFICATE) "View credential" else "Open link",
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = item.link,
                            color = Cyan,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))
            GradientButton(text = "Edit", onClick = onEdit)
            Spacer(modifier = Modifier.height(12.dp))
            val deleteShape = RoundedCornerShape(27.dp)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .clip(deleteShape)
                    .background(GlassFill)
                    .border(1.dp, CredRed, deleteShape)
                    .clickable { confirmDelete = true },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Delete",
                    color = CredRed,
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
            title = { Text(text = "Delete this ${item.kind.lowercase()}?", color = Color.White) },
            text = { Text(text = "This cannot be undone.", color = TextSoft) },
            confirmButton = {
                TextButton(onClick = {
                    confirmDelete = false
                    onDelete()
                }) {
                    Text(text = "Delete", color = CredRed)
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

// ---------- ADD OR EDIT AN ITEM ----------
// kind is used for a new item. An existing item keeps its own kind.

@Composable
fun CredentialFormScreen(
    existing: Credential?,
    kind: String,
    state: FolioState,
    creds: CredentialState,
    onDone: () -> Unit
) {
    val actualKind = existing?.kind ?: kind
    val isCert = actualKind == KIND_CERTIFICATE

    var title by remember { mutableStateOf(existing?.title ?: "") }
    var issuer by remember { mutableStateOf(existing?.issuer ?: "") }
    var date by remember { mutableStateOf(existing?.date ?: "") }
    var description by remember { mutableStateOf(existing?.description ?: "") }
    var link by remember { mutableStateOf(existing?.link ?: "") }
    var error by remember { mutableStateOf<String?>(null) }

    // The photo. originalPhoto is the one already saved with this item.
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

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
    ) {
        BackHeader(
            title = if (existing == null) "New ${actualKind.lowercase()}" else "Edit ${actualKind.lowercase()}",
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
            PhotoBox(
                photo = photo,
                hint = if (isCert) {
                    "+ Add a photo of the certificate\n(optional)"
                } else {
                    "+ Add a photo\n(optional)"
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp),
                onClick = pickPhoto
            )
            if (photo != null) {
                Text(
                    text = "Remove photo",
                    color = CredRed,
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

            GlassField(title, { title = it }, if (isCert) "Certificate title" else "Achievement title")
            Spacer(modifier = Modifier.height(12.dp))
            GlassField(issuer, { issuer = it }, "Issued by (organisation, optional)")
            Spacer(modifier = Modifier.height(12.dp))
            GlassField(date, { date = it }, "Date, for example Mar 2026")
            Spacer(modifier = Modifier.height(12.dp))
            GlassTextArea(description, { description = it }, "Short description (optional)")
            Spacer(modifier = Modifier.height(12.dp))
            GlassField(link, { link = it }, "Link (optional), https://...")

            if (error != null) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(text = error ?: "", color = CredRed)
            }

            Spacer(modifier = Modifier.height(20.dp))
            GradientButton(
                text = "Save",
                onClick = {
                    error = creds.save(
                        existing?.id, actualKind, title, issuer, date, description, link, photoFile
                    )
                    if (error == null) onDone()
                }
            )
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}