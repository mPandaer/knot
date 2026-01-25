# Core UI Design

## Architecture Pattern
We will follow the **Unidirectional Data Flow (UDF)** pattern strictly.

-   **State Hoisting**: All state will be hoisted to the top-level screen composables (`TimelineScreen`) which will collect state from ViewModels (`TimelineViewModel`, `InputViewModel`).
-   **Stateless Components**: Leaf components (`InputBar`, `NoteCard`, `TodoCard`) will be stateless, receiving data as parameters and exposing events as lambdas.

## Component Structure

### Input Component
-   `InputBar(text: String, type: ItemType, onTextChange: (String) -> Unit, onTypeChange: (ItemType) -> Unit, onSubmit: () -> Unit)`
-   **Behavior**:
    -   Purely controlled component. State is held by `InputViewModel`.
    -   `onSubmit` is called only when valid (text not empty).
    -   Submit button is disabled when text is empty/blank.
-   **Visuals**:
    -   Material 3 `TextField` or `OutlinedTextField`.
    -   **Multi-line support**: `minLines = 1`, `maxLines = 5` (scrollable afterwards).
    -   `IconButton` or `SegmentedButton` for type switching.
    -   Submit button (icon).

### Timeline Component
-   `TimelineScreen(uiState: TimelineUiState, onToggleTodo: (NoteItem) -> Unit)`
-   **Responsibility**:
    -   Renders the list provided by `uiState`.
    -   **Sorting**: Assumes `uiState.items` is already sorted by the ViewModel (newest first).
-   `TimelineList(items: List<NoteItem>, ...)`
    -   Uses `LazyColumn`.
    -   Handles distinct item keys for performance.
    -   Displays "Empty State" message/icon if list is empty.
-   `NoteCard(item: NoteItem)`
    -   Simple `Card` with `Text`.
-   `TodoCard(item: NoteItem, onToggle: () -> Unit)`
    -   `Card` with `Row`.
    -   `Checkbox` for status.
    -   `Text` with conditional strikethrough.

## Theming
-   Use standard Material 3 tokens (ColorScheme, Typography).
-   Support Dark Theme automatically via Material Theme.

## Testing Strategy (TDD)
1.  **Component Tests**: Write Compose tests for `InputBar` and cards in isolation.
    -   Verify elements are displayed.
    -   Verify callbacks are fired on interaction.
2.  **Screen Tests**: Write integration tests for `TimelineScreen`.
    -   Mock ViewModel or State.
    -   Verify list rendering.
