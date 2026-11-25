# Database

Version 1 stores everything on the phone. No online database yet.

## Where
| Data | Storage |
|------|---------|
| Profile | `profile.json` in the app's private folder |
| Profile photo | Image file in the app's private folder, name saved in the profile |
| Projects | `projects.json` |
| Journal | `journal.json` |
| Settings | SharedPreferences `app_settings`: `tracking_on`, `hidden_apps` |
| Phone usage | Not stored. Read from Android each time. |

## Profile
| Field | Meaning |
|-------|---------|
| name | Full name (required) |
| email | Required, valid format, not shown on the card face |
| university | Text |
| course | Text |
| semester | Text, for example "Semester 5" |
| bio | Short text |
| studentId | Optional |
| showStudentId | true or false, default false |
| photoFile | File name of the saved photo, may be empty |

## Project
id, title (required), link (optional, must start with http), notes, createdAt.

## Journal entry
id, date, title (optional), text (required), createdAt.

## Version 2 additions
Achievement: id, title, issuer, date, link, photoFile.
Certificate: id, title, issuer, date, link, photoFile.

## Version 3 and 4 additions
Subject: id, name, teacher, color.
Assignment: id, subjectId, title, dueDate, done.
StudySession: id, subjectId (optional), startedAt, minutes.
Goal: id, title, target, period.

## Version 5: online database (proposal)
Recommended backend: Supabase (Postgres), not final.
Tables: `profiles`, `projects`, `journal_entries`, `achievements`, `certificates`, `study_sessions`, `daily_usage` (user_id, device_id, date, package_name, app_name, minutes).
Access rule (row-level security): each user reads and writes only rows with their own `user_id`.
Photos go to cloud storage with the same private rule.

## Backup warning
Phone-only data is lost if the app is uninstalled or the phone is lost. Until sync exists, add an export option (a file the user can save) before relying on it.

## Decisions waiting
- JSON files or Room for Version 1 (recommended: files)
- Whether hidden apps sync across devices
- How long to keep old usage rows online
