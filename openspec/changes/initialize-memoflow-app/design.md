# Design Document: Knot Architecture

## Context

Knot is a hybrid note-taking and todo management Android app built from scratch. The app emphasizes immediate input capture with minimal friction, displaying all items in a unified chronological timeline. This design document outlines the architectural decisions, patterns, and technical approach for the initial implementation.

### Background
- Target users: Individuals who want quick thought capture without complex organization
- Inspired by Flomo's "Input First" philosophy and traditional todo apps
- Single-user, local-first application (no backend or cloud sync in v1)
- Android-only, targeting API 24+ (Android 7.0+)

### Constraints
- Must work offline (local-first)
- No user authentication required
- No image or media support (text-only)
- Must support Android 13+ notification permissions
- Must handle exact alarm permissions for reminders

## Goals / Non-Goals

### Goals
- Provide instant input capture with < 2 second time-to-input
- Display unified timeline of notes and todos in chronological order
- Support flexible tagging with visual color coding
- Enable reliable local notifications for todo reminders
- Maintain smooth 60fps scrolling with 1000+ items
- Follow Material 3 design guidelines
- Implement Clean Architecture for maintainability

### Non-Goals
- Cloud synchronization or backup (future consideration)
- Rich text formatting or markdown support
- Image, audio, or file attachments
- Collaboration or sharing features
- Categories, folders, or hierarchical organization
- Priority levels or complex task metadata
- Recurring tasks or advanced scheduling
- Widget support (may add later)

## Architectural Decisions

### 1. Clean Architecture with MVVM

**Decision**: Use Clean Architecture with three layers (Data, Domain, Presentation) and MVVM pattern for UI.

**Rationale**:
- **Separation of Concerns**: Business logic isolated from UI and data sources
- **Testability**: Each layer can be tested independently with mocks
- **Maintainability**: Clear boundaries make code easier to understand and modify
- **Scalability**: Easy to add features like cloud sync later without major refactoring

**Structure**:
```
app/src/main/java/com/pandaer/knot/
├── data/
│   ├── local/
│   │   ├── entity/          # Room entities
│   │   ├── dao/             # Data Access Objects
│   │   └── AppDatabase.kt
│   ├── repository/          # Repository implementations
│   ├── notification/        # Notification and alarm logic
│   └── preferences/         # DataStore preferences
├── domain/
│   ├── model/               # Domain models (pure Kotlin)
│   ├── repository/          # Repository interfaces
│   └── usecase/             # Business logic use cases
└── presentation/
    ├── timeline/            # Timeline screen + ViewModel
    ├── input/               # Input interface + ViewModel
    ├── tag/                 # Tag management + ViewModel
    ├── navigation/          # Navigation graph
    └── ui/
        ├── theme/           # Material 3 theme
        └── components/      # Reusable composables
```

**Alternatives Considered**:
- **MVI (Model-View-Intent)**: More complex, overkill for this app's scope
- **Simple MVVM without Clean Architecture**: Would work but harder to test and scale
- **Repository pattern only**: Lacks clear business logic layer

### 2. Room Database for Local Storage

**Decision**: Use Room as the sole data persistence layer with a single `NoteItem` entity.

**Rationale**:
- **Type Safety**: Compile-time SQL verification prevents runtime errors
- **Kotlin Coroutines Support**: Native Flow support for reactive queries
- **Migration Support**: Built-in schema versioning for future changes
- **Performance**: Efficient SQLite wrapper with minimal overhead
- **Single Entity Design**: Notes and todos share the same structure, simplifying queries and UI

**Schema**:
```kotlin
@Entity(tableName = "note_items")
data class NoteItemEntity(
    @PrimaryKey val id: String,           // UUID as String
    val content: String,
    val type: String,                      // "NOTE" or "TODO"
    val status: String,                    // "ACTIVE" or "DONE"
    val tags: String,                      // JSON array: ["work", "urgent"]
    val createdAt: Long,                   // Unix timestamp (ms)
    val remindedAt: Long?                  // Nullable Unix timestamp
)
```

**Alternatives Considered**:
- **Separate Note and Todo entities**: More normalized but adds complexity for unified timeline queries
- **SQLite directly**: More control but loses type safety and requires more boilerplate
- **Realm**: Good alternative but Room is more standard in Android ecosystem

### 3. Hilt for Dependency Injection

**Decision**: Use Hilt for dependency injection across all layers.

**Rationale**:
- **Android-Optimized**: Built specifically for Android with lifecycle awareness
- **Compile-Time Safety**: Errors caught at compile time, not runtime
- **ViewModel Integration**: Seamless integration with Jetpack ViewModel
- **Scoping**: Proper scoping for singletons (Database, Repositories) and ViewModels
- **Reduced Boilerplate**: Annotations reduce manual factory code

**Modules**:
- `DatabaseModule`: Provides Room database and DAOs
- `RepositoryModule`: Binds repository interfaces to implementations
- `NotificationModule`: Provides notification and alarm components

**Alternatives Considered**:
- **Koin**: Simpler but runtime DI, less type-safe
- **Manual DI**: Too much boilerplate for this app's size
- **Dagger 2**: More powerful but steeper learning curve, Hilt is sufficient

### 4. Jetpack Compose with Material 3

**Decision**: Use Jetpack Compose for all UI with Material 3 design system.

**Rationale**:
- **Declarative UI**: Simpler state management and less boilerplate than XML
- **Material 3**: Modern design language with dynamic color support
- **Reusability**: Composable functions are easy to reuse and test
- **Performance**: Efficient recomposition with smart diffing
- **Future-Proof**: Google's recommended approach for new Android apps

**Key Composables**:
- `TimelineScreen`: Main screen with LazyColumn
- `NoteCard` / `TodoCard`: Item display components
- `InputBar`: Bottom-anchored input interface
- `TagSelector`: Bottom sheet for tag selection
- `TagManagementScreen`: Full-screen tag CRUD interface

**Alternatives Considered**:
- **XML Views**: Legacy approach, more verbose and harder to maintain
- **Material 2**: Older design system, Material 3 is the current standard

### 5. AlarmManager + NotificationManager for Reminders

**Decision**: Use AlarmManager for scheduling and NotificationManager for displaying reminders.

**Rationale**:
- **Exact Timing**: AlarmManager provides exact alarm delivery (with permission)
- **System Integration**: Native Android notifications with proper channels
- **Battery Efficiency**: System handles scheduling, no background service needed
- **Reliability**: Survives app restarts and device reboots (with BOOT_COMPLETED receiver)

**Implementation**:
- `AlarmScheduler`: Wraps AlarmManager to schedule/cancel alarms
- `AlarmReceiver`: BroadcastReceiver that triggers notifications
- `NotificationHelper`: Creates and displays notifications with proper channels

**Alternatives Considered**:
- **WorkManager**: Overkill for exact-time notifications, better for background tasks
- **Foreground Service**: Drains battery, not needed for simple reminders
- **Third-party libraries**: Adds dependency, native APIs are sufficient

### 6. StateFlow for Reactive UI Updates

**Decision**: Use Kotlin StateFlow in ViewModels to expose UI state.

**Rationale**:
- **Lifecycle Aware**: Compose's `collectAsState()` handles lifecycle automatically
- **Single Source of Truth**: UI state centralized in ViewModel
- **Immutability**: State updates are explicit and traceable
- **Testability**: Easy to test state changes in unit tests

**Pattern**:
```kotlin
class TimelineViewModel @Inject constructor(
    private val getTimelineItemsUseCase: GetTimelineItemsUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow<TimelineUiState>(TimelineUiState.Loading)
    val uiState: StateFlow<TimelineUiState> = _uiState.asStateFlow()

    // State updates via use cases
}
```

**Alternatives Considered**:
- **LiveData**: Older approach, StateFlow is more Kotlin-idiomatic
- **SharedFlow**: More complex, StateFlow's replay(1) is perfect for UI state
- **Channel**: Better for one-time events, not state

### 7. Tag Storage Strategy

**Decision**: Store tags as a JSON array string within the `NoteItem` entity, with a separate `Tag` entity for metadata (color, usage count).

**Rationale**:
- **Simplicity**: No many-to-many join table needed
- **Query Efficiency**: Room's JSON operators can filter by tag efficiently
- **Metadata Separation**: Tag colors and usage counts stored separately for easy updates
- **Flexibility**: Easy to add/remove tags without complex migrations

**Schema**:
```kotlin
@Entity(tableName = "tags")
data class TagEntity(
    @PrimaryKey val name: String,
    val color: String,              // Hex color code
    val usageCount: Int,
    val lastUsedAt: Long
)
```

**Alternatives Considered**:
- **Many-to-Many Join Table**: More normalized but adds query complexity
- **Tags as separate rows**: Would require complex aggregation queries
- **No Tag entity**: Would lose color and metadata, requiring recalculation

### 8. Pagination Strategy

**Decision**: Implement cursor-based pagination with 50 items per page in the timeline.

**Rationale**:
- **Performance**: Loading all items at once would be slow with 1000+ items
- **Memory Efficiency**: Only keep visible items in memory
- **Smooth UX**: LazyColumn handles recycling automatically
- **Simple Implementation**: Offset-based pagination is sufficient for local data

**Implementation**:
```kotlin
@Query("SELECT * FROM note_items ORDER BY createdAt DESC LIMIT :limit OFFSET :offset")
suspend fun getItemsPaginated(limit: Int, offset: Int): List<NoteItemEntity>
```

**Alternatives Considered**:
- **Paging 3 Library**: Overkill for local data, adds complexity
- **Load all items**: Would cause performance issues with large datasets
- **Smaller page size (20)**: More frequent loads, less smooth scrolling

### 9. Input State Management

**Decision**: Preserve input state in ViewModel using SavedStateHandle for process death.

**Rationale**:
- **User Experience**: Don't lose user's input during navigation or process death
- **Android Best Practice**: SavedStateHandle is designed for this use case
- **Simplicity**: No need for manual state serialization

**Implementation**:
```kotlin
class InputViewModel @Inject constructor(
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {
    var inputText by savedStateHandle.saveable { mutableStateOf("") }
    var selectedTags by savedStateHandle.saveable { mutableStateOf(emptyList<String>()) }
}
```

**Alternatives Considered**:
- **DataStore**: Too heavy for transient input state
- **No preservation**: Poor UX, users would lose input
- **Manual Bundle handling**: More boilerplate, SavedStateHandle is cleaner

### 10. Testing Strategy

**Decision**: Focus on unit tests for business logic and key UI tests for critical flows.

**Rationale**:
- **Fast Feedback**: Unit tests run quickly in CI/CD
- **High Coverage**: Use cases and ViewModels are easy to test
- **Critical Path Coverage**: UI tests ensure core flows work end-to-end
- **Pragmatic Approach**: 100% coverage not needed, focus on high-value tests

**Test Pyramid**:
- **Unit Tests (70%)**: Use cases, ViewModels, repositories with mocked DAOs
- **Integration Tests (20%)**: Repository tests with in-memory Room database
- **UI Tests (10%)**: Critical flows (create note, complete todo, filter by tag)

**Tools**:
- JUnit 4 for unit tests
- Turbine for testing Flows
- Espresso for UI tests
- MockK or Mockito for mocking

**Alternatives Considered**:
- **TDD (Test-Driven Development)**: Good practice but slows initial development
- **No tests**: Risky, would make refactoring difficult
- **Only UI tests**: Too slow and brittle

## Data Flow

### Creating a Note/Todo
1. User enters text in `InputBar` composable
2. User taps submit button
3. `InputViewModel` calls `CreateNoteUseCase` or `CreateTodoUseCase`
4. Use case creates domain model and calls `NoteRepository.insert()`
5. Repository converts to entity and calls `NoteItemDao.insert()`
6. Room inserts into database
7. DAO's Flow emits updated list
8. `TimelineViewModel` receives update via `GetTimelineItemsUseCase`
9. UI recomposes with new item at top

### Scheduling a Reminder
1. User sets reminder time in `ReminderPicker`
2. `InputViewModel` stores `remindedAt` timestamp
3. On submit, `CreateTodoUseCase` creates todo with reminder
4. Repository calls `AlarmScheduler.schedule(todoId, remindedAt)`
5. `AlarmScheduler` uses `AlarmManager.setExactAndAllowWhileIdle()`
6. At reminder time, `AlarmReceiver` receives broadcast
7. `AlarmReceiver` calls `NotificationHelper.showNotification()`
8. User taps notification, app opens to timeline

### Filtering by Tag
1. User taps tag chip in `FilterBar`
2. `TimelineViewModel` updates filter state
3. `GetTimelineItemsUseCase` receives new filter parameter
4. DAO query includes `WHERE tags LIKE '%"tagname"%'`
5. Room returns filtered results
6. UI recomposes with filtered timeline

## Risks / Trade-offs

### Risk: Notification Reliability
- **Issue**: Android may kill alarms on low battery or aggressive battery optimization
- **Mitigation**: Use `setExactAndAllowWhileIdle()`, request battery optimization exemption if needed
- **Trade-off**: Can't guarantee 100% delivery, but good enough for most users

### Risk: Tag Query Performance
- **Issue**: JSON LIKE queries may be slow with 10,000+ items
- **Mitigation**: Add index on tags column, consider full-text search if needed
- **Trade-off**: Simpler schema vs. potential performance issues at scale

### Risk: Process Death During Input
- **Issue**: User loses input if app is killed by system
- **Mitigation**: Use SavedStateHandle to persist input state
- **Trade-off**: Adds complexity but essential for good UX

### Risk: Large Content Handling
- **Issue**: Very long notes (10,000+ characters) may cause UI lag
- **Mitigation**: Implement content truncation with "Show more" expansion
- **Trade-off**: Slightly more complex UI logic

### Risk: Database Migration Complexity
- **Issue**: Future schema changes require careful migration
- **Mitigation**: Start with flexible schema, use Room's migration testing
- **Trade-off**: Over-engineering vs. future-proofing

## Migration Plan

This is a new app, so no migration is needed. However, for future versions:

### Version 1 → Version 2 (Example: Adding Priority Field)
1. Increment database version in `AppDatabase`
2. Add migration logic:
```kotlin
val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(database: SupportSQLiteDatabase) {
        database.execSQL("ALTER TABLE note_items ADD COLUMN priority TEXT DEFAULT 'NONE'")
    }
}
```
3. Test migration with Room's migration testing utilities
4. Provide fallback to destructive migration in debug builds only

### Rollback Strategy
- Room supports fallback to destructive migration (data loss)
- For production, always provide migration path
- Consider export/import feature for user data backup in future

## Open Questions

### 1. Tag Color Palette Size
- **Question**: How many predefined colors should we offer?
- **Options**: 8 colors (simple), 12 colors (balanced), 24 colors (flexible)
- **Decision**: Start with 12 Material 3 colors, can expand later

### 2. Completed Todo Visibility
- **Question**: Should completed todos be hidden by default or always visible?
- **Options**: Always visible, hidden by default with toggle, auto-hide after 7 days
- **Decision**: Always visible but visually distinct, user can filter if needed

### 3. Notification Sound/Vibration
- **Question**: Should reminders use default notification sound or custom?
- **Options**: System default, custom sound, user preference
- **Decision**: System default for v1, add preference in future

### 4. Tag Name Validation
- **Question**: Should we restrict tag names (length, special characters)?
- **Options**: No restrictions, max 20 chars, alphanumeric only
- **Decision**: Max 30 characters, allow Unicode for international users

### 5. Search Scope
- **Question**: Should search include tags or only content?
- **Options**: Content only, content + tags, separate filters
- **Decision**: Search both content and tags for better discoverability

## Performance Targets

- **App Launch**: < 1 second to timeline display
- **Input to Timeline**: < 500ms from submit to item appearing
- **Scroll Performance**: 60fps with 1000+ items
- **Database Query**: < 100ms for paginated timeline query
- **Memory Usage**: < 100MB with 5000 items loaded
- **APK Size**: < 10MB (release build with ProGuard)

## Accessibility Requirements

- All interactive elements have content descriptions
- Minimum touch target size: 48dp × 48dp
- Color contrast ratio: 4.5:1 for text, 3:1 for UI components
- Support TalkBack screen reader
- Support dynamic text sizing (up to 200%)
- Keyboard navigation support for external keyboards

## Security Considerations

- No sensitive data stored (no passwords, personal info)
- Database not encrypted (not needed for notes/todos)
- No network communication (no security vulnerabilities)
- Standard Android app sandboxing provides sufficient isolation
- Future: If cloud sync added, use HTTPS and token-based auth

## Conclusion

This design provides a solid foundation for Knot v1. The architecture is simple enough for rapid development but structured enough to support future enhancements like cloud sync, widgets, or rich text. The focus on local-first, input-first UX aligns with the product vision while keeping technical complexity manageable.
