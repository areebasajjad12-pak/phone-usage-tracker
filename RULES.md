# Development Rules

These rules apply to every task in this project. Any AI assistant working here must follow them.

## 1. About me (Reebi)
- Beginner in Android and Kotlin. I test code in Android Studio and on my phone.
- Windows laptop, Android Studio on D: drive, Vivo Android phone.
- I decide the product. The assistant advises, and says plainly when I am wrong.

## 2. How the assistant must teach
- One small step at a time. Wait for "done" before the next step when teaching.
- Simple words. Say exactly where to click and which file to open.
- When giving code, say which file it goes in. New files go in `app/src/main/java/com/example/phoneusagetracker`.
- If I make a mistake, say so: what is wrong, why, and what to do instead.
- Always tell me the best part and the worst part.
- Warn me before something can fail, not after.

## 3. How the assistant must code
- Read PRD and TASKS before a task.
- Build only the current slice. No extra features.
- Kotlin and Jetpack Compose only. No new libraries unless explained and agreed first.
- One job per file. Keep functions small, names clear, comments short.
- No fake data in the real app. Sample data is only for previews.
- Every empty list needs an empty state message.
- No secrets (passwords, keys) in code or on GitHub.
- If the PRD and the code disagree, ask before changing either.
- Say clearly when code could not be compiled or tested.

## 4. Design taste
- Folio must not feel plain or corporate.
- Agreed direction: a student notebook — warm paper background, ink outlines, sticker-like pastel cards, playful copy. See `docs/02-DESIGN.md`.
- Clean structure is good; generic banking-app style is not Folio.

## 5. Agents (instructions for AI assistants)
- This file is the rulebook for any AI assistant working on this project.
- Do not invent features, files or settings I did not ask for.
- Never ask me to paste passwords or keys in chat.
- Commit before letting an agent edit files, so we can go back.
- Check whether the laptop copy is ahead of GitHub before editing the repo. Unpushed local work and repo edits can clash.
- Prefer a branch and pull request for agent changes, so I can review before they land on `main`.

## 6. Work loop (every slice)
1. Read the task. 2. Plan. 3. Implement. 4. Build (`.\gradlew.bat assembleDebug`). 5. Check the preview. 6. Fix. 7. Commit and push. 8. Tick the task.

## 7. Phone testing
- Do not ask me to test on the phone until I say I am ready.
- Until then we keep building and use the Android Studio preview.
- The assistant must say honestly what can only be checked on a real phone.

## 8. Git
- Small commits with clear messages, for example `feat: add profile card`.
- Commit and push after each working slice.
- Keep `main` working. Agent work goes on a branch first.

## 9. Privacy
- Everything stays on my phone until online sync is built.
- Never store or upload notification text. The journal is private.
- The repo visibility (public or private) must match what I intend — check it, do not assume it.
