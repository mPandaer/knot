# Design: State Management Architecture

## Context
We are implementing the Presentation Layer for the Knot app. The Data and Domain layers are already in place. We need to follow the MVVM (Model-View-ViewModel) pattern as defined in the project conventions.

## Goals
- Provide a reactive state stream for the UI using `StateFlow`.
- Decouple UI from Domain logic.
- Ensure all logic is testable via Unit Tests.
- Handle "Input First" specific logic (e.g., resetting input after submission).

## Decisions

### Decision: State Modeling
We will use data classes for UI State to ensure immutability.

**InputUiState**:
```kotlin
data class InputUiState(
    val text: String = "",
    val type: ItemType = ItemType.NOTE, // NOTE or TODO
    val isSubmitEnabled: Boolean = false,
    val error: String? = null // One-shot error message (handled via state or effect)
)
```

**TimelineUiState**:
```kotlin
data class TimelineUiState(
    val items: List<NoteItem> = emptyList(),
    val isLoading: Boolean = true, // Start with loading
    val error: String? = null
)
```
- **Loading Strategy**: We display the loading indicator while the stream is initializing. If we have cached data, we show it. The `isLoading` flag can be used to show a progress bar if needed, or we can rely on the stream's emission of `emptyList` vs `List` to toggle "Empty" vs "Content" views. For v1, `isLoading` will be true until the first emission.

### Decision: ViewModel Responsibility
- **InputViewModel**:
    - Holds `InputUiState`.
    - Exposes methods: `onTextChanged`, `onTypeChanged`, `onSubmit`.
    - Calls `CreateNoteUseCase` or `CreateTodoUseCase`.
    - Handles errors by setting an error message in state (which UI can show as Snackbar).
- **TimelineViewModel**:
    - Holds `TimelineUiState`.
    - Subscribes to `GetTimelineItemsUseCase` flow.
    - Exposes methods: `onToggleTodoStatus`.
    - **Update Strategy**: We rely on the Single Source of Truth (Database via Flow). `onToggleTodoStatus` fires-and-forgets (or handles error), but does *not* optimistically update the local list. The DB update triggers a new emission from `GetTimelineItemsUseCase`, which updates the UI.

### Decision: Testing Strategy (TDD)
- Use `MainDispatcherRule` to mock `Main` dispatcher.
- Use `StateFlow` testing techniques (e.g., `backgroundScope` or `value` check).
- Mock Use Cases using `MockK`.

## Open Questions
- Should `TimelineViewModel` handle "Tag Filtering" now?
    - *Answer*: No, that is Phase 4.3 in Roadmap. We focus on basic timeline now.