# Database

Short for now. It grows with Versions 3 and 5.

## Today (on the phone only)
SharedPreferences file `app_settings`:
| Key | Type | Meaning |
|-----|------|---------|
| `tracking_on` | true or false | Master switch for the dashboard |
| `hidden_apps` | set of app names | Apps hidden from the dashboard |

Usage numbers are not stored. They are read from Android each time.

## Version 3: local database (Room, on the phone)
`notification_log`
| Column | Meaning |
|--------|---------|
| id | Unique number |
| package_name | Which app sent it |
| app_name | Readable name |
| posted_at | Time it arrived |
| seen | Whether I opened it |

No title or message text is stored. Only counts and times.

## Version 5: online database (proposal)
Recommended backend: Supabase (Postgres). Not final until the backend is chosen (see 05-API.md).

| Table | Columns |
|-------|---------|
| `profiles` | id (same as the signed-in user), full_name, university, course, student_id, created_at |
| `daily_usage` | user_id, device_id, date, package_name, app_name, minutes |
| `activity_log` | user_id, date, category (study, project, extra), minutes, note |
| `user_settings` | user_id, tracking_on, hidden_apps |

Access rule (row-level security): every person can read and write only the rows where `user_id` is their own id.

Multi-device note: Android reports usage per phone. Each phone uploads its own `daily_usage` with a `device_id`, and any signed-in device can read the totals.

## Decisions waiting
- Backend choice
- Whether `hidden_apps` should sync or stay per device
- How long to keep old usage rows
