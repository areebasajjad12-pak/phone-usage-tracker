# Tasks

One slice at a time. Tick a slice only when it builds, looks right in the preview, and is committed.
Rule: no phone test until Reebi says she is ready.

## Done (as "Phone Usage Tracker")
- [x] Setup: Android Studio, Git and GitHub, project, running on the Vivo (via APK)
- [x] Usage Access check and permission screen (tested on the phone)
- [x] Design: welcome, login, create account, glass dark blue style
- [x] Settings: tracking switch, phone permission button, per-app switches
- [x] Code split into MainActivity, Style, Data, AuthScreens, HomeScreens, Previews
- [x] Docs package (old version)
- [x] Real usage reading: UsageRepository, real names and icons, Refresh button (built, to be rechecked on the phone with more app use)

## Known problems from the phone test
- Login lets me in with nothing typed
- The subjects, projects and activity under the student card are fake sample data
- Settings is a bottom tab, but I want a gear icon in the top corner

## Now: documentation
- [ ] Put the new README, RULES, TASKS and docs folder into the project (replace old ones)
- [ ] Delete the old PDF copies if they are still there
- [ ] Commit and push

## Slice 1: Folio foundation
- [ ] Rename the app display name to Folio (strings.xml and the logo text). Keep the internal package name.
- [ ] Login rules: name and valid email are required, saved on the phone, log out button
- [ ] Profile data saved on the phone (name, email, university, course, semester, bio, optional student ID)
- [ ] Profile photo picked from the gallery, saved in the app
- [ ] Edit profile screen
- [ ] Home tab: profile card and three tiles (projects, journal this week, study against phone time)
- [ ] New navigation: 5 tabs (Home, Projects, Journal, Usage, More) and a gear icon for Settings
- [ ] Remove the old fake student and activity data from the real app
- [ ] Commit and push

## Slice 2: Projects
- [ ] Projects list with empty state
- [ ] Add, edit, delete a project (title, link, notes)
- [ ] Tap a link to open it
- [ ] Commit and push

## Slice 3: Journal
- [ ] Journal list by date with empty state
- [ ] Add, edit, delete an entry (date, title, text)
- [ ] Commit and push

## Slice 4: Usage inside Folio
- [ ] Move the usage screen to the Usage tab
- [ ] Home tile shows today's phone time
- [ ] Commit and push

## Then
- [ ] Phone test round (only when Reebi says she is ready)
- [ ] Version 2: Achievements and Certificates
- [ ] Version 3: Subjects, assignments, timetable, study timer
- [ ] Version 4: Goals, streaks, weekly report, usage charts
- [ ] Version 5: Google sign-in, online sync, shareable portfolio

## Decisions waiting (see PRD section 10)
- [ ] Confirm or change the recommended choices (storage, tabs, gear icon, student ID)
- [ ] Check that the name Folio is free to use
