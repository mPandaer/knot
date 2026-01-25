# Project Context

# 当前运行环境
1. 你运行在WSL2中，而当前项目处于Windows中，所以如果要访问文件，你需要利用带挂载格式的路径，比如/mnt/c/xxx。
2. 执行非构建命令的时候可是使用Linux中的命令，比如git,grep,cat等等
3. 但是在执行构建任务的时候，比如使用Windows中的构建脚本，比如./gradlew.bat,像这样** cmd.exe /c "gradlew.bat assembleDebug" **来执行程序的构建

## Purpose
Knot is an Android application that combines quick note-taking with todo list functionality in a unified timeline interface. The app follows an "Input First" philosophy, prioritizing immediate capture of thoughts and tasks over complex organization.


## RoadMap
具体的开发计划参考 ./roadmap.md

## Tech Stack
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose with Material 3
- **Architecture**: MVVM + Clean Architecture (Data, Domain, Presentation layers)
- **Database**: Room Database (SQLite wrapper)
- **Dependency Injection**: Hilt
- **Notifications**: Android AlarmManager + NotificationManager
- **State Management**: Kotlin StateFlow
- **Navigation**: Jetpack Navigation Compose
- **Preferences**: DataStore

## Project Conventions

### Code Style
- Follow official Kotlin coding conventions
- Use meaningful variable and function names
- Prefer immutability (val over var)
- Use trailing commas in multi-line declarations
- Maximum line length: 120 characters
- Use explicit types for public APIs, type inference for local variables

### Package Structure
```
com.pandaer.knot/
├── data/              # Data layer (repositories, DAOs, entities)
├── domain/            # Domain layer (models, use cases, repository interfaces)
├── presentation/      # Presentation layer (ViewModels, UI screens)
├── di/                # Dependency injection modules
└── ui/                # Shared UI components and theme
```

### Naming Conventions
- **Entities**: Suffix with `Entity` (e.g., `NoteItemEntity`)
- **DAOs**: Suffix with `Dao` (e.g., `NoteItemDao`)
- **Repositories**: Suffix with `Repository` (e.g., `NoteRepository`)
- **Use Cases**: Suffix with `UseCase` (e.g., `CreateNoteUseCase`)
- **ViewModels**: Suffix with `ViewModel` (e.g., `TimelineViewModel`)
- **UI State**: Suffix with `UiState` (e.g., `TimelineUiState`)
- **Composables**: PascalCase, descriptive names (e.g., `TimelineScreen`, `NoteCard`)

### Architecture Patterns
- **Clean Architecture**: Strict separation between Data, Domain, and Presentation layers
- **Repository Pattern**: Abstract data sources behind repository interfaces
- **Use Case Pattern**: Each business operation is a separate use case class
- **MVVM**: ViewModels expose StateFlow, UI observes and reacts
- **Unidirectional Data Flow**: UI sends events to ViewModel, ViewModel updates state
- **Dependency Inversion**: Domain layer defines interfaces, Data layer implements them

### Testing Strategy (TDD)
We follow a strict **Test-Driven Development (TDD)** workflow to ensure code quality and design correctness from the start.

#### TDD Workflow Steps
1.  **Write a Failing Test (Red)**:
    - Before writing any production code, write a unit test that defines the expected behavior.
    - Run the test to confirm it fails (compilation error or assertion failure).
2.  **Make it Pass (Green)**:
    - Write the *minimum* necessary code to make the test pass.
    - Do not worry about code quality or optimization at this stage.
3.  **Refactor (Blue)**:
    - Improve the code structure, readability, and performance.
    - Remove duplication.
    - Ensure all tests still pass after refactoring.

#### Testing Levels
- **Unit Tests (Local JVM)**:
  - **Scope**: Domain Models, Use Cases, ViewModels, Utility classes.
  - **Tools**: JUnit 4/5, MockK, Coroutines Test.
  - **Convention**: Fast execution, isolated from Android framework.
- **Integration Tests (Instrumented)**:
  - **Scope**: Room DAOs, Repository implementations, Data Sources.
  - **Tools**: AndroidJUnit4, Room (in-memory).
  - **Convention**: Verify database interactions and query correctness.
- **UI Tests (Compose)**:
  - **Scope**: Screens, Composables, Navigation flows.
  - **Tools**: Compose UI Test.
  - **Convention**: Verify state rendering and user interactions.

#### Naming & Standards
- **Naming Convention**: `thingUnderTest_condition_expectedResult` (e.g., `getNotes_whenDatabaseEmpty_returnsEmptyList`).
- **Structure**: Arrange-Act-Assert (AAA) pattern.
- **Coverage Goal**: >80% for Domain and Data layers; >60% for Presentation layer.

### Git Workflow
- **Branch Naming**: `feature/description`, `bugfix/description`, `refactor/description`
- **Commit Messages**: Conventional Commits format
  - `feat: add note creation functionality`
  - `fix: resolve notification scheduling bug`
  - `refactor: simplify tag filtering logic`
  - `test: add unit tests for TimelineViewModel`
  - `docs: update README with setup instructions`
- **Pull Requests**: Required for all changes, must pass CI checks
- **Code Review**: At least one approval required before merge

### OpenSpec Integration Workflow
- **Post-Apply Checklist**: After applying any OpenSpec change, you MUST update `openspec/roadmap.md`
  - Check if the completed change satisfies any roadmap items
  - Mark completed items as `[x]` (checkbox state only)
  - NEVER modify roadmap structure, phase names, or item descriptions
  - Only toggle checkbox states: `- [ ]` → `- [x]`
- **Mapping Strategy**:
  - Read the change's `proposal.md` to understand what was built
  - Cross-reference with `roadmap.md` phase items
  - Update checkboxes for items that are now fully implemented
  - If uncertain about whether an item is complete, leave it unchecked

## Domain Context

### Core Concepts
- **NoteItem**: The fundamental entity representing both notes and todos
- **Type**: Enum distinguishing between NOTE and TODO items
- **Status**: Enum for ACTIVE (incomplete) and DONE (completed) states
- **Tags**: Flexible categorization system with color-coding
- **Timeline**: Chronological feed displaying all items together
- **Reminder**: Optional notification scheduled for todo items

### Business Rules
- Notes and todos share the same data structure for unified display
- Tags are case-sensitive and can contain Unicode characters
- Reminder times must be in the future when set
- Completed todos remain visible in the timeline (not archived)
- Tags are automatically created when first used
- Deleting a tag removes it from all items
- Items are sorted by creation time (newest first) by default

### User Workflows
1. **Quick Capture**: User opens app → types in bottom input → submits → item appears at top
2. **Todo with Reminder**: User toggles to todo mode → enters text → sets reminder → submits
3. **Tag Filtering**: User taps tag chip → timeline filters to show only items with that tag
4. **Complete Todo**: User taps checkbox → todo marked done with strikethrough
5. **Tag Management**: User opens drawer → manages tags → changes colors → deletes unused tags

## Important Constraints

### Technical Constraints
- **Minimum SDK**: API 24 (Android 7.0)
- **Target SDK**: API 36 (Android 15)
- **Local-Only**: No backend server or cloud sync in v1
- **Text-Only**: No support for images, audio, or file attachments
- **Single-User**: No multi-user or collaboration features
- **Offline-First**: All functionality works without internet connection

### Design Constraints
- **Material 3**: Must follow Material Design 3 guidelines
- **Accessibility**: Must support TalkBack and dynamic text sizing
- **Performance**: 60fps scrolling with 1000+ items
- **Battery**: Minimal battery impact from notifications

### Business Constraints
- **Simplicity**: Avoid feature bloat, focus on core use case
- **No Monetization**: Free app, no ads or in-app purchases in v1
- **Privacy**: No data collection or analytics in v1

## External Dependencies

### Android Jetpack
- Room: Local database persistence
- Compose: Declarative UI framework
- Navigation: Screen navigation
- Lifecycle: ViewModel and lifecycle-aware components
- DataStore: Key-value storage for preferences

### Third-Party Libraries
- Hilt: Dependency injection
- Kotlin Coroutines: Asynchronous programming
- Kotlin Flow: Reactive streams

### System APIs
- AlarmManager: Scheduling exact-time reminders
- NotificationManager: Displaying system notifications
- PackageManager: Checking notification permissions

## Future Considerations

### Potential Features (Not in v1)
- Cloud sync with backend API
- Rich text formatting (bold, italic, lists)
- Image attachments
- Voice notes
- Widgets for home screen
- Recurring tasks
- Subtasks and checklists
- Export to PDF or text file
- Dark mode customization
- Backup and restore

### Scalability Considerations
- Database schema designed to accommodate future fields
- Repository pattern allows swapping data sources (e.g., adding remote API)
- Clean Architecture enables adding new features without major refactoring
- Tag system can be extended to support hierarchies or categories
