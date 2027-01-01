package com.example.phoneusagetracker

import android.content.Context
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.background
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
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ---------- THE TWO COLOR SETS: LIGHT and DARK ----------

class FolioColors(
    val ink: Color,          // main text (#12161C)
    val textSoft: Color,     // secondary / muted text (#4F5E6F)
    val cyan: Color,         // links, highlights, secondary accents (#2E6F9E)
    val blueAccent: Color,   // secondary highlight
    val onAccent: Color,     // text on soft accent
    val glassFill: Color,    // card / surface fill (#E9EEF3)
    val glassBorder: Color,  // card border outline (#BCC8D4)
    val elevatedCard: Color, // elevated card / input field fill
    val track: Color,        // progress bar track empty background
    val panel: Color,        // bottom navigation bar background (#12161C)
    val panelBorder: Color,  // bottom navigation bar border
    val surface: Color,      // menus, dialogs, solid surfaces (#E9EEF3)
    val strong: Color,       // primary action button ("+") & active pill fill (#12161C)
    val onStrong: Color,     // text/icon on primary action button & active pill (#F2F6FA)
    val heroA: Color,        // featured card gradient start (#2E6F9E)
    val heroB: Color,        // featured card gradient end (#2E6F9E)
    val cardA: Color,        // student card gradient start (#2E6F9E)
    val cardB: Color,        // student card gradient end (#2E6F9E)
    val onCard: Color,       // text on student/featured card (#F2F6FA)
    val danger: Color,       // delete and errors
    val gold: Color,         // notification/count badges
    val chipBg: Color,       // chip background
    val chipText: Color,     // chip text
    val paper: Color,        // notebook paper background
    val onPanel: Color,      // inactive icons/text on the bottom bar
    val butter: Color,       // butter yellow accent
    val stickerPink: Color,
    val stickerMint: Color,
    val stickerSky: Color,
    val stickerLilac: Color,
    val stickerPeach: Color,
    val dot: Color,          // notebook dot grid
    val onSticker: Color,    // text on sticker colours
    val background: Brush,   // screen background brush (#CFD9E3 -> #DCE3EA)
    val accent: Brush        // brand / highlight brush
)

val LightColors = FolioColors(
    ink = Color(0xFF20242E),
    textSoft = Color(0xFF5E5A66),
    cyan = Color(0xFF2B5CFF),
    blueAccent = Color(0xFF7C4DFF),
    onAccent = Color.White,
    glassFill = Color(0xFFFFFCF4),
    glassBorder = Color(0xFF20242E),
    elevatedCard = Color(0xFFFFFCF4),
    track = Color(0xFFE8DCC8),
    panel = Color(0xFF20242E),
    panelBorder = Color(0xFF20242E),
    surface = Color(0xFFFFFCF4),
    strong = Color(0xFFFFD94D),
    onStrong = Color(0xFF20242E),
    heroA = Color(0xFF2B5CFF),
    heroB = Color(0xFF7C4DFF),
    cardA = Color(0xFF2B5CFF),
    cardB = Color(0xFF7C4DFF),
    onCard = Color.White,
    danger = Color(0xFFB3261E),
    gold = Color(0xFFFFD94D),
    chipBg = Color(0xFFFFD94D),
    chipText = Color(0xFF20242E),
    paper = Color(0xFFFFF3DF),
    onPanel = Color(0xFFFFF3DF),
    butter = Color(0xFFFFD94D),
    stickerPink = Color(0xFFFFC9D6),
    stickerMint = Color(0xFFBFE8CF),
    stickerSky = Color(0xFFBFD9FF),
    stickerLilac = Color(0xFFDDD0FF),
    stickerPeach = Color(0xFFFFD9B8),
    dot = Color(0x3320242E),
    onSticker = Color(0xFF20242E),
    background = Brush.verticalGradient(listOf(Color(0xFFFFF3DF), Color(0xFFFFF3DF))),
    accent = Brush.horizontalGradient(listOf(Color(0xFF2B5CFF), Color(0xFF7C4DFF)))
)

val DarkColors = FolioColors(
    ink = Color(0xFFFFF3DF),
    textSoft = Color(0xFFCFC6B8),
    cyan = Color(0xFF8FB6FF),
    blueAccent = Color(0xFFB79CFF),
    onAccent = Color(0xFF20242E),
    glassFill = Color(0xFF2B2638),
    glassBorder = Color(0xFF8A7F72),
    elevatedCard = Color(0xFF332C44),
    track = Color(0xFF453D59),
    panel = Color(0xFF17141F),
    panelBorder = Color(0xFF8A7F72),
    surface = Color(0xFF2B2638),
    strong = Color(0xFFFFD94D),
    onStrong = Color(0xFF20242E),
    heroA = Color(0xFF2B5CFF),
    heroB = Color(0xFF7C4DFF),
    cardA = Color(0xFF2B5CFF),
    cardB = Color(0xFF7C4DFF),
    onCard = Color.White,
    danger = Color(0xFFFF8A80),
    gold = Color(0xFFFFD94D),
    chipBg = Color(0xFFFFD94D),
    chipText = Color(0xFF20242E),
    paper = Color(0xFF1E1B26),
    onPanel = Color(0xFFFFF3DF),
    butter = Color(0xFFFFD94D),
    stickerPink = Color(0xFF5A3542),
    stickerMint = Color(0xFF2F4A3A),
    stickerSky = Color(0xFF33415E),
    stickerLilac = Color(0xFF443A63),
    stickerPeach = Color(0xFF5A4030),
    dot = Color(0x33FFF3DF),
    onSticker = Color(0xFFFFF3DF),
    background = Brush.verticalGradient(listOf(Color(0xFF1E1B26), Color(0xFF1E1B26))),
    accent = Brush.horizontalGradient(listOf(Color(0xFF2B5CFF), Color(0xFF7C4DFF)))
)

val LocalFolioColors = staticCompositionLocalOf { LightColors }

// Short names for the colors of whichever theme is active.
val Ink: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.ink
val TextSoft: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.textSoft
val Cyan: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.cyan
val BlueAccent: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.blueAccent
val NavyDark: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.onAccent
val GlassFill: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.glassFill
val GlassBorder: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.glassBorder
val ElevatedCard: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.elevatedCard
val Track: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.track
val Panel: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.panel
val PanelBorder: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.panelBorder
val SurfaceSolid: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.surface
val Strong: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.strong
val OnStrong: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.onStrong
val HeroA: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.heroA
val HeroB: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.heroB
val CardA: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.cardA
val CardB: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.cardB
val OnCard: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.onCard
val Danger: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.danger
val Gold: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.gold
val ChipBg: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.chipBg
val ChipText: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.chipText

val Paper: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.paper
val OnPanel: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.onPanel
val Butter: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.butter
val StickerPink: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.stickerPink
val StickerMint: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.stickerMint
val StickerSky: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.stickerSky
val StickerLilac: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.stickerLilac
val StickerPeach: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.stickerPeach
val DotColor: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.dot
val OnSticker: Color
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.onSticker

// Same seed text always gets the same sticker colour, so cards stay stable.
@Composable
fun stickerColor(seed: String): Color {
    val colors = listOf(StickerPink, StickerMint, StickerSky, StickerLilac, StickerPeach)
    return colors[Math.floorMod(seed.hashCode(), colors.size)]
}

val pastelBrush: Brush
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.background
val glowBrush: Brush
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.background
val innerBrush: Brush
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.background
val accentBrush: Brush
    @Composable @ReadOnlyComposable get() = LocalFolioColors.current.accent

// ---------- WHICH THEME I CHOSE: light or dark (saved on the phone, defaults to light) ----------

object ThemeController {
    var mode by mutableStateOf("light")
        private set

    fun load(context: Context) {
        val saved = context.getSharedPreferences("app_settings", Context.MODE_PRIVATE)
            .getString("theme_mode", "light")
        mode = if (saved == "dark") "dark" else "light"
    }

    fun set(context: Context, newMode: String) {
        val cleanMode = if (newMode == "dark") "dark" else "light"
        mode = cleanMode
        context.getSharedPreferences("app_settings", Context.MODE_PRIVATE)
            .edit()
            .putString("theme_mode", cleanMode)
            .apply()
    }
}

@Composable
fun AppTheme(
    darkTheme: Boolean = ThemeController.mode == "dark",
    content: @Composable () -> Unit
) {
    val folio = if (darkTheme) DarkColors else LightColors

    val activity = LocalContext.current as? ComponentActivity
    SideEffect {
        if (activity != null) {
            val bars = if (darkTheme) {
                SystemBarStyle.dark(Color.Transparent.toArgb())
            } else {
                SystemBarStyle.light(Color.Transparent.toArgb(), Color.Transparent.toArgb())
            }
            activity.enableEdgeToEdge(statusBarStyle = bars, navigationBarStyle = bars)
        }
    }

    val scheme = if (darkTheme) {
        darkColorScheme(
            primary = folio.strong,
            onPrimary = folio.onStrong,
            background = folio.paper,
            onBackground = folio.ink,
            surface = folio.surface,
            onSurface = folio.ink,
            surfaceVariant = folio.elevatedCard,
            onSurfaceVariant = folio.textSoft
        )
    } else {
        lightColorScheme(
            primary = folio.strong,
            onPrimary = folio.onStrong,
            background = folio.paper,
            onBackground = folio.ink,
            surface = folio.surface,
            onSurface = folio.ink,
            surfaceVariant = folio.elevatedCard,
            onSurfaceVariant = folio.textSoft
        )
    }

    val typography = Typography(
        displayMedium = TextStyle(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 42.sp, lineHeight = 48.sp),
        displaySmall = TextStyle(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 36.sp, lineHeight = 42.sp),
        headlineLarge = TextStyle(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 32.sp, lineHeight = 38.sp),
        headlineMedium = TextStyle(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 28.sp, lineHeight = 34.sp),
        headlineSmall = TextStyle(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 24.sp, lineHeight = 30.sp),
        titleLarge = TextStyle(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 21.sp, lineHeight = 27.sp)
    )

    CompositionLocalProvider(LocalFolioColors provides folio) {
        MaterialTheme(colorScheme = scheme, typography = typography, content = content)
    }
}

// ---------- REUSABLE PIECES ----------

@Composable
fun GradientBackground(brush: Brush = pastelBrush, content: @Composable () -> Unit) {
    val dotColor = DotColor
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brush)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val step = 22.dp.toPx()
            val radius = 1.4.dp.toPx()
            var y = step
            while (y < size.height) {
                var x = step
                while (x < size.width) {
                    drawCircle(color = dotColor, radius = radius, center = androidx.compose.ui.geometry.Offset(x, y))
                    x += step
                }
                y += step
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
                .size(32.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Butter)
                .border(1.5.dp, Ink, RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text("F", color = OnStrong, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = "Folio",
            color = Ink,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold
        )
    }
}

// The main button: a solid pill
@Composable
fun GradientButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
  Box(modifier = modifier.fillMaxWidth().padding(end = 3.dp, bottom = 3.dp)) {
    Box(
        modifier = Modifier
            .matchParentSize()
            .offset(x = 3.dp, y = 3.dp)
            .clip(RoundedCornerShape(27.dp))
            .background(Ink)
    )
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(54.dp)
            .clip(RoundedCornerShape(27.dp))
            .background(Strong)
            .border(1.5.dp, Ink, RoundedCornerShape(27.dp))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = OnStrong,
            fontWeight = FontWeight.SemiBold,
            style = MaterialTheme.typography.titleMedium
        )
    }
  }
}

@Composable
fun GlassField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    isPassword: Boolean = false
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder, color = TextSoft) },
        singleLine = true,
        visualTransformation = if (isPassword) PasswordVisualTransformation()
        else VisualTransformation.None,
        shape = RoundedCornerShape(18.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = ElevatedCard,
            unfocusedContainerColor = ElevatedCard,
            focusedBorderColor = Cyan,
            unfocusedBorderColor = GlassBorder,
            focusedTextColor = Ink,
            unfocusedTextColor = Ink,
            cursorColor = Cyan
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

// A card styled with theme container and border
@Composable
fun GlassCard(containerColor: Color? = null, content: @Composable () -> Unit) {
  Box(modifier = Modifier.fillMaxWidth().padding(end = 3.dp, bottom = 3.dp)) {
    Box(
        modifier = Modifier
            .matchParentSize()
            .offset(x = 3.dp, y = 3.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(Ink)
    )
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor ?: GlassFill),
        border = BorderStroke(1.5.dp, GlassBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            content()
        }
    }
  }
}

// A title on the left and an on/off switch on the right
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
                    color = TextSoft,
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
                checkedTrackColor = Cyan,
                checkedBorderColor = Ink,
                uncheckedThumbColor = GlassFill,
                uncheckedTrackColor = StickerPink,
                uncheckedBorderColor = GlassBorder
            )
        )
    }
}