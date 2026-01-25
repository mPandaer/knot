# Change: Implement State Management

## Why
Currently, the application has a functional Domain layer (Use Cases) and Data layer (Repositories/Database), but lacks the presentation logic to connect these with the UI. To enable user interaction (creating notes, viewing timeline), we need to implement the ViewModel layer that manages UI state and invokes Use Cases.

## What Changes
- Implement `InputViewModel` to manage the bottom input bar state (text, type, validation) and handle item creation.
- Implement `TimelineViewModel` to manage the timeline feed state (loading, list data, empty state) and handle user actions (toggle status).
- Apply **Test-Driven Development (TDD)**: Write Unit Tests for ViewModels before implementation.
- Use `StateFlow` for reactive UI state updates.

## Impact
- **Specs**:
    - `input-interface`: Add state management requirements.
    - `timeline-feed`: Add state management requirements.
- **Code**:
    - New `presentation/` package structure.
    - New ViewModels: `InputViewModel`, `TimelineViewModel`.
    - New Unit Tests in `test/`.
