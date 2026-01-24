# Design: Tag Domain Logic (Basic)

## Overview
This design covers the creation and color management of `Tag` entities. It establishes the "Weak Reference" pattern where `NoteItem` references tags by name, and `TagEntity` holds the metadata (Color).

## Architecture

### Entities
- **Tag**: Value object in Domain (`name`, `color`, `usageCount`).
- **TagEntity**: DB Entity.

### Consistency: Weak Reference Model
- **Notes**: Store tags as a JSON array of strings `["Work", "Urgent"]`.
- **Tags**: Store metadata in `TagEntity` (PK: `name`).

**Implication**:
- Creating a note with "Work" *must* ensure a "Work" `TagEntity` exists so that we know what color to render it with.
- If a `TagEntity` is missing for a tag string found in a Note, the UI should fallback to a default color (graceful degradation), but the Domain logic aims to prevent this by auto-creating tags on note save.

### Color Palette
To ensure visual consistency and accessibility, we will not allow arbitrary RGB values.
- **Palette**: A predefined list of ~12 Material Design 3 compliant colors.
- **Storage**: Stored as Hex Strings (`#RRGGBB`) in the DB.
- **Assignment**:
    - **Auto**: Randomly selected from the palette when a tag is first created.
    - **Manual**: User selects from the palette (handled by `UpdateTagColorUseCase`).

### Workflows

**Create Note with Tags**:
1. User submits Note with tags `["Work", "NewTag"]`.
2. `CreateNoteUseCase` loops through tags.
3. Calls `CreateTagUseCase("Work")` -> Exists -> No Op (or increment usage in future).
4. Calls `CreateTagUseCase("NewTag")` -> Not Found -> `TagRepository.insert(Tag("NewTag", randomColor))`.
5. `NoteRepository.insert(Note)` is called.

**Update Tag Color**:
1. User selects "Work" and picks "Blue".
2. `UpdateTagColorUseCase("Work", "#0000FF")` is called.
3. `TagRepository.update(...)` updates the single row.
4. UI observes `TagRepository` or refreshes to see new color on all "Work" chips.