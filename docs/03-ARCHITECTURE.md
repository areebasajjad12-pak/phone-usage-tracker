# Architecture and Technical Requirements (TRD)

Architecture says HOW the app is built. The technical requirements are at the end.
Updated: 1 Jan 2027, to match the code in this repo.

## Stack
Kotlin, Jetpack Compose with Material 3, Android Studio. One Android module (`app`). Minimum SDK 24, target/compile SDK 37, Java 11 compile options. No backend, no internet permission, no extra libraries beyond AndroidX/Compose. The only special permission is Usage Access (`PACKAGE_USAGE_STATS`), plus a `<queries>` block so the app can see launcher app names and icons.

## Code files
All in `app/src/main/java/com/example/phoneusagetracker/`:
| File | Job |
|------|-----|
| `MainActivity.kt` | Starts the app, checks Usage Access, hosts the root composable |
| `AppNavigation.kt` | Root flow (welcome/login/signup/home), 5 tabs, top bar, detail/form/settings routing, back handling |
| `AuthScreens.kt` | Welcome, login, create account |
| `ProfileScreens.kt` | Home tab, profile card, stat tiles, edit profile |
| `ProjectScreens.kt` | Projects list, detail and form, status chips, link opening |
| `JournalScreens.kt` | Journal list, detail and form |
| `UsageScreens.kt` | Usage tab: permission, paused, total card, app rows |
| `CredentialScreens.kt` | More tab: achievements/certificates list, detail and form |
| `SettingsScreens.kt` | Settings: edit profile, tracking, permission, hidden apps, log out |
| `FolioState.kt` | State holder: profile, projects, account/login, photos |
| `JournalState.kt` | `JournalEntry`, moods, date helpers, journal loading/saving |
| `CredentialState.kt` | `Credential`, achievement/certificate kinds, loading/saving |
| `Models.kt` | `Profile`, `Project`, `ProjectLink`, email check, password salt/hash, initials |
| `Data.kt` | `AppUsage`, sample apps for previews, time formatting, `SettingsState` |
| `Storage.kt` | Profile/projects JSON, session, image save/load/delete |
| `UsageRepository.kt` | Reads today's usage from Android |
| `PhotoPicker.kt` | Photo picker helper |
| `Style.kt` | Notebook theme tokens, typography and reusable pieces (`PaperBackground`, `StickerCard`, `FolioButton`, `PaperField`) |
| `Previews.kt` | Compose previews with sample data, Android Studio only |
| `ui/theme/` | Template theme files (`Color.kt`, `Theme.kt`, `Type.kt`) |

Rule: one job per file. Screens read state holders; state holders own loading and saving.

## Screen flow (built)
Welcome, then Login (if an account exists on the phone) or Create account. After login, the app shows 5 tabs: Home, Projects, Journal, Usage, More. Settings opens from the top bar. Detail and form screens open over the tabs and close with back. Usage Access is only needed on the Usage tab; it does not block the rest of the app. Log out returns to Login and keeps the saved data.

## State and storage (built)
- Profile and projects: `profile.json` and `projects.json` in the app's private folder, via `Storage.kt` and Android's built-in `org.json`. No database library.
- Journal: `journal.json`, owned by `JournalState`. Achievements/certificates: `credentials.json`, owned by `CredentialState`.
- Photos (profile, project, credential): picked with Android's photo picker (no permission needed), copied into the app's `images` folder, resized, stored by file name, deleted when replaced or removed.
- Settings: SharedPreferences `app_settings` (`tracking_on`, `hidden_apps`). Session: SharedPreferences `session` (logged-in flag).
- Password: never stored. `profile.json` holds a random salt and a SHA-256 hash of salt + password. See `06-AUTH-SECURITY.md` for the limits of this.
- Each list is loaded when the app starts and saved after every change. Load/save errors are caught so the app keeps working with what is on screen.
- Phone usage is read from Android each time, never stored.

## Why not a database yet
Room needs extra build setup, which adds risk for a beginner. Text lists this small work fine as files. We move to Room or the cloud when sync starts (Version 5).

## Data flow
Screen, then a state holder (`FolioState`, `JournalState`, `CredentialState`, `SettingsState`), then JSON files / SharedPreferences on the phone. Screens only show what the state holder gives them. Previews pass sample data and null storage, so nothing is saved in previews.

## Planned later
| Version | Addition |
|---------|----------|
| Design | Notebook theme tokens and screen redesign, light and dark |
| 3 | Subjects, assignments, timetable, study timer service, reminders (WorkManager or alarms) |
| 4 | Charts, weekly report joining study time with usage, goals and streaks |
| 5 | Google sign-in, backend, sync, portfolio sharing |

## Integration (future)
Folio may later link with Reebi's university attendance system (React and Go) through a shared account and API. Not designed yet. Do not build any integration before Version 5.

## Technical requirements (TRD)
| Area | Requirement |
|------|-------------|
| Platform | Android, minimum SDK 24, target/compile SDK 37 |
| Offline | The whole app works with no internet; no internet permission in the manifest |
| Persistence | All user data survives closing and reopening the app |
| Performance | Home opens in under 2 seconds with up to 200 entries |
| Photos | Resized before saving (downsampled in `Storage.kt`) |
| Validation | Email must look like an email, required fields cannot be empty, password 6+ characters, links must start with http:// or https:// |
| Safety | Reading or saving must never crash the app (catch errors and show a message) |
| Accessibility | Readable contrast in light and dark, tap targets at least 48 dp |
| Privacy | No network calls, no analytics, no notification text |
| Code | No fake data outside previews, one job per file |
| Build | `.\gradlew.bat assembleDebug` must pass before every commit |
| Tests | Automated tests are still template examples; add real tests for validation, storage and date helpers |
