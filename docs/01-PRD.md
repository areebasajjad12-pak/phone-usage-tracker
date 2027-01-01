# PRD: Folio

Status: Version 1 built; achievements/certificates built; notebook redesign is the current slice | Owner: Reebi | Updated: 1 Jan 2027
A PRD says WHAT we build and WHY.

## 1. Product
Folio is a personal student life app for Android. It holds my student profile card, projects, journal, achievements and certificates, and shows how much time I spend on phone apps. Later it will compare study time with phone time.

## 2. Problem
My student life is scattered: project links in chats, notes in different places, certificates in the gallery. I also cannot see whether I spend more time on studies or on apps like Instagram.

## 3. Users
- Me (Reebi) first.
- Later a few friends or classmates, each with their own private data.
- Not a public Play Store app for now.

## 4. Goal
One app that feels like my personal student space, where I add my own real information, and where phone usage is one part of the picture, not the whole app. It should feel like my notebook, not a corporate dashboard.

## 5. What changed
The project began as a phone usage tracker. On the phone test the usage reading worked, but the app felt like a usage app with a student tab bolted on. Decision: Folio is a student app, and usage is a section inside it. Notification tracking and reminders (old Versions 3 and 4) are moved to "later".

On 1 Jan 2027 the design direction changed too: a cleaner, plainer version of the Usage screen felt too corporate. The agreed direction is notebook-inspired — warm paper, ink outlines, sticker-like pastel cards, playful copy (see `02-DESIGN.md`).

## 6. Home screen (built)
- Greeting, then profile card: photo or initials, full name, university, course, semester chip, short bio.
- Email is stored but not shown on the card face.
- Student ID is optional and hidden unless turned on.
- "Complete your card" prompt when university or course is missing.
- Three equal tiles under the card: number of projects, journal streak days, phone time today. (Study time joins later, with the study timer.)
- Continue/recent projects, recent journal entries, a 7-day week strip and a usage glance.

## 7. Sections (built)
| Place | What it is |
|-------|------------|
| Home | Dashboard: profile card, stat tiles, recent projects/journal, week strip, usage glance |
| Projects | List, detail and form: title, status, description, photo, tags, start date, notes, labelled links |
| Journal | Entries by date: title, text, mood; detail and form screens |
| Usage | Today's real phone usage, most used first, Refresh, permission and paused states |
| More | Achievements and Certificates: list, detail and form |
| Settings (top bar) | Edit profile, light/dark appearance, tracking switch, phone permission, apps to show, JSON backup/export, log out |
| Shell | Floating pill bottom bar, top bar with quick-create menu, custom line icons (`FolioIcons.kt`) |

## 8. Versions
| Version | What | Status |
|---------|------|--------|
| 1 | Folio foundation: local account, profile with photo, Home tiles, Projects, Journal, Usage tab, Settings | Built |
| 2 | Achievements and Certificates (title, issuer, date, description, link, photo) | Built |
| Design | Notebook-inspired redesign, light and dark | Current slice |
| 3 | Subjects, assignments and deadlines with reminders, timetable, study timer | Planned |
| 4 | Goals and streaks, weekly report (study against phone time), time ranges and charts | Planned |
| 5 | Google sign-in, online sync, shareable portfolio, friends and classmates | Planned |
| Later | Notification history and unseen-message reminders, app lock for the journal | Later |

## 9. Version 1 requirements (met in code; phone retest pending)
1. Account: name, valid email and a password of 6+ characters are required to create the local account; login checks email and password; log out available; session remembered.
2. Profile: add and edit the fields above, pick a photo from the gallery, remove the photo.
3. Home: card and three tiles using real data only.
4. Projects: add, edit, delete, open links; links must start with http:// or https://.
5. Journal: add, edit, delete, list newest first, mood per entry.
6. Usage: real usage screen and permission flow, hidden apps, tracking switch.
7. Settings from the top bar, not a bottom tab.
8. Empty states everywhere, no fake data in the real app (sample data only in previews).
9. Everything saved on the phone and still there after closing the app.

## 10. Decisions
Decided by Reebi:
- App name: Folio (still to check that it is free to use)
- The student app comes first, usage is a section
- Version 1 list: profile card, projects, journal, usage; achievements and certificates right after — all built
- Card shows both text and a photo
- Local account with password now, Google sign-in later
- Data online later, for several devices
- Users: me and a few friends or classmates
- Notification text is never stored or uploaded
- Design: notebook-inspired, with personality; not plain or corporate
- Store data on the phone as simple JSON files (no database library yet)
- Five tabs: Home, Projects, Journal, Usage, More
- Settings from the top bar, not a tab
- Student ID optional and hidden by default
- Keep the internal package name `phoneusagetracker`, change only the display name

Open:
- Repo public or private? (GitHub currently shows public; older docs said private)
- Backend for Version 5 (recommended: Supabase)
- Whether the journal needs an app lock (recommended later)
- Export/backup format, before sync exists

## 11. Out of scope for now
Subjects, timetable, study timer, goals, reports, notifications, online sync, Google sign-in, sharing, AI features, iPhone.

## 12. Success criteria
- I can create an account and log in only with the right email and password; empty or wrong fields show an error.
- I can fill my profile with a photo and see it on the Home card after closing and reopening the app.
- I can add a project with a link and open the link.
- I can write a journal entry and find it again.
- I can add an achievement or certificate and find it under More.
- No fake projects, subjects or activity appear anywhere in the real app.
- Usage still works on the Vivo.
- The app looks and sounds like Folio: a student notebook, not a corporate dashboard.

## 13. Risks
| Risk | Plan |
|------|------|
| The project is large | Build in slices, one at a time, commit after each |
| Laptop copy ahead of GitHub | Push local work before starting a new slice; agent changes on a branch |
| Photo handling | Use Android's photo picker (no permission), copy the image into the app |
| Local data could be lost if the app is uninstalled | Add export/backup before relying on it; sync later |
| Journal is private but anyone holding the phone can open the app | App lock later |
| Local login is not real security | Be honest in the app, real sign-in in Version 5 |
| Repo visibility may not match intent | Confirm public vs private in GitHub settings |
| Name Folio may be taken | Check before any public release |
