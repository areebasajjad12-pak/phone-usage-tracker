# Authentication and Security

## Where we are
The login and create account screens are design only. They do not check anything. Anyone can tap through.

## Target (Version 5)
Google sign-in on Android:
1. The app asks Google for an ID token (Android Credential Manager).
2. The token goes to the backend, which verifies it and creates a session.
3. The app keeps the session and shows the user's own data.

Setup needed: a Google Cloud project, an OAuth client for Android registered with the app's SHA-1 fingerprint, and the Google provider enabled in the backend.
While the Google sign-in app is in testing mode, each friend's Gmail address must be added as a test user.

## Privacy rules
- The app reads app usage (Usage Access) and later notifications (Notification Access). Both are sensitive.
- Never store or upload notification text. Only app name, time and counts.
- Each person sees only their own data (row-level security online).
- The user can pause tracking (master switch) and revoke permission in phone settings.
- Before online sync, add a clear "what is uploaded" explanation.
- Plan a "delete my data" option before friends use it.
- The permission screen currently says "Your data stays on your phone". Change it when sync arrives so it stays truthful.

## Secrets
- Never commit passwords, API keys, keystores or service keys to GitHub.
- Keep `local.properties` out of Git (already ignored).
- Only the public client keys of a backend may be inside the app. Never a service or admin key.
- Add `.env`-style files and keystores to `.gitignore` before creating them.

## Permissions list
| Permission | When | Granted by |
|------------|------|------------|
| Usage Access | Version 1 | Me, in phone settings |
| Notification Access | Version 3 | Me, in phone settings |
| Post Notifications | Version 4 | Me, on Android 13+ |
| Internet | Version 5 | Automatic |

## Release safety
- Friends get a debug APK for now. This is fine for a small group.
- Before a wider release: signed release build, review of what is collected.
