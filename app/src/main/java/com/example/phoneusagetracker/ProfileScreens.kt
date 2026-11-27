package com.example.phoneusagetracker

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

// A header with a back arrow, used on screens that open on top of the tabs
@Composable
fun BackHeader(title: String, onBack: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(CircleShape)
                .background(GlassFill)
                .clickable(onClick = onBack),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "←", color = Color.White, style = MaterialTheme.typography.titleLarge)
        }
        Spacer(modifier = Modifier.width(14.dp))
        Text(
            text = title,
            color = Color.White,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
    }
}

// ---------- HOME TAB ----------

@Composable
fun HomeTab(
    state: FolioState,
    projectCount: Int,
    journalThisWeek: Int,
    phoneTimeText: String,
    onEditProfile: () -> Unit,
    modifier: Modifier = Modifier
) {
    val profile = state.profile ?: Profile()
    val incomplete = profile.university.isBlank() || profile.course.isBlank()
    // Loads my photo from the phone (nothing in the preview)
    val photo = remember(profile.photoFile) { state.loadImage(profile.photoFile) }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { ProfileCard(profile = profile, photo = photo) }

        if (incomplete) {
            item {
                GlassCard {
                    Text(
                        text = "Complete your card",
                        color = Color.White,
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

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatTile(value = projectCount.toString(), label = "Projects", modifier = Modifier.weight(1f))
                StatTile(value = journalThisWeek.toString(), label = "Journal this week", modifier = Modifier.weight(1f))
                StatTile(value = phoneTimeText, label = "Phone today", modifier = Modifier.weight(1f))
            }
        }

        if (!incomplete) {
            item {
                Text(
                    text = "Edit profile",
                    color = Cyan,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier
                        .clickable(onClick = onEditProfile)
                        .padding(vertical = 8.dp)
                )
            }
        }
    }
}

// The student card at the top of Home: ID card style, photo on the left
@Composable
fun ProfileCard(profile: Profile, photo: ImageBitmap? = null) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(
                Brush.linearGradient(listOf(Color(0xFF1E6BFF), Color(0xFF7C4DFF)))
            )
            .padding(20.dp)
    ) {
        Column {
            // Top line of the card
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "STUDENT CARD",
                    color = Color.White.copy(alpha = 0.85f),
                    style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "FOLIO",
                    color = Color.White.copy(alpha = 0.7f),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row {
                // Photo: rounded square, like an ID photo
                Box(
                    modifier = Modifier
                        .size(width = 100.dp, height = 124.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(Color(0x33FFFFFF)),
                    contentAlignment = Alignment.Center
                ) {
                    if (photo != null) {
                        Image(
                            bitmap = photo,
                            contentDescription = "Profile photo",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        Text(
                            text = initialsOf(profile.name),
                            color = Color.White,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.width(16.dp))

                // Details on the right
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = profile.name.ifBlank { "Your name" },
                        color = Color.White,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = profile.university.ifBlank { "Add your university" },
                        color = Color.White.copy(alpha = 0.9f),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = profile.course.ifBlank { "Add your course" },
                        color = Color.White.copy(alpha = 0.9f),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (profile.semester.isNotBlank()) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(Color(0x33FFFFFF))
                                .padding(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = profile.semester,
                                color = Color.White,
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                    if (profile.showStudentId && profile.studentId.isNotBlank()) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "ID  ${profile.studentId}",
                            color = Color.White,
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
            }

            if (profile.bio.isNotBlank()) {
                Spacer(modifier = Modifier.height(14.dp))
                Text(text = profile.bio, color = Color.White.copy(alpha = 0.9f))
            }
        }
    }
}

// A small box with a number and a label
@Composable
fun StatTile(value: String, label: String, modifier: Modifier = Modifier) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = GlassFill),
        border = BorderStroke(1.dp, GlassBorder),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = value,
                color = Cyan,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = label,
                color = TextSoft,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

// ---------- EDIT PROFILE ----------

@Composable
fun EditProfileScreen(state: FolioState, onBack: () -> Unit) {
    val current = state.profile ?: Profile()
    var name by remember { mutableStateOf(current.name) }
    var email by remember { mutableStateOf(current.email) }
    var university by remember { mutableStateOf(current.university) }
    var course by remember { mutableStateOf(current.course) }
    var semester by remember { mutableStateOf(current.semester) }
    var bio by remember { mutableStateOf(current.bio) }
    var studentId by remember { mutableStateOf(current.studentId) }
    var showStudentId by remember { mutableStateOf(current.showStudentId) }
    var error by remember { mutableStateOf<String?>(null) }
    var photoMessage by remember { mutableStateOf<String?>(null) }

    // The photo is saved as soon as I pick it, so it does not wait for the Save button
    val photoFile = state.profile?.photoFile ?: ""
    val photo = remember(photoFile) { state.loadImage(photoFile) }
    val pickPhoto = rememberPhotoPicker { uri -> photoMessage = state.setProfilePhoto(uri) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
    ) {
        BackHeader(title = "Edit profile", onBack = onBack)

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            // Photo
            Row(verticalAlignment = Alignment.CenterVertically) {
                PhotoBox(
                    photo = photo,
                    hint = "Add photo",
                    modifier = Modifier.size(width = 100.dp, height = 124.dp),
                    onClick = pickPhoto
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        text = if (photo == null) "Choose a photo" else "Change photo",
                        color = Cyan,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier
                            .clickable(onClick = pickPhoto)
                            .padding(vertical = 8.dp)
                    )
                    if (photo != null) {
                        Text(
                            text = "Remove photo",
                            color = Color(0xFFFF8A80),
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier
                                .clickable { state.removeProfilePhoto() }
                                .padding(vertical = 8.dp)
                        )
                    }
                }
            }
            if (photoMessage != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = photoMessage ?: "", color = Color(0xFFFF8A80))
            }
            Spacer(modifier = Modifier.height(16.dp))

            GlassField(name, { name = it }, "Full name")
            Spacer(modifier = Modifier.height(12.dp))
            GlassField(email, { email = it }, "Email address")
            Spacer(modifier = Modifier.height(12.dp))
            GlassField(university, { university = it }, "University")
            Spacer(modifier = Modifier.height(12.dp))
            GlassField(course, { course = it }, "Course")
            Spacer(modifier = Modifier.height(12.dp))
            GlassField(semester, { semester = it }, "Semester, for example Semester 5")
            Spacer(modifier = Modifier.height(12.dp))
            GlassField(bio, { bio = it }, "Short bio")
            Spacer(modifier = Modifier.height(12.dp))
            GlassField(studentId, { studentId = it }, "Student ID (optional)")
            Spacer(modifier = Modifier.height(12.dp))
            GlassCard {
                SwitchRow(
                    title = "Show student ID on my card",
                    subtitle = null,
                    checked = showStudentId,
                    onChange = { showStudentId = it }
                )
            }

            if (error != null) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(text = error ?: "", color = Color(0xFFFF8A80))
            }

            Spacer(modifier = Modifier.height(20.dp))
            GradientButton(
                text = "Save",
                onClick = {
                    error = state.updateProfile(
                        name, email, university, course, semester, bio, studentId, showStudentId
                    )
                    if (error == null) onBack()
                }
            )
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}