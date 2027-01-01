# Authentication and Security

Updated: 1 Jan 2027, to match the code.

## Where we are (built)
- Create account requires a name, a valid email and a password of at least 6 characters. Only one local account can exist on the phone; creating a second one shows an error.
- Login checks the email and password against the saved account. Empty or wrong fields show an error and do not continue. (The old "login lets me in with nothing typed" bug is fixed in code; retest on the phone.)
- The password itself is never saved. `profile.json` holds a random salt and a SHA-256 hash of salt + password (`Models.kt`).
- The session is remembered (SharedPreferences `session`), so reopening the app goes straight to Home. Log out returns to Login and keeps the saved data.

## Honest limits
- This is a local lock, not real account security. There is no server checking anything.
- SHA-256 is fast, so it is weaker against guessing than a proper password hashing function. It is acceptable for a personal, on-phone lock; do not reuse this pattern for online accounts.
- Anyone holding the unlocked phone, or with access to the app's private files, can get at the data. The journal has no app lock yet.
- There is no password reset. Forgetting the password means the local account cannot be opened; plan a reset or export path before friends rely on it.

## Version 5: real sign-in
Google sign-in on Android:
1. The app asks Google for an ID token (Android Credential Manager).
2. The token goes to the backend, which verifies it and creates a session.
3. The app shows only that user's data.
Setup: a Google Cloud project, an OAuth client for Android with the app's SHA-1 fingerprint, and the Google provider enabled in the backend. While the sign-in app is in testing mode, each friend's Gmail must be added as a test user. The local password hash never leaves the phone.

## Privacy rules
- Profile, journal, projects and credentials stay on the phone until sync is built.
- The journal is private. Plan an app lock (PIN or fingerprint) as a later feature.
- Student ID is optional and hidden by default.
- Never store or upload notification text.
- Before online sync, add a clear "what is uploaded" explanation and a "delete my data" option.
- Phone usage is only read, never uploaded, until sync exists.
- The permission screen must stay truthful. Update its text when sync arrives.
- Repo visibility: GitHub currently shows `phone-usage-tracker` as public. Confirm that is intended; code is public even though app data is not in the repo.

## Secrets
- Never commit passwords, API keys, keystores or service keys to GitHub.
- Keep `local.properties` out of Git (already ignored).
- Only public client keys may be in the app, never a service or admin key.
- Add keystores and secret files to `.gitignore` before creating them.

## Permissions
| Permission | When | Granted by |
|------------|------|------------|
| Usage Access (`PACKAGE_USAGE_STATS`) | Usage tab | Me, in phone settings |
| Photo picker | Profile, project and credential photos | None needed |
| Internet | Version 5 (not in the manifest today) | Automatic |
| Notification Access | Later | Me, in phone settings |

## Release safety
Friends get a debug APK for now. Before a wider release: signed release build, a review of what is collected, and a check that the name Folio is free to use.
