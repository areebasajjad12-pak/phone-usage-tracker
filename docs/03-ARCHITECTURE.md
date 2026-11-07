# Architecture

Architecture says HOW the app is built.

## Stack now
Kotlin, Jetpack Compose with Material 3, Android Studio. No backend yet.

## Code files
All in `app/src/main/java/com/example/phoneusagetracker/`:
| File | Job |
|------|-----|
| `MainActivity.kt` | Starts the app, checks Usage Access in `onResume`, decides which screen shows (`AppRoot`) |
| `Style.kt` | Colors, theme, reusable pieces (buttons, fields, cards, switches) |
| `Data.kt` | Sample data, time formatting, `SettingsState` (saved settings) |
| `AuthScreens.kt` | Welcome, login, create account, permission screens |
| `HomeScreens.kt` | The 4-tab dashboard: Usage, Reports, Student, Settings |
| `Previews.kt` | Preview images shown in Android Studio only |

Rule: one job per file. New data-reading code goes in a new file, not into screens.

## Screen flow
Welcome -> Login or Create account -> Home.
At Home: if Usage Access is off, show the permission screen, otherwise show the 4-tab dashboard.
Login and Create account do not check anything yet (design only).

## State and storage
- `accessGranted` lives in `MainActivity` and is refreshed on every `onResume`, so turning the permission on or off in phone settings updates the app.
- `SettingsState` saves two values in SharedPreferences (`tracking_on`, `hidden_apps`). In previews it does not save.

## Planned for Version 1 (real data)
- `UsageRepository.kt`: reads usage from UsageStatsManager from midnight to now and returns a list of apps with minutes.
- Manifest: add `<queries>` so Android 11+ shows other apps' names and icons.
- The dashboard and the Settings switches read the same real list.
- Previews keep using sample data.

## Planned later
| Version | Addition |
|---------|----------|
| 3 | `NotificationListenerService` plus a local Room database (app name, time, seen). No message text. |
| 4 | Reminder scheduling (WorkManager or alarms) and Vivo battery settings |
| 5 | Google sign-in, cloud database, sync (see 04-DATABASE.md and 05-API.md) |

## Integration (future)
- Student features may later connect to Reebi's university attendance system (React frontend, Go backend). The idea: the same student account and a shared API. Not designed yet.
- Do not build any integration before Version 5.

## Design principles
- Preview first, phone test later.
- Real data and sample data are separate, so previews always work.
- Anything that touches the network or secrets goes in its own file.
