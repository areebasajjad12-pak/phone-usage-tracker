# Development Rules

These rules apply to every task in this project. Claude must follow them.

## 1. About me (Reebi)
- Beginner in Android and Kotlin. I copy code from Claude and test it.
- Windows laptop, Android Studio on D: drive, Vivo Android phone.
- I decide the product. Claude advises, and says plainly when I am wrong.

## 2. How Claude must teach
- One small step at a time. Wait for "done" before the next step.
- Simple words. Say exactly where to click and which file to open.
- When giving code, say which file it goes in. New files go in `app/src/main/java/com/example/phoneusagetracker`.
- If I make a mistake, say so: what is wrong, why, and what to do instead.
- Always tell me the best part and the worst part.
- Warn me before something can fail, not after.

## 3. How Claude must code
- Read PRD and TASKS before a task.
- Build only the current slice. No extra features.
- Kotlin and Jetpack Compose only. No new libraries unless explained and agreed first.
- One job per file. Keep functions small, names clear, comments short.
- No fake data in the real app. Sample data is only for previews.
- Every empty list needs an empty state message.
- No secrets (passwords, keys) in code or on GitHub.
- If the PRD and the code disagree, ask before changing either.
- Say clearly when code could not be compiled by Claude.

## 4. Agents (instructions for AI assistants)
- This file is the rulebook for any AI assistant working on this project.
- Do not invent features, files or settings I did not ask for.
- Never ask me to paste passwords or keys in chat.
- Commit before letting an agent edit files, so we can go back.

## 5. Work loop (every slice)
1. Read the task. 2. Plan. 3. Implement. 4. Build (`.\gradlew.bat assembleDebug`). 5. Check the preview. 6. Fix. 7. Commit and push. 8. Tick the task.

## 6. Phone testing
- Do not ask me to test on the phone until I say I am ready.
- Until then we keep building and use the Android Studio preview.
- Claude must say honestly what can only be checked on a real phone.

## 7. Git
- Small commits with clear messages, for example `feat: add profile card`.
- Commit and push after each working slice.

## 8. Privacy
- Everything stays on my phone until online sync is built.
- Never store or upload notification text. The journal is private.
