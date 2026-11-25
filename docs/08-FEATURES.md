# Feature Development

How features get built, one at a time. Each feature has a goal, a way to build it, what it depends on, and a status.

## How we build a feature
1. Add it to the PRD if it is new.
2. Write the small tasks in TASKS.md.
3. Build the screen with sample data and check the preview.
4. Add the real logic and the saving.
5. Build, fix, commit, push.
6. Test on the phone only when Reebi says she is ready.

## Done
| Feature | Notes |
|---------|-------|
| Usage Access check and permission screen | Works on the Vivo |
| Welcome, login, create account design | Login accepts empty fields (to fix) |
| Settings: tracking switch, phone permission button, per-app switches | Becomes the gear icon screen |
| Real usage reading with names, icons, Refresh | Needs a recheck with more app use |
| Code split into separate files | See ARCHITECTURE |

## Version 1: Folio foundation (next)
| Feature | How | Depends on |
|---------|-----|------------|
| Rename to Folio | Display name and logo text only | None |
| Login rules | Required name and valid email, saved as profile, log out | Storage |
| Profile and photo | Edit form, photo picker, saved files | Storage |
| Home card and tiles | `ProfileCard`, `StatTile`, real counts | Profile, Projects, Journal |
| New navigation | 5 tabs and a gear icon | None |
| Projects | List, add, edit, delete, open link | Storage |
| Journal | List, add, edit, delete | Storage |
| Usage tab | Move existing usage screen, show phone time on Home | Existing usage code |
| Remove fake data | Sample data only in previews | All above |

## Version 2: Achievements and Certificates
Same pattern as Projects. Fields: title, issuer, date, link, photo. Shown under the More tab.

## Version 3: Study life
Subjects, assignments and deadlines with reminders, timetable, study timer (start and stop, minutes logged per subject).

## Version 4: Insight
Goals and streaks, weekly report comparing study minutes with phone minutes, usage time ranges and charts.

## Version 5: Accounts and sharing
Google sign-in, backend, online sync, shareable portfolio page, friends and classmates.

## Later ideas
- Notification history and unseen-message reminders (old plan)
- App lock for the journal
- Export and backup file
- Link with the university attendance system

## Definition of done (every slice)
- Builds with no errors
- Looks right in the preview, with empty states
- No fake data in the real app
- Works on the phone (at the testing round)
- Committed with a clear message
- TASKS and docs updated
