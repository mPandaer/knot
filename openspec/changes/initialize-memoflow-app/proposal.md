# Change: Initialize Knot App - Input-First Note & Todo Hybrid

## Why

Building a new Android app that combines the simplicity of quick note-taking (inspired by Flomo) with todo list functionality in a unified timeline. The core philosophy is "Input First" - users should be able to capture thoughts and tasks immediately without friction, then organize them later. This addresses the common problem where traditional todo apps require too much upfront structure, and note apps lack actionable task tracking.

## What Changes

This is the foundation change that establishes the complete Knot application from the ground up.

### Core Features
- **Unified Timeline Feed**: Single infinite-scrolling timeline displaying both notes and todos in chronological order
- **Note Management**: Quick text note capture with automatic timestamp tracking
- **Todo Management**: Task items with completion status (active/done) and optional reminders
- **Tag System**: Flexible tagging system with color-coding and dedicated management interface
- **Input-First Interface**: Bottom-anchored persistent input field for immediate capture
- **Local Notifications**: System-level reminders for todo items with scheduled times
- **Data Persistence**: Room database for all local data storage

### Technical Stack
- Language: Kotlin
- UI: Jetpack Compose with Material 3 design system
- Architecture: MVVM + Clean Architecture (Domain, Data, Presentation layers)
- Database: Room Database
- Dependency Injection: Hilt
- Notifications: Android AlarmManager + NotificationManager

### Data Model
Core entity: `NoteItem`
- `id`: UUID (primary key)
- `content`: String (text content)
- `type`: Enum (NOTE | TODO)
- `status`: Enum (ACTIVE | DONE)
- `tags`: List<String> (associated tags)
- `createdAt`: Long (Unix timestamp)
- `remindedAt`: Long? (optional reminder time)

### Navigation Structure
- **Home Screen**: Timeline feed with filtering controls
- **Tag Management Screen**: Tag CRUD operations and color assignments
- **Input Bar**: Bottom-sheet style expandable input interface

## Impact

### New Specifications Created
This change establishes 6 new capability specs:
- `note-management`: Creating and displaying text notes
- `todo-management`: Creating, completing, and reminding tasks
- `tag-management`: Tag creation, color assignment, and filtering
- `timeline-feed`: Unified chronological display of items
- `input-interface`: Bottom-anchored input with tag selection
- `data-persistence`: Room database schema and operations

### Affected Code
All new code, primary areas:
- `app/src/main/java/com/pandaer/knot/data/`: Database entities, DAOs, repositories
- `app/src/main/java/com/pandaer/knot/domain/`: Use cases and domain models
- `app/src/main/java/com/pandaer/knot/presentation/`: ViewModels and Compose UI screens
- `app/build.gradle.kts`: New dependencies (Room, Hilt, etc.)

### Design Principles
- Simplicity first: No categories, priorities, or complex hierarchies initially
- Local-first: All data stored and processed locally, no cloud dependency
- Immediate feedback: Actions complete instantly with optimistic UI updates
- Minimal configuration: Sensible defaults, no setup wizard required
