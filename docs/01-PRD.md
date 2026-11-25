# PRD: Folio

Status: Version 1 planned | Owner: Reebi | Updated: 24 Nov 2026
A PRD says WHAT we build and WHY.

## 1. Product
Folio is a personal student life app for Android. It holds my student profile card, projects, journal, achievements and certificates, and shows how my time on studies compares with my time on phone apps.

## 2. Problem
My student life is scattered: project links in chats, notes in different places, certificates in the gallery. I also cannot see whether I spend more time on studies or on apps like Instagram.

## 3. Users
- Me (Reebi) first.
- Later a few friends or classmates, each with their own private data.
- Not a public Play Store app for now.

## 4. Goal
One app that feels like my personal student space, where I add my own real information, and where phone usage is one part of the picture, not the whole app.

## 5. What changed
The project began as a phone usage tracker. On the phone test the usage reading worked, but the app felt like a usage app with a student tab bolted on. Decision: Folio is a student app, and usage is a section inside it. Notification tracking and reminders (old Versions 3 and 4) are moved to "later".

## 6. Home screen
- Profile card: photo, full name, university, course, semester or year, short bio.
- Email is stored but not shown on the card face.
- Student ID is optional and hidden by default.
- Three tiles under the card: number of projects, journal entries this week, today's study time against phone time.

## 7. Sections
| Place | What it is |
|-------|------------|
| Home | Profile card and tiles |
| Projects | My projects: title, link, notes |
| Journal | Daily entries: date, title, text |
| Usage | Today's phone usage (already built) |
| More | Achievements and Certificates (Version 2) |
| Gear icon (top corner) | Settings: edit profile, tracking switch, phone permission, hidden apps, log out |

## 8. Versions
| Version | What |
|---------|------|
| 1 | Folio foundation: login rules, profile with photo, Home tiles, Projects, Journal, Usage tab, gear settings |
| 2 | Achievements and Certificates (title, issuer, date, photo or link) |
| 3 | Subjects, assignments and deadlines with reminders, timetable, study timer |
| 4 | Goals and streaks, weekly report (study against phone time), time ranges and charts |
| 5 | Google sign-in, online sync, shareable portfolio, friends and classmates |
| Later | Notification history and unseen-message reminders, app lock for the journal |

## 9. Version 1 requirements
1. Login: name and a valid email are required, saved on the phone, log out available.
2. Profile: add and edit the fields above, pick a photo from the gallery.
3. Home: show the card and the three tiles using real data only.
4. Projects: add, edit, delete, open the link.
5. Journal: add, edit, delete, list by date.
6. Usage: keep the existing real usage screen and permission flow.
7. Settings behind a gear icon.
8. Empty states everywhere, no fake data in the real app.
9. Everything saved on the phone and still there after closing the app.

## 10. Decisions
Decided by Reebi:
- App name: Folio (she will check that it is free)
- The student app comes first, usage is a section
- Version 1 list: profile card, projects, journal, usage; achievements and certificates right after
- Card shows both text and a photo
- Login real but simple, Google sign-in later
- Data online later, for several devices
- Users: me and a few friends or classmates
- Notification text is never stored or uploaded

Recommended by Claude, Reebi can veto:
- Store Version 1 data on the phone as simple files (no database library yet)
- Five tabs: Home, Projects, Journal, Usage, More
- Settings behind a gear icon, not a tab
- Student ID optional and hidden by default
- Keep the internal package name `phoneusagetracker`, change only the display name

Open:
- Backend for Version 5 (recommended: Supabase)
- Whether the journal needs an app lock (recommended later)

## 11. Out of scope for Version 1
Achievements, certificates, subjects, timetable, study timer, goals, reports, notifications, online sync, Google sign-in, sharing, AI features, iPhone.

## 12. Success criteria for Version 1
- I can log in only with a name and a valid email.
- I can fill my profile with a photo and see it on the Home card after closing and reopening the app.
- I can add a project with a link and open the link.
- I can write a journal entry and find it again.
- No fake projects, subjects or activity appear anywhere.
- Usage still works on the Vivo.

## 13. Risks
| Risk | Plan |
|------|------|
| The project is large | Build in slices, one at a time, commit after each |
| Photo handling | Use Android's photo picker (no permission), copy the image into the app |
| Local data could be lost if the app is uninstalled | Plan export or online sync later, warn clearly |
| Journal is private but anyone holding the phone can open the app | App lock later |
| Local login is not real security | Be honest in the app, real sign-in in Version 5 |
| Name Folio may be taken | Check before any public release |
