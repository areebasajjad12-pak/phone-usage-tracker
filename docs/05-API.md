# API

Today the app has no server and makes no internet calls. This file becomes real when online sync starts (Version 5).

## Why we need one
Data must live online so it works on several devices, and a few friends each need their own private account.

## Backend options
| Option | Pros | Cons |
|--------|------|------|
| A. Supabase (recommended) | Postgres database, Google sign-in and access rules built in, no custom server to write | Need to learn its Android library and set up row-level security |
| B. Firebase | Very common with Android, good Google sign-in | Different database style, more vendor lock-in |
| C. Own Go API | Full control | Most work: login, database, hosting, security all by hand |

Decision: not made yet. Recommendation is A.

## With option A the app talks to Supabase directly
No custom endpoints are needed. Planned calls:
| Action | What happens |
|--------|--------------|
| Sign in | Get a Google ID token on the phone, send it to Supabase Auth, receive a session |
| Save profile | Insert or update one row in `profiles` |
| Upload usage | Upsert today's rows in `daily_usage` |
| Read usage | Select rows from `daily_usage` for a date range |
| Activity log | Insert, update, delete rows in `activity_log` |
| Settings | Upsert one row in `user_settings` |

All calls use HTTPS and the signed-in user's session. Row-level security makes sure each user only sees their own rows.

## If a custom API is chosen later (option C)
Same actions as above, as endpoints:
`POST /auth/google`, `GET/PUT /profile`, `POST /usage`, `GET /usage?from=&to=`, `GET/POST/PUT/DELETE /activity`, `GET/PUT /settings`.
Every endpoint requires a valid token.

## Rules
- The app never contains a server secret key.
- No network code until Version 5. Add the internet permission only then.
