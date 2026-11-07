# PRD: Phone Usage Tracker (working name)

Status: Version 1 in progress | Owner: Reebi | Updated: 7 Nov 2026
A PRD says WHAT we build and WHY.

## 1. Problem
I use many apps every day and I do not know which ones take most of my time, which ones I barely use, or which ones have notifications I never saw. I also want one place for my student life (card, study time, projects).

## 2. Users
- Me (Reebi) first.
- Later, a few friends or classmates. Each person sees only their own data.
- Not a public Play Store app for now.

## 3. Goal
One app that shows my app usage and notifications clearly, and later my student card and daily activity, with Google sign-in and online sync so I can use several devices.

## 4. Platform
Native Android app (Kotlin, Jetpack Compose). Tested on a Vivo phone. No iPhone (Apple does not let apps read other apps' usage).

## 5. Versions
| Version | What | Status |
|---------|------|--------|
| Design round 1 | Welcome, login, create account, dashboard (sample data), student tab (mock), settings tab | Done |
| 1 | Real usage: today's apps ranked, icons, total screen time | Next |
| 2 | Today / 7 days / 30 days, most and least used, charts, "what am I using now" | Planned |
| 3 | Notification access, history per app, unseen counts | Planned |
| 4 | Reminders for unseen messages, reminder settings, Vivo battery fixes | Planned |
| 5 | Google sign-in, online sync, student card, daily activity log | Planned |

## 6. What is in Settings (built)
- Master switch: track my app usage on or off (pauses the dashboard)
- Button to open Android's Usage Access page (the only place the real permission can be turned off)
- One show or hide switch per app

## 7. Out of scope for now
- iPhone, public Play Store release
- Reading or storing the text of notifications
- Blocking or limiting apps
- AI features
- Public sharing between users

## 8. Decisions
Decided:
- Native Android with Kotlin and Compose
- Dark blue glass design (see 02-DESIGN.md)
- Users: me and a few friends or classmates
- Data online later, so it works on several devices
- Google sign-in in the real version
- Notification text is never stored or uploaded

Open:
- App name
- Backend (recommended: Supabase, see 05-API.md)
- When to add real login (recommended after Version 2, because it needs a backend)
- How friends install the app (for now: send the APK file)

## 9. Version 1 requirements
1. Detect whether Usage Access is on, and show the permission screen if not.
2. Read today's usage with UsageStatsManager.
3. Show real app names and icons, hide apps with 0 minutes.
4. Sort from most used to least used and show total screen time.
5. Respect the Settings switches (tracking on/off, hidden apps).
6. Pull to refresh, loading and empty states.
7. Never crash when permission is missing or revoked.

## 10. Success criteria for Version 1
- Installs and opens on my Vivo.
- The top app on the list matches what I know I used most.
- Totals are close to the phone's own screen time numbers.
- Revoking Usage Access in phone settings sends me back to the permission screen without a crash.

## 11. Risks
| Risk | Plan |
|------|------|
| Vivo battery manager kills background work | Unrestricted battery use and autostart (Version 3 and 4) |
| Android 11+ hides other apps' names and icons | Add `<queries>` to the manifest |
| Online sync of personal usage is sensitive | See 06-AUTH-SECURITY.md |
| Google sign-in needs setup | Do it after Version 2, step by step |
| Too many features at once | One version at a time |
| The permission screen says "Your data stays on your phone" | Must be updated when online sync arrives |
