# Testing and QA

## Every slice
1. Save all files.
2. Build: `.\gradlew.bat assembleDebug`, it must say BUILD SUCCESSFUL.
3. Open `Previews.kt`, refresh, and check the screens for red text or blank previews.
4. Compare with the last version: nothing that worked should look broken.
5. Commit and push.

## Phone test checklist (only when Reebi says she is ready)
Install
- [ ] The APK date is today and it installs over the old version
- [ ] The app opens and shows the name Folio

Login
- [ ] Empty name or empty email shows an error and does not continue
- [ ] An email without @ is rejected
- [ ] A valid name and email continue
- [ ] Log out returns to the welcome screen and the data is still there afterwards

Profile
- [ ] Photo picker opens, the chosen photo shows on the card
- [ ] Name, university, course, semester and bio show on the card
- [ ] Email is not shown on the card face
- [ ] Student ID stays hidden unless turned on
- [ ] Everything is still there after closing and reopening the app
- [ ] With no photo, the initials circle shows

Home
- [ ] Tiles show real counts (projects, journal this week) and today's phone time
- [ ] With nothing added, the tiles and card show a friendly empty state

Projects
- [ ] Add, edit and delete work, and the list is still there after reopening
- [ ] A link opens in the browser, a link without http is rejected
- [ ] Empty state shows when there are no projects

Journal
- [ ] Add, edit and delete work, newest first
- [ ] Empty state shows when there are no entries

Usage
- [ ] Without Usage Access, the Usage tab explains and opens settings
- [ ] After allowing it, real apps with icons show, most used first
- [ ] Top app matches what I know I used most, total is close to the phone's own number
- [ ] Revoking access in phone settings does not crash the app
- [ ] Refresh works

Settings (gear icon)
- [ ] Tracking off pauses the Usage tab
- [ ] Hidden apps stay hidden after reopening
- [ ] Phone permission button opens Android's Usage Access page
- [ ] Edit profile and Log out work

Screen
- [ ] Status bar icons are visible
- [ ] Keyboard does not cover the form fields
- [ ] Back button behaves sensibly

## Before friends use it
- [ ] Test on a second phone
- [ ] Privacy explanation is accurate
- [ ] No notification text is stored or uploaded
- [ ] Instructions for installing the APK are written
- [ ] Backup or export exists

## Bug template
What I did, what I expected, what happened, screenshot, build date.
