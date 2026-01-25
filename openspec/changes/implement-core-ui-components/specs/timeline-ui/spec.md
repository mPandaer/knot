# Timeline UI Specification

## Purpose
Define the behavior and visual requirements for the timeline feed that displays notes and todos.

## ADDED Requirements

### Requirement: List Display
The Timeline Screen SHALL display a chronological list of NoteItems.

#### Scenario: Rendering Items
- **GIVEN** a list of mixed Note and Todo items provided by the ViewModel
- **THEN** they are displayed in a scrollable list
- **AND** the order provided by the ViewModel is preserved (UI does not re-sort)

#### Scenario: Empty State
- **GIVEN** the list of items is empty
- **THEN** an "Empty State" message or illustration is displayed (e.g., "No notes yet")

### Requirement: Note Item Presentation
Notes SHALL be displayed as simple cards.

#### Scenario: Note Card Content
- **WHEN** a Note item is rendered
- **THEN** it displays the content text
- **AND** it displays the creation time (relative or formatted)

### Requirement: Todo Item Presentation
Todos SHALL be displayed with a checkbox indicating their status.

#### Scenario: Active Todo
- **WHEN** a Todo has `status=ACTIVE`
- **THEN** the checkbox is unchecked
- **AND** the text is normal

#### Scenario: Completed Todo
- **WHEN** a Todo has `status=DONE`
- **THEN** the checkbox is checked
- **AND** the text has a strikethrough decoration

### Requirement: Todo Interaction
Todos SHALL allow toggling their completion status directly from the list.

#### Scenario: Tapping Checkbox
- **WHEN** the user taps the checkbox on a Todo card
- **THEN** an `onToggle` event is emitted for that item
