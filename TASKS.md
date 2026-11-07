# Tasks

One task at a time. Tick a task only when it works.
Rule: no phone test until Reebi says she is ready.

## Done
- [x] TASK-001 to 004: Android Studio, project folder, Git and GitHub, new Android project
- [-] TASK-005: Emulator (skipped, not needed)
- [x] TASK-006 to 008: Vivo setup, run on phone (via APK), first push to GitHub
- [x] TASK-009 to 013: Usage Access permission, check function, permission screen, tested on phone
- [x] Design round 1: welcome, login, create account, dashboard (sample data), student tab (mock), permission screen
- [x] Settings tab: tracking on/off switch, phone permission button, per-app show/hide switches
- [x] Code cleanup: split into MainActivity, Style, Data, AuthScreens, HomeScreens, Previews

## Now: documentation
- [ ] Add README, RULES, TASKS and the docs folder to the project
- [ ] Delete the old PDF copies (PRD.pdf.pdf, RULES.pdf.pdf, TASKS.pdf.pdf) after the new files are in
- [ ] Commit and push

## Next: Version 1, real data
- [ ] TASK-014: Read today's usage with UsageStatsManager (new file `UsageRepository.kt`)
- [ ] TASK-015: Remove apps with 0 minutes
- [ ] TASK-016: Real app names (add `<queries>` to the manifest so Android 11+ shows them)
- [ ] TASK-017: Real app icons
- [ ] TASK-018: Sort most used first, total screen time
- [ ] TASK-019: Connect real data to the dashboard and to the Settings switches
- [ ] TASK-020: Pull-to-refresh, loading state, empty state
- [ ] TASK-021: Commit and push

## Later
- [ ] Phone test round (only when Reebi says she is ready)
- [ ] Version 2: time ranges, charts, most and least used
- [ ] Version 3: notification access, history, unseen counts
- [ ] Version 4: reminders and Vivo battery settings
- [ ] Version 5: Google sign-in, online sync, student card and activity log

## Decisions waiting
- [ ] App name
- [ ] Backend choice (see docs/05-API.md)
- [ ] When to add real login (recommended: after Version 2)
