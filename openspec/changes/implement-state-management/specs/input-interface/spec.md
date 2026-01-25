## ADDED Requirements
### Requirement: Input State Management
The system SHALL manage the state of the user input area.

#### Scenario: Text Entry
- **WHEN** the user types text into the input field
- **THEN** the UI state SHALL update to reflect the new text
- **AND** the submit action SHALL be enabled if the text is not blank

#### Scenario: Type Toggling
- **WHEN** the user toggles between Note and Todo modes
- **THEN** the UI state SHALL update the active ItemType

#### Scenario: Submission Success
- **WHEN** the user submits a valid entry
- **THEN** the appropriate Use Case (CreateNote or CreateTodo) SHALL be invoked
- **AND** the input text SHALL be cleared upon success

#### Scenario: Submission Failure
- **WHEN** the submission fails (e.g., database error)
- **THEN** the input text SHALL remain in the input field
- **AND** an error message SHALL be exposed to the UI (e.g., via a one-time event or state property)