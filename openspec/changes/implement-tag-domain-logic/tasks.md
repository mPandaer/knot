# Implementation Tasks

## Phase 1: Foundation (DO FIRST)

- [x] **Define Color Palette** <!-- id: 0 -->
    - Create `TagColors` object in `domain/model` or `ui/theme` (Note: Domain shouldn't depend on UI, so maybe `domain/model/TagColor.kt` with hex strings, or keeps it simple).
    - **Decision**: Define `TagPalette` object in `domain/model` containing a list of safe Hex color strings.
    - Implement `TagPalette.getRandomColor()` for default assignment.
    - **Verification**: Unit test.

## Phase 2: Core CRUD

- [x] **Implement CreateTagUseCase** <!-- id: 1 -->
    - Create `CreateTagUseCase` class.
    - Logic:
        - Check if tag exists via Repository.
        - If NOT exists: Create `Tag` with `TagPalette.getRandomColor()` (or specific color if provided).
        - If exists: Return existing tag (idempotent).
    - **Verification**: Unit test with existing/non-existing tags.

- [x] **Implement UpdateTagColorUseCase** <!-- id: 2 -->
    - Create `UpdateTagColorUseCase` class.
    - Logic:
        - Validate color string (simple check).
        - Call `TagRepository.update(tag.copy(color = newColor))`.
    - **Verification**: Unit test.

## Phase 3: Integration

- [x] **Update CreateNoteUseCase** <!-- id: 3 -->
    - Inject `CreateTagUseCase`.
    - In `invoke`, iterate over `tags` list.
    - Call `createTagUseCase(tagName)` for each tag to ensure it exists.
    - **Verification**: Unit test verifying `CreateTagUseCase` is called.

- [x] **Update CreateTodoUseCase** <!-- id: 4 -->
    - Inject `CreateTagUseCase`.
    - Similar update as Note.
    - **Verification**: Unit test.