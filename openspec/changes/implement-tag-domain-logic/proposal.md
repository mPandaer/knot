# Proposal: Implement Basic Tag Domain Logic (Creation & Colors)

## Goal
Implement the foundational business logic for Tag creation and color customization. This aligns strictly with **Roadmap Phase 2.3**.

## Scope
- **In Scope**:
    - `CreateTagUseCase`: Handle manual and automatic tag creation.
    - `UpdateTagColorUseCase`: Handle updating a tag's color.
    - Integration with `CreateNoteUseCase` and `CreateTodoUseCase` to ensure tags are auto-created when used.
    - Definition of a standardized Color Palette.
- **Out of Scope (Deferred to Phase 4)**:
    - Tag Deletion (and cascading removal).
    - Tag Renaming (and consistency updates).
    - Tag Listing/Sorting (`GetTagsUseCase`).
    - UI Implementation.

## Motivation
To support the "Colored Tags" feature, we need a way to create tags and assign/update their colors. This proposal establishes the data integrity rules for tag creation (e.g., ensuring a tag exists before a note references it) without introducing complex management features yet.

## Dependencies
- Requires `TagRepository` (already implemented in Phase 1).
- Modifies `CreateNoteUseCase` and `CreateTodoUseCase`.

## Breaking Changes
None.

## Migration Plan
None (New functionality).