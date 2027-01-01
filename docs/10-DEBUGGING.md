# Debugging

Updated: 1 Jan 2027.

## The routine
1. Read the first red line, not the last.
2. In the build output look for lines starting with `e:` or the text under "What went wrong".
3. Send the assistant the error text or screenshot, what you expected, and what happened.
4. Ask for the root cause before any fix. Make the smallest fix.
5. Never rewrite working code.

## Problems we hit and fixes
| Problem | Cause | Fix |
|---------|-------|-----|
| Line 1 said `Dpackage ...` | A stray letter typed into the editor | Press Backspace. Do not type in code files unless told. |
| Documents named `.md` opened as unreadable text | They were saved as PDFs (Chrome print) | Rename to `.pdf`, and create real `.md` text files |
| `git add.` did nothing | Missing space | Type `git add .` |
| `git push` said remote rejected | One-time problem on GitHub's side | Run `git status`, then `git push` again |
| Docs said a feature was "next" but the code already had it | Docs were not updated in the same slice | Update TASKS and docs with the code; check dates before trusting a doc |
| GitHub code looks older than Android Studio | Local work was not committed and pushed | `git status`, commit, push; then `git pull` before repo edits |
| Repo was called private in docs but GitHub showed public | Visibility was never checked after setup | Check repo Settings on GitHub and set it to what Reebi intends |
| Laptop did not see the phone over USB | Cable or port: "USB device not recognized" | Original cable and another port, restart both, or use wireless |
| "No target device found" | The wireless debugging port changed | Reconnect with the current port |
| Pairing worked but Android Studio could not connect | Pairing port differs from connect port | Use `adb connect` with the port from the main Wireless debugging page |
| `adb` is not recognized in the terminal | adb is not on the path | Use the full path `D:\Documents\platform-tools\adb.exe` |
| `installDebug` failed: could not find build of variant that supports density -1 | Phone info not read over Wi-Fi | Install the APK file by sending it to the phone |
| New Kotlin files showed red errors and the build failed | Files were created outside the source folder | Move them into `app/src/main/java/com/example/phoneusagetracker` (select, press F6) |
| `Unresolved reference PullToRefreshBox` | Our Compose version does not have it | Use a Refresh button instead |
| Preview says "No preview found" in MainActivity.kt | Previews live in `Previews.kt` | Open `Previews.kt` and refresh |
| Preview blank after pasting code | Build not finished or an error | Build, read the `e:` lines, then refresh |
| Yellow "deprecated" warning on `unsafeCheckOpNoThrow` | Old Android function | Harmless, ignore |
| Agent panel: "Failed to establish ACP connection, handshake timed out" | Antigravity agent preview feature did not start | Skip it, or commit first and retry with `RULES.md` |
| Usage screen looked "off" and a cleaner version felt corporate | Structure was fine, but Folio had no personality in the design | Notebook direction: paper, ink outlines, sticker cards, playful copy (see `02-DESIGN.md`) |
| Bottom bar covered the last app row | List had no bottom padding for the floating bar | Add bottom content padding to scrolling lists |

## Fixed already (history)
| Problem | Fix |
|---------|-----|
| Login let me in with nothing typed | Local account with required name, valid email and password; login checks email + password |
| Fake projects and subjects under the student card | Real saved data in the app; sample data only in previews |
| Settings was a bottom tab | Settings opens from the top bar; bottom bar is Home, Projects, Journal, Usage, More |

## Useful commands
```
.\gradlew.bat assembleDebug
git status
git pull
& "D:\Documents\platform-tools\adb.exe" devices
```
