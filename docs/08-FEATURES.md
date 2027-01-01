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
| Home dashboard | Greeting, profile card, equal stat tiles, continue/recent projects, recent journal, week strip, usage glance (`Hometab.kt`) |
| Navigation | 5 tabs, floating pill bottom bar, top bar with quick-create menu and Settings gear, back handling |
| Icons | Custom line icons (`FolioIcons.kt`); emojis only in the journal mood picker |
| Projects | List/empty state, detail, add/edit/delete, status, description, photo, tags, start date, notes, labelled links |
| Journal | List newest first/empty state, detail, add/edit/delete, date, title, text, mood |
| Usage | Usage Access permission screen, real usage with names and icons, most used first, Refresh, paused state, hidden apps |
| Achievements and Certificates | More tab, list/empty state, detail, add/edit/delete, issuer, date, description, link, photo |
| Settings | Edit profile, light/dark appearance saved on phone, tracking switch, phone permission, per-app show/hide, JSON backup/export, log out |
| Previews | Around 20 previews in `Previews.kt`; sample data only in previews |

## Current slice: notebook redesign
| Step | How | Depends on |
|---------|-----|------------|
| Newest version into main | Merge `local-theme-backup` with updated docs | Done |
| Notebook tokens | Paper, ink, sticker colours, hard shadows, dot grid in the light/dark theme engine | Done on `design/notebook-theme-v2` |
| Every screen | Notebook style, aligned equal blocks, no emoji icons | Done on branch; check pending |
| Check | Preview, then phone when Reebi is ready | Theme PR |

Design rule: Folio must not feel plain or corporate. See `02-DESIGN.md`.

## Version 3: Study life
Subjects, assignments and deadlines with reminders, timetable, study timer (start and stop, minutes logged per subject).

## Version 4: Insight
Goals and streaks, weekly report comparing study minutes with phone minutes, usage time ranges and charts.

## Version 5: Accounts and sharing
Google sign-in, backend, online sync, shareable portfolio page, friends and classmates.

## Later ideas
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
