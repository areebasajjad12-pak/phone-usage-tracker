# Setup

Updated: 1 Jan 2027.

## My machines
- Windows laptop, Android Studio on D: (under `D:\Program Files\Android`)
- Android SDK folder: `D:\Documents` (`sdk.dir` in `local.properties`)
- adb tool: `D:\Documents\platform-tools\adb.exe`
- Project on D:, folder `AndroidStudioProjects\PhoneusageTracker`
- Phone: Vivo, Android 11 or newer (wireless debugging needs it)
- Git installed, GitHub repo `areebasajjad12-pak/phone-usage-tracker`
  - Note: GitHub currently shows the repo as public. Older docs said private — confirm which is intended in the repo settings.

## Before editing: sync first
The laptop copy can be ahead of GitHub. Before starting a slice, and before letting an AI assistant edit the repo:
```
git status
git add .
git commit -m "message"
git push
```
Unpushed local work (for example theme changes) plus repo edits can clash. Agent changes should go on a branch and come back as a pull request for review.

## Open the project
Android Studio, open the `PhoneusageTracker` folder. The first sync can take 20 minutes. Do not update Gradle when it suggests it.

## Build the app
In the Terminal inside Android Studio:
```
.\gradlew.bat assembleDebug
```
The file is at `app\build\outputs\apk\debug\app-debug.apk`. Check its date is today.

## Preview without a phone
Open `Previews.kt`, click the split-view icon at the top right of the editor, and refresh the Preview panel.

## Install on the phone (current method)
1. Build the APK.
2. Send `app-debug.apk` to the phone (WhatsApp "message yourself", Google Drive or email).
3. On the phone, open it, allow "install unknown apps" for that app, tap Install, then Open.
4. If it says "App not installed", uninstall the old version first. Warning: uninstalling deletes the app's saved data (profile, projects, journal, credentials, photos) until export/backup exists.

## Developer options on the Vivo
Settings, About phone, Software version, tap "Software version number" seven times. Then System management, Developer options, turn on USB debugging.

## USB cable (not working yet)
The laptop shows "USB device not recognized". Try the original cable, another port, then restart both. Until it works, use the APK method.

## Wireless debugging (works, but fragile)
1. Phone and laptop on the same Wi-Fi, screen on.
2. Developer options, Wireless debugging on, "Pair device with pairing code". In Android Studio use "Pair Devices Using Wi-Fi".
3. The pairing port and the connect port are different. The connect address is on the main Wireless debugging page.
4. The port changes whenever Wireless debugging is switched off and on.
5. Connect by hand in the Terminal:
```
& "D:\Documents\platform-tools\adb.exe" connect 192.168.1.87:PORT
```
6. Check with:
```
& "D:\Documents\platform-tools\adb.exe" devices
```
Known problem: `installDebug` fails over Wi-Fi on this phone, so install the APK file instead.

## AI assistants
- Read `RULES.md`, `TASKS.md` and `docs/01-PRD.md` before editing.
- Commit and push local work first. Agent changes go on a branch, then a pull request.
- Android Studio's Agent panel can connect agents such as Google Antigravity. It earlier showed "Failed to establish ACP connection, handshake timed out after 1m" even after signing in to Google. If tried again, commit first and tell the agent to read `RULES.md`.
- Muse is connected through GitHub (repo access), not directly to Android Studio. It can read and edit repo files; changes reach the laptop with `git pull`.

## Vivo battery settings (needed for notification features later)
Settings, Battery, background power use, set the app to unrestricted. Also allow autostart.

## Git routine
```
git status
git add .
git commit -m "message"
git push
```
Note the space in `git add .`.
