# Tasks

1.  - [x] Create `CreateNoteUseCase` class in `domain/usecase`.
    -   [x] Define `operator invoke`.
    -   [x] Implement validation and repository call.
2.  - [x] Create unit tests for `CreateNoteUseCase` in `test/.../domain/usecase`.
    -   [x] Test empty content validation.
    -   [x] Test successful creation.
3.  - [x] Create `GetTimelineItemsUseCase` class in `domain/usecase` with pagination support.
    -   [x] Define `loadPage(limit, offset)` method.
    -   [x] Define `observeDataChanges()` Flow method.
    -   [x] Define `getTotalCount()` method.
    -   [x] Implement pagination logic using `NoteRepository.getItemsPaginated()`.
4.  - [x] Create unit tests for `GetTimelineItemsUseCase`.
    -   [x] Test `loadPage` pagination behavior.
    -   [x] Test `loadPage` parameter validation.
    -   [x] Test `observeDataChanges` flow propagation.
    -   [x] Test `getTotalCount` functionality.
    -   [x] Test pagination workflow (multi-page loading).
