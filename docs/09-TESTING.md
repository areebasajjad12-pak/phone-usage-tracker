# Testing and QA

Updated: 1 Jan 2027.

## Every slice
1. Save all files.
2. Build: `.\gradlew.bat assembleDebug`, it must say BUILD SUCCESSFUL.
3. Open `Previews.kt`, refresh, and check the screens for red text or blank previews.
4. Compare with the last version: nothing that worked should look broken.
5. Commit and push.

## Automated tests
Only the Android Studio template examples exist today (`ExampleUnitTest`, `ExampleInstrumentedTest`). Add real tests for email validation, password hashing, JSON save/load and journal date helpers when those areas change.

## Phone test checklist (only when Reebi says she is ready)
Install
- [ ] The APK date is today and it installs over the old version
- [ ] The app opens and shows the name Folio
- [ ] Existing data is still there after updating (do not uninstall to update, or data is lost)

Account
- [ ] Create account rejects empty name, invalid email and a password under 6 characters
- [ ] Creating a second account on the same phone shows an error
- [ ] Login with the wrong password or wrong email shows an error and does not continue
- [ ] Login with the right email and password continues
- [ ] Closing and reopening the app stays logged in
- [ ] Log out returns to Login, and the data is still there after logging back in

Profile
- [ ] Photo picker opens, the chosen photo shows on the card, removing it shows initials
- [ ] Name, university, course, semester and bio show on the card
- [ ] Email is not shown on the card face
- [ ] Student ID stays hidden unless turned on
- [ ] Everything is still there after closing and reopening the app
- [ ] "Complete your card" prompt shows when university or course is missing, and goes away when filled

Home
- [ ] Tiles show real counts (projects, journal this week) and today's phone time
- [ ] With nothing added, the card and tiles still look friendly

Projects
- [ ] Add, edit and delete work, and the list is still there after reopening
- [ ] Status, tags, start date, notes and photo save and show on the detail screen
- [ ] A labelled link opens in the browser; a link without http:// or https:// is rejected
- [ ] Empty state shows when there are no projects

Journal
- [ ] Add, edit and delete work, newest first, mood saves
- [ ] Empty state shows when there are no entries

Achievements and Certificates (More)
- [ ] Add, edit and delete work for both kinds, and the list survives reopening
- [ ] Issuer, date, description, link and photo show on the detail screen
- [ ] Empty state shows when there is nothing added

Usage
- [ ] Without Usage Access, the Usage tab explains and opens settings; other tabs still work
- [ ] After allowing it, real apps with icons show, most used first
- [ ] Top app matches what I know I used most, total is close to the phone's own number
- [ ] Revoking access in phone settings does not crash the app
- [ ] Refresh works, and the bottom bar does not cover the last app row

Settings
- [ ] Tracking off pauses the Usage tab
- [ ] Hidden apps stay hidden after reopening
- [ ] Phone permission button opens Android's Usage Access page
- [ ] Edit profile and Log out work

Screen and design
- [ ] Status bar icons are visible in light and dark
- [ ] Keyboard does not cover the form fields
- [ ] Back button behaves sensibly on detail, form and settings screens
- [ ] Notebook style: paper background, ink outlines, sticker cards, playful copy — and text is still easy to read

## Before friends use it
- [ ] Test on a second phone
- [ ] Privacy explanation is accurate, including repo visibility and local-only data
- [ ] No notification text is stored or uploaded
- [ ] Instructions for installing the APK are written
- [ ] Backup or export exists
- [ ] Password reset story is decided

## Bug template
What I did, what I expected, what happened, screenshot, build date.
