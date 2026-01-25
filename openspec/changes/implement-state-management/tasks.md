## 1. InputViewModel Implementation (TDD)
- [x] 1.1 Create `InputUiState` data class.
- [x] 1.2 Create `InputViewModelTest` class (Red).
    - Add test: `initial state is correct`.
    - Add test: `onTextChanged updates state and submit enablement`.
    - Add test: `onTypeChanged updates state`.
    - Add test: `onSubmit calls CreateNoteUseCase when type is NOTE`.
    - Add test: `onSubmit calls CreateTodoUseCase when type is TODO`.
    - Add test: `onSubmit clears text after success`.
    - Add test: `onSubmit does nothing when text is blank` (Negative Case).
    - Add test: `onSubmit preserves text and sets error when use case fails` (Failure Case).
- [x] 1.3 Implement `InputViewModel` to pass tests (Green).
- [x] 1.4 Refactor `InputViewModel` (Blue).

## 2. TimelineViewModel Implementation (TDD)
- [x] 2.1 Create `TimelineUiState` data class.
- [x] 2.2 Create `TimelineViewModelTest` class (Red).
    - Add test: `initial state is loading`.
    - Add test: `state shows items when use case emits list`.
    - Add test: `state shows empty view when use case emits empty list`.
    - Add test: `onToggleTodoStatus calls ToggleTodoStatusUseCase`.
- [x] 2.3 Implement `TimelineViewModel` to pass tests (Green).
- [x] 2.4 Refactor `TimelineViewModel` (Blue).
