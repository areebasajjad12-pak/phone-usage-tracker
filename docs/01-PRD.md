# PRD: Folio

Status: Version 1 Complete | Owner: Reebi | Updated: March 2026

## 1. Product
Folio is a personal student space application for Android. It combines a digital student ID card, project portfolio, daily reflection journal, achievement showcase, and on-device phone usage analytics.

## 2. Problem
Student information and records are fragmented across chat links, camera photos, and local note apps. Students also lack clear visibility into how much time they spend on productive projects versus smartphone apps.

## 3. Core Features (Version 1)
1. **Home Dashboard**:
   - Digital Student ID card with profile photo, name, university, course, semester, bio, and optional student ID display.
   - Three key statistics tiles: project count, journal streak days, and today's screen time.
   - Quick action sections: continue working card, recent projects, recent journal entries, 7-day activity strip, and usage summary.
2. **Projects Management**:
   - Project cards featuring cover photos, status badges (Idea, In progress, Done), tags, and external links.
   - Status filtering (All, Idea, In progress, Done).
   - Adaptive project creation form (hides external link inputs when status is set to "Idea").
3. **Journal & Reflections**:
   - Daily journal entries with date navigation (previous/next day), title, text, and mood selection.
   - Emojis restricted strictly to the journal mood picker.
4. **Phone Usage Analytics**:
   - Real-time Android UsageStats integration.
   - Master tracking toggle to pause usage tracking.
   - Individual per-app visibility switches in Settings.
5. **Achievements & Certificates (More Tab)**:
   - Showcase achievements and certificates with issue date, organization, description, links, and credential photos.
6. **Top Bar & Navigation**:
   - Top action bar featuring a "+" quick creation dropdown menu, centered Folio title, and Settings gear icon.
   - Floating pill bottom navigation bar with high-contrast active tab styling.
7. **Theme Engine**:
   - Dual theme support: Light Mode ("Frosted Slate & Ocean Blue") and Dark Mode (black & lightest grey).
   - Removed default/system theme fallback for guaranteed visual consistency.
8. **Settings & Data Management**:
   - Profile editing and account logout.
   - Appearance mode selector (Light / Dark).
   - Phone usage permission shortcuts and app visibility manager.
   - JSON Backup & Export: serializes profile, projects, journal entries, and achievements into a downloadable `folio_backup.json` file via Android System File Saver.

## 4. Technical Architecture
- **Language & Framework**: 100% Kotlin with Jetpack Compose & Material 3.
- **Data Storage**: On-device JSON storage (`profile.json`, `projects.json`, `journal.json`, `credentials.json`, `session`, `app_settings`).
- **Icons**: Custom vector line drawing engine in `FolioIcons.kt` (emoji-free UI).
