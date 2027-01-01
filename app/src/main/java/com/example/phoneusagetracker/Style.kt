package com.example.phoneusagetracker

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ---------- NOTEBOOK THEME TOKENS ----------
// Folio is a student notebook: warm paper, ink outlines, sticker colours.
// It should never feel plain or corporate. See docs/02-DESIGN.md.

val Paper = Color(0xFFFFF3DF)
val PaperCard = Color(0xFFFFFCF4)
val Ink = Color(0xFF20242E)
val InkSoft = Color(0xFF5E5A66)
val Butter = Color(0xFFFFD94D)
val StickerPink = Color(0xFFFFC9D6)
val StickerMint = Color(0xFFBFE8CF)
val StickerSky = Color(0xFFBFD9FF)
val StickerLilac = Color(0xFFDDD0FF)
val StickerPeach = Color(0xFFFFD9B8)
val FolioBlue = Color(0xFF2B5CFF)
val FolioPurple = Color(0xFF7C4DFF)
val Coral = Color(0xFFFF7A66)
val ErrorInk = Color(0xFFB3261E)

// Pastel cards rotate through these, like stickers in a notebook.
val stickerColors = listOf(StickerPink, StickerMint, StickerSky, Butter, StickerLilac, StickerPeach)

fun stickerColor(seed: String): Color {
    if (seed.isEmpty()) return StickerSky
    val index = seed.sumOf { it.code } % stickerColors.size
    return stickerColors[index]
}

private val folioTypography = Typography(
    displayLarge = TextStyle(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 57.sp, lineHeight = 64.sp),
    displayMedium = TextStyle(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 45.sp, lineHeight = 52.sp),
    displaySmall = TextStyle(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 36.sp, lineHeight = 44.sp),
    headlineLarge = TextStyle(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 32.sp, lineHeight = 40.sp),
    headlineMedium = TextStyle(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 28.sp, lineHeight = 36.sp),
    headlineSmall = TextStyle(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 24.sp, lineHeight = 32.sp),
    titleLarge = TextStyle(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 22.sp, lineHeight = 28.sp),
    titleMedium = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 16.sp, lineHeight = 24.sp),
    titleSmall = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 14.sp, lineHeight = 20.sp),
    bodyLarge = TextStyle(fontSize = 16.sp, lineHeight = 24.sp),
    bodyMedium = TextStyle(fontSize = 14.sp, lineHeight = 20.sp),
    bodySmall = TextStyle(fontSize = 12.sp, lineHeight = 16.sp),
    labelLarge = TextStyle(fontWeight = FontWeight.Bold, fontSize = 14.sp, lineHeight = 20.sp),
    labelMedium = TextStyle(fontWeight = FontWeight.Bold, fontSize = 12.sp, lineHeight = 16.sp),
    labelSmall = TextStyle(fontWeight = FontWeight.Bold, fontSize = 11.sp, lineHeight = 16.sp)
)

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    val colors = lightColorScheme(
        primary = FolioBlue,
        onPrimary = Color.White,
        primaryContainer = StickerSky,
        onPrimaryContainer = Ink,
        secondary = Coral,
        onSecondary = Ink,
        secondaryContainer = StickerPink,
        onSecondaryContainer = Ink,
        tertiary = Butter,
        onTertiary = Ink,
        tertiaryContainer = Butter,
        onTertiaryContainer = Ink,
        background = Paper,
        onBackground = Ink,
        surface = PaperCard,
        onSurface = Ink,
        surfaceVariant = StickerSky,
        onSurfaceVariant = InkSoft,
        outline = Ink,
        outlineVariant = InkSoft,
        error = ErrorInk,
        onError = Color.White
    )
    MaterialTheme(colorScheme = colors, typography = folioTypography, content = content)
}

// ---------- REUSABLE PIECES ----------

// Warm paper with a notebook dot grid behind every screen.
@Composable
fun PaperBackground(content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Paper)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val step = 24.dp.toPx()
            val radius = 1.6.dp.toPx()
            var x = step / 2
            while (x < size.width) {
                var y = step / 2
                while (y < size.height) {
                    drawCircle(color = Ink.copy(alpha = 0.10f), radius = radius, center = Offset(x, y))
                    y += step
                }
                x += step
            }
        }
        content()
    }
}

@Composable
fun BrandLogo() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .rotate(-4f)
                .clip(RoundedCornerShape(11.dp))
                .background(Butter)
                .border(1.5.dp, Ink, RoundedCornerShape(11.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                "F",
                color = Ink,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleLarge
            )
        }
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = "Folio",
            color = Ink,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.width(4.dp))
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(RoundedCornerShape(50))
                .background(Coral)
                .border(1.5.dp, Ink, RoundedCornerShape(50))
        )
    }
}

// The main button: a butter sticker with an ink outline and hard shadow.
@Composable
fun FolioButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxWidth().padding(end = 4.dp, bottom = 4.dp)) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .offset(x = 4.dp, y = 4.dp)
                .clip(RoundedCornerShape(50))
                .background(Ink)
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .clip(RoundedCornerShape(50))
                .background(Butter)
                .border(1.5.dp, Ink, RoundedCornerShape(50))
                .clickable(onClick = onClick),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                color = Ink,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

@Composable
fun PaperField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    isPassword: Boolean = false
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder, color = InkSoft) },
        singleLine = true,
        visualTransformation = if (isPassword) PasswordVisualTransformation()
        else VisualTransformation.None,
        shape = RoundedCornerShape(16.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = PaperCard,
            unfocusedContainerColor = PaperCard,
            focusedBorderColor = FolioBlue,
            unfocusedBorderColor = Ink,
            focusedTextColor = Ink,
            unfocusedTextColor = Ink,
            cursorColor = Coral
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

// A sticker card: paper fill, ink outline, hard offset shadow.
@Composable
fun StickerCard(
    modifier: Modifier = Modifier,
    containerColor: Color = PaperCard,
    content: @Composable () -> Unit
) {
    Box(modifier = modifier.fillMaxWidth().padding(end = 4.dp, bottom = 4.dp)) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .offset(x = 4.dp, y = 4.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(Ink)
        )
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = containerColor),
            border = BorderStroke(1.5.dp, Ink),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                content()
            }
        }
    }
}

// A small tilted label, like a sticker stuck on the page.
@Composable
fun StickerBadge(text: String, containerColor: Color = Butter, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .rotate(-2f)
            .clip(RoundedCornerShape(50))
            .background(containerColor)
            .border(1.5.dp, Ink, RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 5.dp)
    ) {
        Text(
            text = text,
            color = Ink,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold
        )
    }
}

// A title on the left and an on/off switch on the right.
@Composable
fun SwitchRow(
    title: String,
    subtitle: String?,
    checked: Boolean,
    onChange: (Boolean) -> Unit
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                color = Ink,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    color = InkSoft,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
        Spacer(modifier = Modifier.width(12.dp))
        Switch(
            checked = checked,
            onCheckedChange = onChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Butter,
                checkedTrackColor = FolioBlue,
                checkedBorderColor = Ink,
                uncheckedThumbColor = PaperCard,
                uncheckedTrackColor = StickerPink,
                uncheckedBorderColor = Ink
            )
        )
    }
}
