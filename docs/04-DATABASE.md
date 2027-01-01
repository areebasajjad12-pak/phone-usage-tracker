# Database

Everything is stored on the phone. No online database yet.
Updated: 1 Jan 2027, to match the code.

## Where
| Data | Storage |
|------|---------|
| Profile (including password salt and hash) | `profile.json` in the app's private folder |
| Projects | `projects.json` |
| Journal | `journal.json` |
| Achievements and certificates | `credentials.json` |
| Photos (profile, project, credential) | Image files in the app's private `images` folder; the file name is saved in the record |
| Settings | SharedPreferences `app_settings`: `tracking_on`, `hidden_apps` |
| Session | SharedPreferences `session`: logged-in flag |
| Phone usage | Not stored. Read from Android each time. |

All JSON is written with Android's built-in `org.json`. No database library yet — decided, not waiting.

## Profile
| Field | Meaning |
|-------|---------|
| name | Full name (required) |
| email | Required, valid format, stored lower-case, not shown on the card face |
| university | Text |
| course | Text |
| semester | Text, for example "Semester 5" |
| bio | Short text |
| studentId | Optional |
| showStudentId | true or false, default false |
| photoFile | File name of the saved photo, may be empty |
| passwordSalt | Random salt for the password hash |
| passwordHash | SHA-256 hash of salt + password. The password itself is never saved. |

## Project
`id`, `title` (required), `description`, `photoFile`, `status` (`Idea`, `In progress` or `Done`), `links` (list of label + url; url must start with http:// or https://), `tags` (list), `startDate` (free text, for example "Oct 2026"), `notes`, `createdAt`.

## Journal entry
`id`, `dateMillis` (midnight of the day the entry is about), `title` (optional), `text` (required), `mood` (one of five emoji moods, may be empty), `createdAt`. Listed newest day first.

## Achievement / certificate
One record type, `Credential`, with `kind` = `Achievement` or `Certificate`: `id`, `kind`, `title`, `issuer`, `date` (free text, for example "Mar 2026"), `description`, `link`, `photoFile`, `createdAt`.

## Version 3 and 4 additions (planned)
Subject: id, name, teacher, color.
Assignment: id, subjectId, title, dueDate, done.
StudySession: id, subjectId (optional), startedAt, minutes.
Goal: id, title, target, period.

## Version 5: online database (proposal)
Recommended backend: Supabase (Postgres), not final.
Tables: `profiles`, `projects`, `journal_entries`, `achievements`, `certificates`, `study_sessions`, `daily_usage` (user_id, device_id, date, package_name, app_name, minutes).
Access rule (row-level security): each user reads and writes only rows with their own `user_id`.
Photos go to cloud storage with the same private rule.
Passwords do not move to the cloud: Version 5 uses Google sign-in, and the local salt/hash stays on the phone.

## Backup warning
Phone-only data is lost if the app is uninstalled or the phone is lost. Until sync exists, add an export option (a file the user can save) before relying on it. This is on the task list.

## Decisions waiting
- Export/backup format
- Whether hidden apps sync across devices
- How long to keep old usage rows online
