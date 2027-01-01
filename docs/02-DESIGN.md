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
- The notebook theme is implemented across the app in light mode on the `design/notebook-theme` branch. Tokens live in `Style.kt`: `Paper #FFF3DF`, `PaperCard #FFFCF4`, `Ink #20242E`, `Butter #FFD94D`, sticker pink/mint/sky/lilac/peach, `FolioBlue #2B5CFF`, `FolioPurple #7C4DFF`, `Coral #FF7A66`.
- Shared pieces: `PaperBackground` (dot grid), `StickerCard`, `StickerBadge`, `FolioButton`, `PaperField`, `BrandLogo`, `SwitchRow`. Headings use a serif face; body text stays sans.
- The bottom bar is ink with a butter selected pill. Usage says "Today so far", the hero card says which app "is winning today", and app rows are sticker cards whose bars show share of today.
- Still to do: preview and phone checks, then the dark notebook version. Any older local light/dark theme work should be compared before merging, so nothing is lost.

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
In code today: `AppTheme`, `PaperBackground`, `BrandLogo`, `FolioButton`, `PaperField`, `PaperTextArea`, `StickerCard`, `StickerBadge`, `SwitchRow`, `ProfileCard`, `StatTile`, `TotalCard`, `AppRow`, `PausedScreen`, `UsageAccessNeeded`, `TopBar`, `BackHeader`, `StatusChip`, `EmptyHint`, `SectionLabel`, `ComingSoonScreen`. Theme tokens live in `Style.kt` so every screen changes together.

## Rules
- Every Text gets an explicit colour.
- No fake data in the real app. Previews use sample data only.
- Every list shows an empty state when it has nothing.
- Check every screen in the Android Studio preview before building.
- Use the app name Folio in all visible text.
- Do not cover content with the bottom bar: lists need bottom padding so the last row is fully visible.
- Progress bars must mean something: say whether they show share of the day or share of the most-used app, and keep colours tied to the theme or the app, not random.

## Still to design
- Dark notebook version of every screen
- Subjects and timetable, study timer, reports and charts
