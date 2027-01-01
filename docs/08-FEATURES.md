# Feature Development

How features get built, one at a time. Each feature has a goal, a way to build it, what it depends on, and a status.
Updated: 1 Jan 2027, to match the code.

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
| Local account | Create account (name, valid email, password 6+), login checks email + password, salted SHA-256 hash, session remembered, log out |
| Profile and photo | Edit form, photo picker, photo saved in app, initials fallback, optional student ID hidden by default |
| Home | Profile card, complete-your-card prompt, tiles: projects, journal this week, phone time today |
| Navigation | 5 tabs (Home, Projects, Journal, Usage, More), Settings from top bar, back handling |
| Projects | List/empty state, detail, add/edit/delete, status, description, photo, tags, start date, notes, labelled links |
| Journal | List newest first/empty state, detail, add/edit/delete, date, title, text, mood |
| Usage | Usage Access permission screen, real usage with names and icons, most used first, Refresh, paused state, hidden apps |
| Achievements and Certificates | More tab, list/empty state, detail, add/edit/delete, issuer, date, description, link, photo |
| Settings | Edit profile, tracking switch, phone permission button, per-app show/hide, log out |
| Previews | Around 20 previews in `Previews.kt`; sample data only in previews |

## Current slice: notebook redesign
| Step | How | Depends on |
|---------|-----|------------|
| Sync local theme work | Commit and push Android Studio changes | Reebi |
| Theme tokens | Paper, ink, pastel card colours, hard shadows in one place | Synced code |
| Usage screen | Notebook style, light first, then check preview/phone | Theme tokens |
| Home, Projects, Journal, More, Settings | Same style, one screen at a time | Usage approved |
| Dark version | Notebook style after dark | Light version approved |

Design rule: Folio must not feel plain or corporate. See `02-DESIGN.md`.

## Version 3: Study life
Subjects, assignments and deadlines with reminders, timetable, study timer (start and stop, minutes logged per subject).

## Version 4: Insight
Goals and streaks, weekly report comparing study minutes with phone minutes, usage time ranges and charts.

## Version 5: Accounts and sharing
Google sign-in, backend, online sync, shareable portfolio page, friends and classmates.

## Later ideas
- Export and backup file (do before friends rely on the app)
- Password reset for the local account
- App lock for the journal
- Notification history and unseen-message reminders (old plan)
- Link with the university attendance system
- Real automated tests (today only template examples exist)

## Definition of done (every slice)
- Builds with no errors
- Looks right in the preview, with empty states
- No fake data in the real app
- Works on the phone (at the testing round)
- Committed with a clear message and pushed
- TASKS and docs updated in the same slice
