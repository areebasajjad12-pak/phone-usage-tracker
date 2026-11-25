# Authentication and Security

## Where we are
The login and create account screens let anyone through with empty fields. That is a known bug from the phone test.

## Version 1: simple local login
- Name and a valid email are required, otherwise the button shows an error message.
- They are saved on the phone as the profile. Login does not check a password against a server.
- "Log out" returns to the welcome screen and keeps the saved data.
- Be honest: this is not real security. Anyone holding the unlocked phone can open the app.

## Version 5: real sign-in
Google sign-in on Android:
1. The app asks Google for an ID token (Android Credential Manager).
2. The token goes to the backend, which verifies it and creates a session.
3. The app shows only that user's data.
Setup: a Google Cloud project, an OAuth client for Android with the app's SHA-1 fingerprint, and the Google provider enabled in the backend. While the sign-in app is in testing mode, each friend's Gmail must be added as a test user.

## Privacy rules
- Profile, journal and projects stay on the phone until sync is built.
- The journal is private. Plan an app lock (PIN or fingerprint) as a later feature.
- Student ID is optional and hidden by default.
- Never store or upload notification text.
- Before online sync, add a clear "what is uploaded" explanation and a "delete my data" option.
- Phone usage is only read, never uploaded, until sync exists.
- The permission screen must stay truthful. Update its text when sync arrives.

## Secrets
- Never commit passwords, API keys, keystores or service keys to GitHub.
- Keep `local.properties` out of Git (already ignored).
- Only public client keys may be in the app, never a service or admin key.
- Add keystores and secret files to `.gitignore` before creating them.

## Permissions
| Permission | When | Granted by |
|------------|------|------------|
| Usage Access | Usage tab | Me, in phone settings |
| Photo picker | Profile photo | None needed |
| Internet | Version 5 | Automatic |
| Notification Access | Later | Me, in phone settings |

## Release safety
Friends get a debug APK for now. Before a wider release: signed release build and a review of what is collected.
