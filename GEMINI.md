# Knot - Project Context

# 最重要的事情
1. 每次回复我的时候，叫我Pandaer

## Project Overview
**Knot** (also referred to as MemoFlow in specifications) is an Android application designed for quick note-taking and todo management. It follows an "Input First" philosophy, prioritizing immediate capture of thoughts and tasks in a unified timeline interface.

## Technology Stack
- **Language**: Kotlin (2.0+)
- **UI Framework**: Jetpack Compose (Material 3)
- **Architecture**: MVVM + Clean Architecture
- **Database**: Room (Local SQLite)
- **Dependency Injection**: Hilt
- **Async**: Kotlin Coroutines & Flow
- **Build System**: Gradle (Kotlin DSL)

## Architecture
The project strictly follows **Clean Architecture** principles:

1.  **Presentation Layer** (`ui/`, `viewmodel/`):
    - Uses Jetpack Compose for UI.
    - `ViewModel` exposes `StateFlow` to UI.
    - Unidirectional Data Flow (UDF).
2.  **Domain Layer** (`domain/`):
    - Pure Kotlin (no Android dependencies).
    - Contains `Models`, `Repository Interfaces`, and `UseCases`.
    - Business logic resides here.
3.  **Data Layer** (`data/`):
    - Implements Repository interfaces.
    - Manages data sources (Room Database, DataStore).
    - Maps Entities (DB) to Models (Domain).

## Development Workflow & Conventions

### 1. Test-Driven Development (TDD)
**Strict TDD is enforced.**
- **Red**: Write a failing test first (Unit test for Domain/ViewModel, Instrumented for Data).
- **Green**: Write minimal code to pass the test.
- **Blue**: Refactor while keeping tests green.
- **Coverage**: High coverage for Domain logic is a priority.

### 2. OpenSpec Integration
The project uses `OpenSpec` for feature planning.
- **Specs**: Located in `openspec/specs/`.
- **Roadmap**: `openspec/roadmap.md` tracks progress.
- **Workflow**:
    1.  Read `openspec/changes/<change>/tasks.md` for implementation steps.
    2.  After completing a feature/task, **update `openspec/roadmap.md`** by checking off `[x]` the corresponding item.

### 3. Code Style
- **Formatting**: Kotlin standard conventions.
- **Naming**:
    - `Entity` (DB), `Dao`, `Repository` (Interface & Impl).
    - `UseCase` for single-responsibility business logic.
    - `ViewModel`, `UiState`.
- **Package Structure**:
    ```
    com.pandaer.knot/
    ├── data/
    │   ├── local/ (Room DB, DAOs, Entities)
    │   └── repository/ (Impl)
    ├── domain/
    │   ├── model/
    │   ├── repository/ (Interfaces)
    │   └── usecase/
    ├── presentation/ (or ui/)
    │   ├── theme/
    │   └── <feature>/
    └── di/ (Hilt Modules)
    ```

## Key Commands

### Building & Running
- **Build**: `./gradlew build`
- **Run (Debug)**: `./gradlew installDebug`
- **Clean**: `./gradlew clean`

### Testing
- **Unit Tests**: `./gradlew testDebugUnitTest` (Fast, local JVM)
- **Instrumented Tests**: `./gradlew connectedDebugAndroidTest` (Requires emulator/device)
- **All Tests**: `./gradlew test`

## Important Configuration Files
- `openspec/project.md`: Detailed project context and business rules.
- `libs.versions.toml`: Dependency version catalog.
- `app/build.gradle.kts`: App module build configuration.
- `app/src/main/AndroidManifest.xml`: Android manifest.
