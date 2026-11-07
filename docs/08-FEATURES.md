# Feature Development

How features get built, one at a time. Each feature: goal, how, depends on, status.
Order matters. Do not start a feature before the ones it depends on.

## How we build a feature
1. Add it to the PRD if it is new.
2. Write the small tasks in TASKS.md.
3. Build the screen with sample data and check the preview.
4. Add the real logic.
5. Build, fix, commit, push.
6. Test on the phone only when Reebi says she is ready.

## Done
| Feature | Notes |
|---------|-------|
| Usage Access check and permission screen | Works on the Vivo |
| Welcome, login, create account screens | Design only |
| Dashboard with sample data | Total card, ranked app rows |
| Student tab mock | Placeholder name, university, course |
| Settings tab | Master switch, phone permission button, per-app switches (saved on the phone) |
| Code split into six files | See 03-ARCHITECTURE.md |

## Version 1: real usage (next)
| Feature | How | Depends on |
|---------|-----|------------|
| Read today's usage | `UsageRepository.kt` with UsageStatsManager, midnight to now | Usage Access |
| Real names and icons | PackageManager, plus `<queries>` in the manifest | Read usage |
| Sorting and totals | Sort descending, sum minutes | Read usage |
| Connect to UI and Settings | Dashboard and switches use the real list | All above |
| Refresh, loading, empty states | Pull to refresh | Connect to UI |

## Version 2: insights
Today / 7 days / 30 days selector, most and least used cards, top 5 chart, "what am I using now" (the app in the foreground).

## Version 3: notifications
Notification Access permission screen, `NotificationListenerService`, Room database, history grouped by app, unseen counts. No message text. Needs Vivo battery settings.

## Version 4: reminders
Reminder when an app has unseen notifications, frequency and per-app settings, battery fixes.

## Version 5: student life and accounts
Choose a backend, Google sign-in, online sync, student card with real fields, daily activity log (study, project, extra), reports. Optional link to the university attendance system.

## Ideas not scheduled
- Daily goals and streaks
- Weekly report summary
- Share a report with a friend (needs a privacy design first)

## Definition of done (every feature)
- Builds with no errors
- Looks right in the preview
- Works on the phone (when testing round happens)
- Committed with a clear message
- TASKS.md and these docs updated
