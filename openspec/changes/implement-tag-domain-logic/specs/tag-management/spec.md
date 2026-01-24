# Capability: Tag Management Domain Logic (Basic)

## ADDED Requirements

### Requirement: Tag Creation
The system SHALL provide domain logic to ensure tags exist when used.

#### Scenario: Create new tag
- **WHEN** the `CreateTagUseCase` is invoked with a new tag name
- **THEN** it persists a new Tag entity
- **AND** assigns a random color from the predefined palette
- **AND** sets initial usage count to 0 (or 1 if context implies)

#### Scenario: Create existing tag (Idempotency)
- **WHEN** `CreateTagUseCase` is invoked with an existing tag name
- **THEN** it does not create a duplicate
- **AND** returns the existing tag

#### Scenario: Auto-create on Note Creation
- **WHEN** `CreateNoteUseCase` or `CreateTodoUseCase` is called with tags
- **THEN** the system ensures all provided tags exist in the Tag repository
- **AND** creates any missing tags automatically

### Requirement: Tag Color Modification
The system SHALL allow updating a tag's color.

#### Scenario: Update Tag Color
- **WHEN** `UpdateTagColorUseCase` is called with a new color from the palette
- **THEN** the Tag entity is updated in the persistence layer
- **AND** the new color is returned

#### Scenario: Update tag color with invalid format
- **WHEN** `UpdateTagColorUseCase` is called with an invalid color format (e.g., "invalid-hex")
- **THEN** it throws a validation error (or ignores the update)
- **AND** the tag color remains unchanged

#### Scenario: Update non-existent tag
- **WHEN** `UpdateTagColorUseCase` is called for a tag name that does not exist
- **THEN** it throws a "Tag Not Found" error