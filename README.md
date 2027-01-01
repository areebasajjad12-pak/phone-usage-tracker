# Folio

A personal student life app for Android. One place for my student profile card, projects, journal, achievements and certificates, plus a phone usage tracker that shows how much time I spend on apps.

Working code name inside the project: `PhoneusageTracker` (the internal package name stays the same on purpose). The display name is **Folio**.

**Status (1 Jan 2027):** Version 1 and the achievements/certificates part of Version 2 are built in this repo: local account, profile card and photo, Home tiles, Projects, Journal, Usage, More (achievements and certificates), and Settings. Data is saved on the phone; there is no backend or online sync yet. The notebook-inspired look described in `docs/02-DESIGN.md` — warm paper, ink outlines, sticker-like cards and playful copy, instead of a plain corporate style — is implemented across the app in light mode on the `design/notebook-theme` branch. The dark notebook version is still to do.

> Sync note: check `git status` before editing. Work done in Android Studio is only in this repo after it has been committed and pushed; the laptop copy can be ahead of GitHub.

## What Folio does now
- Local account: create account and log in with email and password, log out, session remembered on the phone
- Home: student profile card (photo or initials, university, course, semester, bio, optional student ID) and tiles for projects, journal entries this week, and phone time today
- Projects: list, detail, add/edit/delete, status, description, photo, tags, start date, notes and labelled links
- Journal: entries by date with title, text and mood; add/edit/delete
- Usage: today's real phone usage with app names and icons, most used first, Refresh, tracking switch and hidden apps
- More: achievements and certificates with issuer, date, description, link and photo; add/edit/delete
- Settings: edit profile, tracking and permission controls, apps to show, log out

## Roadmap
- Next: check the notebook theme in preview and on the phone, then build the dark notebook version
- Version 3: Subjects, assignments and deadlines, timetable, study timer
- Version 4: Goals and streaks, weekly report (study time against phone time), usage charts
- Version 5: Google sign-in, online sync, shareable portfolio, friends and classmates

## Tech
Kotlin, Jetpack Compose (Material 3), Android Studio. Minimum SDK 24, target/compile SDK 37. No backend, no internet permission and no extra libraries yet. Tested on a Vivo Android phone via APK.

## How to run it
See `docs/07-SETUP.md`.

## Files in this project
| File | What it is |
|------|------------|
| `README.md` | This page |
| `RULES.md` | How AI assistants and I work together |
| `TASKS.md` | The checklist, one slice at a time |
| `docs/01-PRD.md` | What we are building and why |
| `docs/02-DESIGN.md` | Look, screens, components |
| `docs/03-ARCHITECTURE.md` | How it is built, plus technical requirements (TRD) |
| `docs/04-DATABASE.md` | What is saved and where |
| `docs/05-API.md` | Backend plan for later |
| `docs/06-AUTH-SECURITY.md` | Login, privacy, security |
| `docs/07-SETUP.md` | Laptop and phone setup, including Vivo fixes |
| `docs/08-FEATURES.md` | Feature plan and status |
| `docs/09-TESTING.md` | Test checklists |
| `docs/10-DEBUGGING.md` | Problems we hit and fixes |

## Repository
GitHub repo: `areebasajjad12-pak/phone-usage-tracker`.

Note (1 Jan 2027): GitHub currently shows this repo as **public**, even though older docs called it private. Confirm that is intentional, or change it in the repo settings.
