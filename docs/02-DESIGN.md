# Design

Updated: 1 Jan 2027.

## Direction: a student notebook
Folio should feel like Reebi's notebook, not a plain corporate dashboard. A cleaner, safer version of the Usage screen was tried on 1 Jan 2027 and felt too plain and corporate. The agreed direction is:

- Warm paper background (soft cream, subtle dot grid like notebook paper)
- Ink outlines: dark borders on cards and buttons, with small hard shadows, like stickers
- Sticker-like pastel cards (pink, butter yellow, mint, pale blue) instead of one flat colour everywhere
- One strong hero card per screen (for example deep blue for screen time) with a playful shape or badge so it does not feel empty
- Playful, human copy with a voice: "Today so far", "Instagram is winning today", "the main characters" for the app list
- Slight rotations on small badges are welcome; keep text straight, blocks aligned and evenly sized
- No emoji icons: use the custom line icons in `FolioIcons.kt` (emojis only in the journal mood picker)

Clean structure is still required: clear hierarchy, consistent spacing, readable contrast, tap targets at least 48 dp. Personality on top of structure, not instead of it.

## Where the code is now
- The notebook theme is implemented on `design/notebook-theme-v2` inside the existing light/dark engine in `Style.kt` (`FolioColors`, `LightColors`, `DarkColors`, `ThemeController` with the choice saved on the phone).
- Light: warm paper `#FFF3DF` with dot grid, ink `#20242E` outlines, butter `#FFD94D` buttons and active pill, sticker pink/mint/sky/lilac/peach cards, blue-to-purple hero and student cards, serif headings.
- Dark: deep plum-ink paper `#1E1B26` with dot grid, muted sticker cards, butter buttons and active pill, same hero gradient.
- Shared pieces carry the style: `GradientBackground` (dot grid), `GlassCard` (ink outline, hard shadow, optional sticker colour), `GradientButton` (butter pill, hard shadow), `BrandLogo`, `SwitchRow`, `stickerColor(seed)` for stable card colours.
- Still to do: preview and phone check, then merge.

## Navigation (built)
- Floating pill bottom bar with 5 tabs: Home, Projects, Journal, Usage, More.
- Top bar with quick-create menu, centred Folio title and Settings gear.
- Add buttons on Projects, Journal and More; detail and form screens open over the tabs with back handling.

## Screens (built)
Welcome, Login, Create account, Home dashboard (greeting, profile card, stat tiles, recent projects/journal, week strip, usage glance), Edit profile, Projects list/detail/form, Journal list/detail/form, Usage (permission, paused, total card and app rows), More (achievements and certificates list/detail/form), Settings (appearance, tracking, backup/export).

## Profile card (built)
- Gradient card (blue to purple), "STUDENT CARD" and "FOLIO" labels, ID-style photo on the left (initials when there is no photo), name, university and course, semester as a chip, student ID only when turned on, bio below.
- In the notebook redesign, keep the ID-card idea but restyle it with paper, ink and sticker colours.

## Components
In code today: `AppTheme`, `FolioColors`, `GradientBackground`, `BrandLogo`, `GradientButton`, `GlassField`, `GlassCard`, `SwitchRow`, `FolioIcon`, `HomeTab`, `StatTile`, `TotalCard`, `AppRow`, `PausedScreen`, `UsageAccessNeeded`, `TopBar`, `FloatingBar`, `BackHeader`, `StatusChip`, `EmptyHint`, `SectionLabel`.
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
- Subjects and timetable, study timer, reports and charts
