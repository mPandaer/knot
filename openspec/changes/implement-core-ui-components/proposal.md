# Implement Core UI Components

## Summary
This proposal aims to implement the core UI components for the Knot application, specifically the Input Bar and the Timeline Screen (including Note and Todo cards). This corresponds to item 3.2 in the Roadmap. The implementation will follow a strict Test-Driven Development (TDD) approach using Jetpack Compose.

## Motivation
Currently, the application has a solid data and domain layer, and basic ViewModels, but lacks the visual interface for users to interact with. Implementing these core UI components is essential to reach the "UI Prototype" milestone (Phase 3) and verify the end-to-end flow from user input to data persistence.

## Proposed Changes
1.  **Input UI**: Implement `InputBar` component.
    -   Text input field.
    -   Type switcher (Note/Todo).
    -   Integration with `InputViewModel`.
2.  **Timeline UI**: Implement `TimelineScreen` and item cards.
    -   `TimelineScreen` using `LazyColumn`.
    -   `NoteCard` for displaying notes.
    -   `TodoCard` for displaying todos with checkbox interaction.
    -   Integration with `TimelineViewModel`.
3.  **Theming**: Ensure usage of Material 3 theming.

## Verification Plan
### Automated Tests
-   **Screenshot Tests / UI Tests**: Use Compose UI Test to verify the rendering and interaction of `InputBar`, `NoteCard`, and `TodoCard`.
-   **Integration Tests**: Verify that UI interactions correctly trigger ViewModel events and update UI state.

### Manual Verification
-   Launch the app and verify:
    -   Can type text in the Input Bar.
    -   Can switch between Note and Todo types.
    -   Can add a new item and see it appear in the timeline.
    -   Can scroll the timeline.
    -   Can toggle Todo completion status.
