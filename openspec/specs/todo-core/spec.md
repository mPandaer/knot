# todo-core Specification

## Purpose
TBD - created by archiving change add-todo-core-logic. Update Purpose after archive.
## Requirements
### Requirement: Create Todo Item
The system SHALL provide a UseCase to create a new Todo item.

#### Scenario: Successful todo creation
- **WHEN** valid content is provided (non-empty)
- **THEN** a new `NoteItem` is persisted with `type=TODO`, `status=ACTIVE`
- **AND** it contains the provided content and optional tags

#### Scenario: Empty content validation
- **WHEN** empty or blank content is provided
- **THEN** an `IllegalArgumentException` is thrown

#### Scenario: Create with future reminder
- **WHEN** valid content and a future reminder time are provided
- **THEN** a new Todo is created with `remindedAt` set to the provided timestamp

#### Scenario: Past reminder validation during creation
- **WHEN** a past reminder timestamp is provided during creation
- **THEN** an `IllegalArgumentException` is thrown

### Requirement: Toggle Todo Status
The system SHALL provide a UseCase to toggle the completion status of a Todo item.

#### Scenario: Toggle ACTIVE to DONE
- **WHEN** an ACTIVE Todo item is toggled
- **THEN** it is updated to `status=DONE` in the repository

#### Scenario: Toggle DONE to ACTIVE
- **WHEN** a DONE Todo item is toggled
- **THEN** it is updated to `status=ACTIVE` in the repository

#### Scenario: Type validation for toggle
- **WHEN** a `NoteItem` of type `NOTE` is provided
- **THEN** an `IllegalArgumentException` is thrown (only Todos can be toggled)

#### Scenario: Non-existent Todo handling
- **WHEN** a Todo item that doesn't exist in the repository is toggled
- **THEN** the operation fails gracefully (repository update handles missing item)

### Requirement: Update Todo Reminder
The system SHALL provide a UseCase to update the reminder time of a Todo item.

#### Scenario: Set future reminder
- **WHEN** a valid future timestamp is provided for a Todo
- **THEN** the item is updated with the new `remindedAt` timestamp

#### Scenario: Clear reminder
- **WHEN** a null timestamp is provided
- **THEN** the `remindedAt` field is cleared (set to null)

#### Scenario: Past reminder validation
- **WHEN** a past timestamp is provided
- **THEN** an `IllegalArgumentException` is thrown

#### Scenario: Type validation for reminder
- **WHEN** a `NoteItem` of type `NOTE` is provided
- **THEN** an `IllegalArgumentException` is thrown (only Todos can have reminders)

