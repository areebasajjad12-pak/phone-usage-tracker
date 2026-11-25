# Folio

A personal student life app for Android. One place for my student profile card, projects, journal, achievements and certificates, plus a phone usage tracker that shows how my time on studies compares with my time on apps.

Working code name inside the project: `PhoneusageTracker` (the internal package name stays the same on purpose).

**Status (24 Nov 2026):** The app started as a phone usage tracker and is now being turned into a student app. The old design, login screens, dashboard and real phone usage reading are built. The student direction is planned in these documents. Next: rename to Folio, profile card, real login rules, Projects, Journal.

## What Folio will do
- Version 1: student profile card with photo, simple login, Projects, Journal, Usage (phone usage inside the app)
- Version 2: Achievements and Certificates
- Version 3: Subjects, assignments and deadlines, timetable, study timer
- Version 4: Goals and streaks, weekly report (study time against phone time), usage charts
- Version 5: Google sign-in, online sync, shareable portfolio, friends and classmates

## Tech
Kotlin, Jetpack Compose (Material 3), Android Studio. Tested on a Vivo Android phone.

## How to run it
See `docs/07-SETUP.md`.

## Files in this project
| File | What it is |
|------|------------|
| `README.md` | This page |
| `RULES.md` | How Claude and I work together |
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
Private GitHub repo: `phone-usage-tracker`.
