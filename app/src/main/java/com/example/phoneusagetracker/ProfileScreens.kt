package com.example.phoneusagetracker

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

private val ProfileRed = Color(0xFFC62F3C)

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
                .border(1.dp, GlassBorder, CircleShape)
                .clickable(onClick = onBack),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "←", color = Ink, style = MaterialTheme.typography.titleLarge)
        }
        Spacer(modifier = Modifier.width(14.dp))
        Text(
            text = title,
            color = Ink,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.SemiBold
        )
    }
}

// The student card at the top of Home: pastel gradient, photo on the left.
// When onEdit is given, a small Edit button shows in the top right corner.
@Composable
fun ProfileCard(profile: Profile, photo: ImageBitmap? = null, onEdit: (() -> Unit)? = null) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(
                Brush.linearGradient(listOf(Color(0xFFD3C8F2), Color(0xFFBFDDF3)))
            )
    ) {
        // A soft decorative circle in the corner
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = 40.dp, y = (-40).dp)
                .size(150.dp)
                .clip(CircleShape)
                .background(Color(0x40FFFFFF))
        )

        Column(modifier = Modifier.padding(20.dp)) {
            // Top line of the card
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "STUDENT CARD",
                    color = Ink.copy(alpha = 0.6f),
                    style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier.weight(1f)
                )
                if (onEdit != null) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(Color(0xB3FFFFFF))
                            .clickable(onClick = onEdit)
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = "✎ Edit",
                            color = Ink,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row {
                // Photo: rounded square, like an ID photo
                Box(
                    modifier = Modifier
                        .size(width = 100.dp, height = 124.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(Color(0x66FFFFFF)),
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
                            color = Ink,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                Spacer(modifier = Modifier.width(16.dp))

                // Details on the right
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = profile.name.ifBlank { "Your name" },
                        color = Ink,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = profile.university.ifBlank { "Add your university" },
                        color = Ink.copy(alpha = 0.75f),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = profile.course.ifBlank { "Add your course" },
                        color = Ink.copy(alpha = 0.75f),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (profile.semester.isNotBlank()) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(Color(0x99FFFFFF))
                                .padding(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = profile.semester,
                                color = Ink,
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                    if (profile.showStudentId && profile.studentId.isNotBlank()) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "ID  ${profile.studentId}",
                            color = Ink,
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
            }

            if (profile.bio.isNotBlank()) {
                Spacer(modifier = Modifier.height(14.dp))
                Text(text = profile.bio, color = Ink.copy(alpha = 0.8f))
            }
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
                            color = ProfileRed,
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
                Text(text = photoMessage ?: "", color = ProfileRed)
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
                Text(text = error ?: "", color = ProfileRed)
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