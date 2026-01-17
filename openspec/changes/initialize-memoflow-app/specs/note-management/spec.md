# Capability: Note Management

## ADDED Requirements

### Requirement: Note Creation
The system SHALL allow users to create text notes with automatic timestamps.

#### Scenario: Create a new note
- **WHEN** a user enters text and submits it as a note
- **THEN** a new NoteItem is created with type=NOTE
- **AND** content is set to the user's input
- **AND** createdAt is set to the current Unix timestamp
- **AND** status is set to ACTIVE
- **AND** remindedAt is null

#### Scenario: Empty content validation
- **WHEN** a user attempts to create a note with blank or whitespace-only content
- **THEN** the note is not created
- **AND** the input field remains focused for retry

### Requirement: Note Display
The system SHALL display notes in the timeline with proper formatting.

#### Scenario: Note card rendering
- **WHEN** a note is displayed in the timeline
- **THEN** it shows the full content text
- **AND** displays all associated tags as colored chips
- **AND** shows the creation date in relative format (e.g., "2 hours ago", "Yesterday")
- **AND** uses a distinct visual style to differentiate from todos

#### Scenario: Long content handling
- **WHEN** a note has content longer than 10 lines
- **THEN** it displays collapsed with "Show more" option
- **AND** expands to full content when tapped

### Requirement: Note Editing
The system SHALL allow users to edit existing notes.

#### Scenario: Edit note content
- **WHEN** a user taps a note to edit it
- **THEN** the input field is populated with the current content
- **AND** tags are pre-selected
- **AND** saving updates the content and tags
- **AND** createdAt timestamp remains unchanged

#### Scenario: Discard changes
- **WHEN** a user cancels editing
- **THEN** no changes are saved
- **AND** the note returns to its original display

### Requirement: Note Deletion
The system SHALL allow users to delete notes with confirmation.

#### Scenario: Delete a note
- **WHEN** a user triggers delete action (swipe or menu)
- **THEN** a confirmation dialog appears
- **AND** confirming removes the note from the database
- **AND** the timeline updates immediately

#### Scenario: Delete with undo
- **WHEN** a note is deleted
- **THEN** a Snackbar with "Undo" option appears for 5 seconds
- **AND** tapping "Undo" restores the note
- **AND** after 5 seconds, deletion becomes permanent

### Requirement: Note Tagging
The system SHALL support adding and removing tags on notes.

#### Scenario: Add tags during creation
- **WHEN** a user selects tags before submitting a note
- **THEN** the tags are stored in the note's tags field
- **AND** appear on the note card in the timeline

#### Scenario: Modify tags on existing note
- **WHEN** a user edits a note's tags
- **THEN** the tags list is updated
- **AND** the timeline reflects the changes immediately

#### Scenario: Remove all tags
- **WHEN** a user removes all tags from a note
- **THEN** the tags field becomes an empty list
- **AND** no tag chips are displayed on the note card

### Requirement: Note Search
The system SHALL provide basic content search for notes.

#### Scenario: Search by content
- **WHEN** a user enters a search query
- **THEN** only notes containing the query text are displayed
- **AND** matching is case-insensitive
- **AND** search clears when the query is empty
