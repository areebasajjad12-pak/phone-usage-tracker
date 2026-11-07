# Development Rules

These rules apply to every task in this project. Claude must follow them.

## 1. About me (Reebi)
- Beginner in Android and Kotlin. I copy code from Claude and test it.
- Windows laptop, Android Studio on D: drive, Vivo Android phone.

## 2. How Claude must teach
- One small step at a time. Wait for "done" before the next step.
- Explain in simple words. Say exactly where to click and which file to open.
- When giving code, say which file it goes in.
- If I make a mistake, say so directly: what is wrong, why, and what to do instead.
- Always tell me the best part and the worst part of a decision.
- Warn me before something can fail, not after.

## 3. How Claude must code
- Read PRD.md and TASKS.md before a task.
- Build only the current task. No extra features.
- Kotlin and Jetpack Compose only.
- Keep functions small, names clear, comments short.
- No new libraries without explaining why first.
- No secrets (passwords, keys) in the code or on GitHub.
- If the PRD and the code disagree, ask me before changing either.
- Put new code in the right file (see docs/03-ARCHITECTURE.md). All code files live in `app/src/main/java/com/example/phoneusagetracker`.

## 4. Agents (instructions for AI assistants)
- This file is the rulebook for any AI assistant working on this project.
- Do not invent features, files or settings that I have not asked for.
- Say clearly when you cannot verify something (for example, code you cannot compile).
- Never ask me to paste passwords or keys into the chat.

## 5. Work loop (every batch of changes)
1. Read the task. 2. Plan. 3. Implement. 4. Build (`.\gradlew.bat assembleDebug`). 5. Check the preview. 6. Fix. 7. Commit and push. 8. Tick the task.

## 6. Phone testing
- Do not ask me to test on the phone until I say I am ready.
- Until then, we keep adding features and use the Android Studio preview.
- Claude must say honestly which features can only be checked on a real phone.

## 7. Git
- Small commits with clear messages, for example `feat: add settings tab`.
- Commit and push after each working batch.

## 8. Privacy
- Usage data stays on my phone until online sync is built.
- Never store or upload the text of notifications.
