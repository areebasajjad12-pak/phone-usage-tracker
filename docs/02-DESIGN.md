# Design

Style: dark, glassy, colorful, from a reference design Reebi shared (navy to bright blue glow, dark glass fields, blue to cyan buttons). Folio keeps this look.

## Theme
- Dark only. Status bar and navigation bar transparent with white icons.

## Colors (defined in Style.kt)
| Name | Value | Use |
|------|-------|-----|
| NavyDark | #050B1F | Base background |
| NavyMid | #0B2A8A | Gradient middle |
| SkyGlow | #4FA3FF | Glow at top of welcome and login |
| BlueAccent | #6C8CFF | Gradient start, primary |
| Cyan | #56E0E0 | Gradient end, links, switches, highlights |
| GlassFill | white at 8% | Card and field background |
| GlassBorder | white at 15% | Card and field outline |
| TextSoft | #B8C4E6 | Secondary text |

Backgrounds: glow (welcome, login, create account) and a calmer inner gradient for the tabs.
Buttons: blue to cyan gradient with dark text.

## Navigation
- Bottom bar with 5 tabs: Home, Projects, Journal, Usage, More.
- Gear icon in the top right corner of the main screens opens Settings.
- "+" add button on Projects and Journal.

## Screens
Existing (keep): Welcome, Login, Create account, Permission, Usage (dashboard with total card and app rows).

New for Version 1:
1. Home: profile card at the top, three tiles below, short empty hints if nothing is added yet.
2. Edit profile: photo picker, name, university, course, semester, bio, email, optional student ID, Save.
3. Projects list and Add/Edit project form (title, link, notes).
4. Journal list (newest first) and Add/Edit entry form (title, text, date).
5. Settings: edit profile, tracking switch, phone permission button, apps to show, log out.
6. More: list with Achievements and Certificates (coming soon in Version 1).

## Profile card
- Gradient card (blue to purple), big round photo on the left or top, name in large bold text, university and course below, semester as a small chip, bio as one or two lines.
- If there is no photo, show a circle with the initials.

## Components
Existing: `GradientBackground`, `BrandLogo`, `GradientButton`, `GlassField`, `GlassCard`, `SwitchRow`, `TotalCard`, `AppRow`, `PausedScreen`, `ComingSoonScreen`.
New: `ProfileCard`, `StatTile`, `EmptyState`, `ItemCard` (for a project or journal entry), `TopBar` with title and gear, `AddButton`.

## Rules
- Every Text gets an explicit color.
- Cards 20 dp corners, big cards 28 dp, buttons fully rounded.
- No fake data in the real app. Previews use sample data only.
- Every list shows an empty state when it has nothing.
- Check every screen in the Android Studio preview before building.
- Use the app name Folio in all visible text.

## Still to design
- Achievements and Certificates screens, Subjects and timetable, study timer, reports and charts.
