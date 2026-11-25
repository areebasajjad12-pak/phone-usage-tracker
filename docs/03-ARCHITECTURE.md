# Architecture and Technical Requirements (TRD)

Architecture says HOW the app is built. The technical requirements are at the end.

## Stack
Kotlin, Jetpack Compose with Material 3, Android Studio. No backend, no internet, no extra libraries in Version 1.

## Existing code files
All in `app/src/main/java/com/example/phoneusagetracker/`:
| File | Job |
|------|-----|
| `MainActivity.kt` | Starts the app, checks Usage Access on resume, chooses the screen |
| `Style.kt` | Colors, theme, reusable pieces |
| `Data.kt` | Sample data, time formatting, `SettingsState`, `AppUsage` |
| `UsageRepository.kt` | Reads today's usage from Android |
| `AuthScreens.kt` | Welcome, login, create account, permission |
| `HomeScreens.kt` | Old tab screens (to be split up, see below) |
| `Previews.kt` | Preview images, Android Studio only |

## Planned files for Folio
| File | Job |
|------|-----|
| `Models.kt` | Data classes: `Profile`, `Project`, `JournalEntry` |
| `Storage.kt` | Saves and loads the data on the phone |
| `ProfileScreens.kt` | Home tab, profile card, edit profile |
| `ProjectScreens.kt` | Projects list and form |
| `JournalScreens.kt` | Journal list and form |
| `UsageScreens.kt` | Usage tab (moved out of HomeScreens) |
| `SettingsScreens.kt` | Settings behind the gear icon |
| `AppNavigation.kt` | Bottom bar, top bar, which tab shows |

Rule: one job per file. Screens never read or write files directly, they call `Storage.kt`.

## Screen flow
Welcome, then Login or Create account (name and valid email required), then the permission gate only when the user opens the Usage tab, then the app with 5 tabs. Settings opens from the gear.
Note: Usage Access should no longer block the whole app. It only matters on the Usage tab.

## State and storage (Version 1)
- Profile, projects and journal entries are saved as simple JSON text files inside the app's private folder, using Android's built-in `org.json`. No database library.
- The profile photo is picked with Android's photo picker (no permission needed), copied into the app's folder, and stored by file name.
- Settings stay in SharedPreferences (`tracking_on`, `hidden_apps`).
- Each list is loaded when the app starts and saved after every change.

## Why not a database yet
Room needs extra build setup, which adds risk for a beginner. Text lists this small work fine as files. We move to Room or the cloud when sync starts (Version 5).

## Data flow
Screen, then a state holder (a small class), then `Storage.kt`, then the phone's files. Screens only show what the state holder gives them.

## Planned later
| Version | Addition |
|---------|----------|
| 2 | Achievements and Certificates lists (same pattern as Projects) |
| 3 | Study timer service, reminders (WorkManager or alarms) |
| 4 | Charts, weekly report joining study time with usage |
| 5 | Google sign-in, backend, sync, portfolio sharing |

## Integration (future)
Folio may later link with Reebi's university attendance system (React and Go) through a shared account and API. Not designed yet. Do not build any integration before Version 5.

## Technical requirements (TRD)
| Area | Requirement |
|------|-------------|
| Platform | Android, default minimum SDK from the project template |
| Offline | The whole of Version 1 works with no internet |
| Persistence | All user data survives closing and reopening the app |
| Performance | Home opens in under 2 seconds with up to 200 entries |
| Photos | Resized before saving, maximum around 1024 pixels wide |
| Validation | Email must look like an email, required fields cannot be empty, links must start with http |
| Safety | Reading or saving must never crash the app (catch errors and show a message) |
| Accessibility | Text readable on dark background, tap targets at least 48 dp |
| Privacy | No network calls, no analytics, no notification text |
| Code | No fake data outside previews, one job per file |
| Build | `.\gradlew.bat assembleDebug` must pass before every commit |
