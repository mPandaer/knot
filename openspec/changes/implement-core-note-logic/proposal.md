# Change: Implement Core Note Logic

## Why
To enable the fundamental capability of creating notes and viewing them in a timeline, which is the core value proposition of the Knot application. This moves the project from data layer setup to business logic implementation, as defined in the Roadmap Phase 2.1.

## What Changes
This change implements the Domain layer logic for:
1.  **Note Creation**: Validating and persisting new notes.
2.  **Timeline Retrieval**: Fetching note streams for the UI with pagination support for optimal performance.

### Core Components
-   `CreateNoteUseCase`: Encapsulates logic for creating a new `NoteItem` of type `NOTE`.
-   `GetTimelineItemsUseCase`: Encapsulates logic for retrieving the timeline feed with pagination.

### Scope
-   **Included**:
    -   Creation logic (validation, timestamping).
    -   Pagination-enabled retrieval logic (connecting to repository pagination methods).
    -   Reactive data change observation (Flow-based).
    -   Unit tests for both UseCases covering pagination scenarios.
-   **Excluded**:
    -   UI implementation (ViewModels, Screens).
    -   Todo-specific logic (reminders, status toggling).
    -   Tag management logic.

## Impact
-   **Capabilities**: Adds the ability for the app to logically handle "Create Note" and "Show Timeline with Pagination" operations.
-   **Architecture**: Populates the Domain layer, connecting Data repositories to future Presentation components.
-   **Performance**: Enables 60fps scrolling with 1000+ items through pagination (per project.md constraints).
