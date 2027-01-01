# API

The app has no server and makes no internet calls. The manifest has no internet permission. This file becomes real when online sync starts (Version 5).
Updated: 1 Jan 2027. Nothing here is built yet.

## Why we will need one
Data must live online so it works on several devices, and a few friends each need private accounts.

## Backend options
| Option | Pros | Cons |
|--------|------|------|
| A. Supabase (recommended) | Postgres database, Google sign-in, file storage and access rules built in, no custom server | Need to learn its Android library and row-level security |
| B. Firebase | Common with Android, good Google sign-in | Different database style, vendor lock-in |
| C. Own Go API | Full control | Most work: login, database, storage, hosting, security by hand |

Decision: not made. Recommendation is A.

## With option A the app talks to Supabase directly
| Action | What happens |
|--------|--------------|
| Sign in | Google ID token to Supabase Auth, session returned |
| Profile | Upsert one row in `profiles` |
| Projects, journal, achievements, certificates | Insert, update, delete, select rows |
| Photos | Upload to storage, keep the file path in the row |
| Study sessions | Insert rows |
| Usage | Upsert today's rows in `daily_usage` |

All calls use HTTPS and the signed-in session. Row-level security keeps each user's rows private. The local password salt/hash never leaves the phone.

## If a custom API is chosen (option C)
`POST /auth/google`, `GET/PUT /profile`, `GET/POST/PUT/DELETE /projects`, `/journal`, `/achievements`, `/certificates`, `POST /study-sessions`, `POST /usage`, `GET /usage?from=&to=`. Every endpoint needs a valid token.

## Rules
- The app never contains a server secret key.
- No network code and no internet permission before Version 5.
- Before the first upload, the app must explain what is uploaded and offer "delete my data".
