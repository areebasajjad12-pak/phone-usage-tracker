# Testing and QA

## Every batch of changes
1. Save all files.
2. Build: `.\gradlew.bat assembleDebug`, it must say BUILD SUCCESSFUL.
3. Open `Previews.kt` and refresh. All 7 previews must show, with no red text.
4. Compare with the last version: nothing should look broken.
5. Commit and push.

## Preview checklist
- [ ] Welcome, Login, Create account look right
- [ ] Dashboard shows total card and app rows
- [ ] Student and Settings tabs show
- [ ] Permission screen shows

## Phone test checklist (only when Reebi says she is ready)
Install
- [ ] The APK date is today and it installs over the old version
- [ ] App opens without crashing

Permission flow
- [ ] Without access: the permission screen shows
- [ ] Open Settings leads to the Usage Access list
- [ ] After turning it on and pressing Back, the dashboard shows
- [ ] Turning it off in phone settings and reopening the app returns to the permission screen

Settings
- [ ] Master switch off shows "Tracking is paused"
- [ ] Per-app switches hide and show apps
- [ ] Switch positions are still the same after closing and reopening the app
- [ ] Hiding every app shows "Nothing to show"

Real data (Version 1)
- [ ] Top app matches what I know I used most
- [ ] Total is close to the phone's own screen time
- [ ] Apps with 0 minutes are hidden
- [ ] Names and icons are real
- [ ] Pull to refresh works

Screen
- [ ] Status bar and navigation bar icons are visible
- [ ] Keyboard does not hide the login fields
- [ ] Text is readable on the Vivo
- [ ] Back button does not close the app by mistake

## Before friends use it
- [ ] Test on a second phone
- [ ] Privacy explanation is accurate
- [ ] No notification text is stored or uploaded
- [ ] Google sign-in works for a test user (Version 5)
- [ ] Instructions for installing the APK are written

## Bug template
What I did, what I expected, what happened, screenshot, build date.
