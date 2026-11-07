# Design

Style: dark, glassy, colorful. The look comes from a reference design Reebi shared (navy to bright blue glow, dark glass fields, blue to cyan buttons).

## Theme
- Dark only (the whole app)
- Status bar and navigation bar: transparent, white icons

## Colors (defined in Style.kt)
| Name | Value | Use |
|------|-------|-----|
| NavyDark | #050B1F | Base background |
| NavyMid | #0B2A8A | Gradient middle |
| SkyGlow | #4FA3FF | Glow at the top of welcome and login |
| BlueAccent | #6C8CFF | Gradient start, primary color |
| Cyan | #56E0E0 | Gradient end, links, switches, highlights |
| GlassFill | white at 8% | Card and field background |
| GlassBorder | white at 15% | Card and field outline |
| TextSoft | #B8C4E6 | Secondary text |

Backgrounds:
- Glow (welcome, login, create account, permission): SkyGlow to NavyMid to NavyDark
- Inner (dashboard tabs): #0A1A4A to NavyDark
Buttons: blue to cyan horizontal gradient, dark text.

## Screens
1. Welcome: logo, small label, large headline with cyan word, short text, round arrow button
2. Login: email, password, "Forgot Password?", Log in, "Create an account? Sign Up"
3. Create account: full name, email, password, Continue, "Have an account? Log in"
4. Permission: title, explanation, Open Settings
5. Dashboard (4 bottom tabs):
   - Usage: "Today", total card (blue to teal gradient), "Your apps" list
   - Reports: placeholder
   - Student: student card (blue to purple gradient) and activity rows
   - Settings: master switch, phone permission button, per-app switches

## Components
- `GradientBackground`, `BrandLogo`, `GradientButton`
- `GlassField` (text field), `GlassCard`, `SwitchRow`
- `TotalCard`, `AppRow` (colored circle, name, time, progress bar), `StudentCard`
- `PausedScreen`, `ComingSoonScreen`

## Rules
- Always give every Text an explicit color (cards do not set one for us).
- Rounded corners: cards 20 dp, big cards 28 dp, buttons fully rounded.
- Use real app icons in Version 1 instead of the first-letter circles.
- Check changes in the Android Studio preview (Previews.kt) before building.

## Still to design
- Reports tab charts
- Notification history screen
- Real student card fields
- Empty and loading states
