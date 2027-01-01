# Design

Updated: 1 Jan 2027.

## Direction: a student notebook
Folio should feel like Reebi's notebook, not a plain corporate dashboard. A cleaner, safer version of the Usage screen was tried on 1 Jan 2027 and felt too plain and corporate. The agreed direction is:

- Warm paper background (soft cream, subtle dot grid like notebook paper)
- Ink outlines: dark borders on cards and buttons, with small hard shadows, like stickers
- Sticker-like pastel cards (pink, butter yellow, mint, pale blue) instead of one flat colour everywhere
- One strong hero card per screen (for example deep blue for screen time) with a playful shape or badge so it does not feel empty
- Playful, human copy with a voice: "Today so far", "Instagram is winning today", "the main characters" for the app list
- Slight rotations on small badges and buttons are welcome; keep text straight and readable

Clean structure is still required: clear hierarchy, consistent spacing, readable contrast, tap targets at least 48 dp. Personality on top of structure, not instead of it.

## Where the code is now
- The code in this repo still uses the earlier dark, glassy navy/blue style defined in `Style.kt` (`NavyDark #050B1F`, `NavyMid #0B2A8A`, `SkyGlow #4FA3FF`, `BlueAccent #6C8CFF`, `Cyan #56E0E0`, glass fills and borders, `TextSoft #B8C4E6`).
- Light-theme and light/dark theme work has been done locally in Android Studio; check it is committed and pushed before redesigning, so the redesign starts from the newest code.
- The notebook redesign is the current slice. It is agreed, but not yet implemented in this repo. Start with Usage (light), then Home, Projects, Journal, More and Settings, then the dark version.

## Navigation (built)
- Bottom bar with 5 tabs: Home, Projects, Journal, Usage, More.
- Settings opens from the top bar, not a bottom tab.
- Add buttons on Projects, Journal and More; detail and form screens open over the tabs with back handling.

## Screens (built)
Welcome, Login, Create account, Home (profile card, complete-your-card prompt, three tiles), Edit profile, Projects list/detail/form, Journal list/detail/form, Usage (permission, paused, total card and app rows), More (achievements and certificates list/detail/form), Settings.

## Profile card (built)
- Gradient card (blue to purple), "STUDENT CARD" and "FOLIO" labels, ID-style photo on the left (initials when there is no photo), name, university and course, semester as a chip, student ID only when turned on, bio below.
- In the notebook redesign, keep the ID-card idea but restyle it with paper, ink and sticker colours.

## Components
In code today: `AppTheme`, `GradientBackground`, `BrandLogo`, `GradientButton`, `GlassField`, `GlassCard`, `SwitchRow`, `ProfileCard`, `StatTile`, `TotalCard`, `AppRow`, `PausedScreen`, `UsageAccessNeeded`, `TopBar`, `BackHeader`, `StatusChip`, `EmptyHint`, `SectionLabel`, `ComingSoonScreen`.
For the redesign, theme tokens (paper, ink, pastel card colours, hard shadow) should live in one place so every screen changes together.

## Rules
- Every Text gets an explicit colour.
- No fake data in the real app. Previews use sample data only.
- Every list shows an empty state when it has nothing.
- Check every screen in the Android Studio preview before building.
- Use the app name Folio in all visible text.
- Do not cover content with the bottom bar: lists need bottom padding so the last row is fully visible.
- Progress bars must mean something: say whether they show share of the day or share of the most-used app, and keep colours tied to the theme or the app, not random.

## Still to design
- Notebook versions of every screen, light and dark
- Subjects and timetable, study timer, reports and charts
