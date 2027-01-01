# Tasks

One slice at a time. Tick a slice only when it builds, looks right in the preview, and is committed.
Rule: no phone test until Reebi says she is ready.
Updated: 1 Jan 2027, to match the code in this repo. The laptop copy may be ahead — push local work before starting a new slice, so GitHub and Android Studio agree.

## Done
- [x] Setup: Android Studio, Git and GitHub, project, running on the Vivo (via APK)
- [x] Rename display name to Folio (internal package name stays `phoneusagetracker`)
- [x] Local account: create account with name, valid email and password (6+ characters); log in checks email and password; log out; session remembered
- [x] Profile saved on the phone (name, email, university, course, semester, bio, optional student ID, show/hide student ID)
- [x] Profile photo from the photo picker, copied into the app, removable; initials shown when there is no photo
- [x] Edit profile screen
- [x] Home tab: profile card, "complete your card" prompt, tiles for projects, journal this week and phone time today
- [x] Navigation: 5 tabs (Home, Projects, Journal, Usage, More), Settings from the top bar, back handling for detail/form/settings screens
- [x] Projects: list and empty state, detail screen, add/edit/delete, status (Idea / In progress / Done), description, photo, tags, start date, notes, labelled links that must start with http:// or https://
- [x] Journal: list newest first with empty state, detail screen, add/edit/delete, date, title, text and mood
- [x] Usage inside Folio: Usage tab, Usage Access permission screen, real usage reading with names and icons, most used first, Refresh, paused state
- [x] Settings: edit profile, tracking switch, phone permission button, per-app show/hide switches, log out
- [x] Achievements and Certificates (Version 2): More tab, list and empty state, detail, add/edit/delete, kind, issuer, date, description, link and photo
- [x] Sample data only in previews; real screens use real saved data and empty states
- [x] Docs package in the repo (README, RULES, TASKS, docs/01–10)

## Known problems / to verify
- [ ] GitHub shows the repo as public, but older docs said private — confirm which is intended
- [ ] Local Android Studio work (light/dark theme changes) may not be pushed yet — commit and push, then check this list again
- [ ] Real usage numbers still need a recheck on the phone after a day of normal app use
- [ ] Automated tests are still only the Android Studio template examples
- [ ] Check that the name Folio is free to use before any public release

## Now: design slice — notebook Folio
Agreed direction (1 Jan 2027): Folio should feel like a student notebook, not plain or corporate. Warm paper background, ink outlines, sticker-like pastel cards, playful copy. See `docs/02-DESIGN.md`.

- [x] Define the notebook theme tokens (paper, ink, sticker colours, hard shadows) in `Style.kt`
- [x] Redesign the Usage screen in the notebook style (light): "Today so far", hero card, sticker app rows, share-of-today bars
- [x] Carry the same style to Welcome/Login/Signup, Home, Projects, Journal, More, Settings, forms, dialogs and the bottom bar
- [ ] Check every screen in preview and on the phone when Reebi is ready; fix spacing and contrast
- [ ] Dark version of the notebook style
- [x] Previews use the new theme through `AppTheme` and `PaperBackground`
- [ ] Merge the `design/notebook-theme` pull request after review

## Then
- [ ] Phone test round (only when Reebi says she is ready) — use `docs/09-TESTING.md`
- [ ] Export/backup file, so phone-only data is not lost if the app is uninstalled
- [ ] Version 3: Subjects, assignments and deadlines, timetable, study timer
- [ ] Version 4: Goals, streaks, weekly report, usage charts
- [ ] Version 5: Google sign-in, online sync, shareable portfolio

## Decisions waiting (see PRD section 10)
- [ ] Repo public or private?
- [ ] Backend for Version 5 (recommended: Supabase)
- [ ] Journal app lock: later, or sooner?
- [ ] Check that the name Folio is free to use
