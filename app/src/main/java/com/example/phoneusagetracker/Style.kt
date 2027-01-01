package com.example.phoneusagetracker

import android.content.Context
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.phoneusagetracker.ui.theme.DarkBackground
import com.example.phoneusagetracker.ui.theme.DarkBorder
import com.example.phoneusagetracker.ui.theme.DarkElevatedSurface
import com.example.phoneusagetracker.ui.theme.DarkNavBackground
import com.example.phoneusagetracker.ui.theme.DarkPrimaryText
import com.example.phoneusagetracker.ui.theme.DarkSecondaryText
import com.example.phoneusagetracker.ui.theme.DarkSurface
import com.example.phoneusagetracker.ui.theme.LightBackgroundEnd
import com.example.phoneusagetracker.ui.theme.LightBackgroundStart
import com.example.phoneusagetracker.ui.theme.LightBorder
import com.example.phoneusagetracker.ui.theme.LightChipBackground
import com.example.phoneusagetracker.ui.theme.LightChipText
import com.example.phoneusagetracker.ui.theme.LightOceanBlue
import com.example.phoneusagetracker.ui.theme.LightOceanBlueSecondary
import com.example.phoneusagetracker.ui.theme.LightOnDarkText
import com.example.phoneusagetracker.ui.theme.LightPrimaryText
import com.example.phoneusagetracker.ui.theme.LightSecondaryText
import com.example.phoneusagetracker.ui.theme.LightSurface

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
    val chipBg: Color,       // chip background (#D6DFE8)
    val chipText: Color,     // chip text (#1E293B)
    val background: Brush,   // screen background brush (#CFD9E3 -> #DCE3EA)
    val accent: Brush        // brand / highlight brush
)

val LightColors = FolioColors(
    ink = LightPrimaryText,             // #12161C
    textSoft = LightSecondaryText,       // #4F5E6F
    cyan = LightOceanBlue,              // #2E6F9E (Ocean Blue)
    blueAccent = LightOceanBlueSecondary,// #3B82B6
    onAccent = LightOnDarkText,         // #F2F6FA
    glassFill = LightSurface,            // #E9EEF3 (Frosted light grey-blue)
    glassBorder = LightBorder,           // #BCC8D4 (1dp subtle slate border)
    elevatedCard = Color(0xFFDFE6ED),    // Frosted input field
    track = LightBorder,                 // #BCC8D4
    panel = LightPrimaryText,            // #12161C (Deep Charcoal-slate bottom nav)
    panelBorder = Color(0xFF2A3441),
    surface = LightSurface,              // #E9EEF3
    strong = LightPrimaryText,           // #12161C (Deep Charcoal-slate)
    onStrong = LightOnDarkText,          // #F2F6FA
    heroA = LightOceanBlue,              // #2E6F9E
    heroB = LightOceanBlue,              // #2E6F9E
    cardA = LightOceanBlue,              // #2E6F9E
    cardB = LightOceanBlue,              // #2E6F9E
    onCard = LightOnDarkText,            // #F2F6FA
    danger = Color(0xFFE53E3E),
    gold = Color(0xFFD97706),
    chipBg = LightChipBackground,        // #D6DFE8
    chipText = LightChipText,            // #1E293B
    background = Brush.verticalGradient(
        listOf(LightBackgroundStart, LightBackgroundEnd) // #CFD9E3 -> #DCE3EA
    ),
    accent = Brush.horizontalGradient(listOf(LightOceanBlue, LightOceanBlueSecondary))
)

val DarkColors = FolioColors(
    ink = DarkPrimaryText,               // #F2F2F5
    textSoft = DarkSecondaryText,         // #B4B4BC
    cyan = DarkPrimaryText,              // #F2F2F5
    blueAccent = DarkSecondaryText,      // #B4B4BC
    onAccent = DarkBackground,           // #0B0B0D
    glassFill = DarkSurface,             // #16161A
    glassBorder = DarkBorder,            // #2A2A30
    elevatedCard = DarkElevatedSurface,  // #202026
    track = DarkBorder,                  // #2A2A30
    panel = DarkNavBackground,           // #141418
    panelBorder = DarkBorder,            // #2A2A30
    surface = DarkSurface,               // #16161A
    strong = DarkPrimaryText,            // #F2F2F5 (Lightest Grey)
    onStrong = DarkBackground,           // #0B0B0D (Black)
    heroA = DarkElevatedSurface,         // #202026
    heroB = DarkSurface,                 // #16161A
    cardA = DarkElevatedSurface,         // #202026
    cardB = DarkSurface,                 // #16161A
    onCard = DarkPrimaryText,            // #F2F2F5
    danger = Color(0xFFFF6B6B),
    gold = Color(0xFFF5C842),
    chipBg = Color(0xFF2A2A30),
    chipText = DarkPrimaryText,
    background = Brush.verticalGradient(listOf(DarkBackground, DarkBackground)),
    accent = Brush.horizontalGradient(listOf(DarkPrimaryText, Color(0xFFD0D0D8)))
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
            background = DarkBackground,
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
            background = LightBackgroundStart,
            onBackground = folio.ink,
            surface = folio.surface,
            onSurface = folio.ink,
            surfaceVariant = folio.elevatedCard,
            onSurfaceVariant = folio.textSoft
        )
    }

    CompositionLocalProvider(LocalFolioColors provides folio) {
        MaterialTheme(colorScheme = scheme, content = content)
    }
}

// ---------- REUSABLE PIECES ----------

@Composable
fun GradientBackground(brush: Brush = pastelBrush, content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brush)
    ) {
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
                .background(accentBrush),
            contentAlignment = Alignment.Center
        ) {
            Text("F", color = OnCard, fontWeight = FontWeight.Bold)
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
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp)
            .clip(RoundedCornerShape(27.dp))
            .background(Strong)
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
            focusedBorderColor = Ink,
            unfocusedBorderColor = GlassBorder,
            focusedTextColor = Ink,
            unfocusedTextColor = Ink,
            cursorColor = Ink
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

// A card styled with theme container and border
@Composable
fun GlassCard(content: @Composable () -> Unit) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = GlassFill),
        border = BorderStroke(1.dp, GlassBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            content()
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
                checkedThumbColor = OnStrong,
                checkedTrackColor = Strong,
                checkedBorderColor = Color.Transparent,
                uncheckedThumbColor = TextSoft,
                uncheckedTrackColor = Track,
                uncheckedBorderColor = GlassBorder
            )
        )
    }
}