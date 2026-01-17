# Design: Core Note Logic (Updated with Pagination)

## Architecture
We follow the Clean Architecture Use Case pattern. Use Cases are single-responsibility classes that encapsulate a specific business rule or operation.

### CreateNoteUseCase
-   **Input**: `content: String`, `tags: List<String>` (optional).
-   **Logic**:
    1.  Validate content (not empty/blank). Throw `IllegalArgumentException` if invalid.
    2.  Create `NoteItem` with:
        -   `type = NOTE`
        -   `createdAt = System.currentTimeMillis()`
        -   `status = ACTIVE`
        -   `id = UUID` (default).
    3.  Call `NoteRepository.insert(item)`.
-   **Output**: Suspend function (throwing exception on failure).

### GetTimelineItemsUseCase (Pagination-Enabled)
-   **Design Decision**: Implements pagination to meet performance requirements (60fps scrolling with 1000+ items) as specified in `project.md` and roadmap requirement for "mixed stream pagination".

-   **API Surface**:
    1.  **`loadPage(limit: Int, offset: Int): List<NoteItem>`**
        -   Loads a specific page of timeline items
        -   Used for implementing lazy loading in LazyColumn
        -   Validates: `limit > 0` and `offset >= 0`
        -   Delegates to `NoteRepository.getItemsPaginated()`

    2.  **`observeDataChanges(): Flow<Int>`**
        -   Returns a Flow emitting total item count
        -   Allows UI to detect when data changes (new items added, items deleted)
        -   Triggers refresh/reload in the UI layer
        -   Implemented by mapping `getAllFlow()` to count

    3.  **`getTotalCount(): Int`**
        -   Returns total number of items in timeline
        -   Useful for calculating pagination boundaries
        -   Delegates to `NoteRepository.getCount()`

-   **Usage Pattern** (for ViewModel implementation):
    ```kotlin
    // Initial load
    val items = mutableStateListOf<NoteItem>()
    items.addAll(useCase.loadPage(limit = 20, offset = 0))

    // Load more on scroll
    items.addAll(useCase.loadPage(limit = 20, offset = items.size))

    // Observe changes and refresh when needed
    useCase.observeDataChanges().collect { totalCount ->
        // Refresh logic: reload if count changed
    }
    ```

-   **Rationale**:
    -   **Performance**: Pagination prevents loading all items at once, ensuring 60fps scrolling even with 1000+ items
    -   **Memory Efficiency**: Only loads visible + buffered items into memory
    -   **Reactivity**: `observeDataChanges()` provides Flow-based updates for real-time data changes
    -   **Flexibility**: Decouples pagination logic from UI, allowing different page sizes and strategies
    -   **Scalability**: As the app grows, pagination prevents performance degradation

## Dependencies
-   `NoteRepository`: Source of truth for data.
