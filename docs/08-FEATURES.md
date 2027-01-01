# Feature Overview

Folio organizes student life into five core areas with theme control and local data portability.

## Version 1 Features

### 1. Home Dashboard
- **Student ID Card**: Gradient card displaying photo, name, university, course, semester, bio, and optional student ID.
- **Statistics Tiles**: Live counters for total projects, consecutive journal streak days, and today's total screen time.
- **Quick Access Rows**: Continue working card for active projects, recent journal entries, 7-day week activity strip, and usage glance.

### 2. Projects Portfolio
- **Project Cards**: Includes cover photos, status chips, tags, start date, and links (GitHub, live demo, external links).
- **Status Filter Chips**: Filter by All, Idea, In progress, or Done.
- **Smart Form**: Dynamic form inputs that hide link fields when project status is marked as "Idea".

### 3. Reflections & Journal
- **Entry Management**: Log thoughts by date with title and text body.
- **Mood Selector**: Emoji mood selection (the only location in the app where emojis are used).
- **Date Navigation**: Easily move between days to inspect past entries.

### 4. Phone Usage Tracking
- **Android UsageStats**: Real screen time monitoring powered by Android system APIs.
- **Privacy Controls**: Master tracking pause switch and per-app visibility controls.

### 5. Achievements & Certificates (More Tab)
- **Credential Showcase**: Organizes achievements and certificates with issuer, date, photo preview, and external link.

### 6. Application Shell & Navigation
- **Top Action Bar**: Quick "+" dropdown menu to create items, centered Folio title, and top-right Settings gear icon.
- **Floating Bottom Bar**: Rounded floating navigation bar with high-contrast active indicators.

### 7. Dual Theme System
- **Light Theme**: "Frosted Slate & Ocean Blue" palette (`#CFD9E3` background, `#E9EEF3` cards, `#2E6F9E` Ocean Blue highlights, `#12161C` primary text).
- **Dark Theme**: Minimalist black & lightest grey palette (`#0B0B0D` background, `#16161A` cards, `#F2F2F5` primary text).
- **Explicit Choice**: Only Light and Dark options in Settings (no default/system theme option).

### 8. Data Backup & Export
- **JSON Serialization**: Exports profile, projects, journal entries, and credentials into a single formatted `folio_backup.json` file.
- **Android System File Saver**: Integrated with `ActivityResultContracts.CreateDocument("application/json")`.
