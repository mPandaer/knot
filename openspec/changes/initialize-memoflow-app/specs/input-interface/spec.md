# Capability: Input Interface

## ADDED Requirements

### Requirement: Bottom-Anchored Input Bar
The system SHALL provide a persistent input bar at the bottom of the screen.

#### Scenario: Input bar visibility
- **WHEN** the home screen is displayed
- **THEN** the input bar is visible at the bottom
- **AND** remains fixed above the system navigation bar
- **AND** does not scroll with the timeline

#### Scenario: Input bar layout
- **WHEN** the input bar is displayed
- **THEN** it shows a text field with hint "Add note or todo..."
- **AND** a type toggle button (Note/Todo)
- **AND** a submit button (send icon)
- **AND** all elements fit in a single row on most devices

### Requirement: Input Type Selection
The system SHALL allow users to choose between creating a note or todo.

#### Scenario: Default input type
- **WHEN** the input bar is first displayed
- **THEN** the type is set to NOTE by default
- **AND** the toggle button shows "Note" label

#### Scenario: Toggle to todo
- **WHEN** the user taps the type toggle button
- **THEN** the type switches to TODO
- **AND** the toggle button shows "Todo" label
- **AND** a reminder button appears

#### Scenario: Toggle back to note
- **WHEN** the user taps the toggle button while in TODO mode
- **THEN** the type switches back to NOTE
- **AND** the reminder button disappears
- **AND** any set reminder is cleared

### Requirement: Text Input
The system SHALL provide a text field for entering content.

#### Scenario: Focus input field
- **WHEN** the user taps the input field
- **THEN** the keyboard appears
- **AND** the input field expands vertically if needed
- **AND** the timeline scrolls to keep the input visible

#### Scenario: Multi-line input
- **WHEN** the user enters text longer than one line
- **THEN** the input field expands up to 5 lines
- **AND** becomes scrollable if content exceeds 5 lines
- **AND** the submit button remains visible

#### Scenario: Input validation
- **WHEN** the user attempts to submit empty or whitespace-only content
- **THEN** the submit button is disabled
- **AND** no item is created

### Requirement: Tag Selection
The system SHALL provide an interface for adding tags to the current input.

#### Scenario: Open tag selector
- **WHEN** the user taps the tag button (# icon)
- **THEN** a tag selection bottom sheet appears
- **AND** shows all existing tags with color chips
- **AND** includes a text field to create new tags

#### Scenario: Select existing tag
- **WHEN** the user taps an existing tag in the selector
- **THEN** the tag is added to the current input
- **AND** appears as a chip below the text field
- **AND** the tag selector remains open for adding more tags

#### Scenario: Create new tag inline
- **WHEN** the user types a new tag name and presses Enter
- **THEN** the new tag is created with a default color
- **AND** is added to the current input
- **AND** appears in the tag selector for future use

#### Scenario: Remove selected tag
- **WHEN** the user taps the X on a selected tag chip
- **THEN** the tag is removed from the current input
- **AND** can be re-added if needed

#### Scenario: Close tag selector
- **WHEN** the user taps outside the tag selector or presses back
- **THEN** the selector closes
- **AND** selected tags remain on the input

### Requirement: Reminder Selection (Todo Mode)
The system SHALL provide a date-time picker for setting reminders on todos.

#### Scenario: Open reminder picker
- **WHEN** the input type is TODO and the user taps the reminder button
- **THEN** a date-time picker dialog appears
- **AND** defaults to the next hour on the current day

#### Scenario: Set reminder time
- **WHEN** the user selects a date and time
- **THEN** the reminder time is stored
- **AND** displays below the input field as "Remind at [time]"
- **AND** the reminder button shows an active state

#### Scenario: Clear reminder
- **WHEN** the user taps the reminder display or button again
- **THEN** the reminder is cleared
- **AND** the reminder button returns to inactive state

#### Scenario: Past time validation
- **WHEN** the user attempts to set a reminder in the past
- **THEN** an error message is displayed
- **AND** the reminder is not set

### Requirement: Submit Action
The system SHALL create the note or todo when the user submits.

#### Scenario: Submit note
- **WHEN** the user taps the submit button with type=NOTE
- **THEN** a new note is created with the entered content and tags
- **AND** the input field clears
- **AND** the timeline updates to show the new note at the top
- **AND** the keyboard remains open for quick consecutive entries

#### Scenario: Submit todo
- **WHEN** the user taps the submit button with type=TODO
- **THEN** a new todo is created with the entered content, tags, and reminder
- **AND** the input field clears
- **AND** the reminder is cleared
- **AND** the timeline updates to show the new todo at the top

#### Scenario: Submit with keyboard
- **WHEN** the user presses Enter on the keyboard (single-line mode)
- **THEN** the submit action is triggered
- **AND** behaves the same as tapping the submit button

### Requirement: Input State Preservation
The system SHALL preserve input state during navigation.

#### Scenario: Navigate away with unsaved input
- **WHEN** the user has entered text but not submitted
- **THEN** navigating to another screen preserves the input
- **AND** returning to the home screen restores the text, tags, and reminder

#### Scenario: Clear on app restart
- **WHEN** the app is fully closed and reopened
- **THEN** the input field is empty
- **AND** type is reset to NOTE

### Requirement: Input Accessibility
The system SHALL ensure the input interface is accessible.

#### Scenario: Screen reader support
- **WHEN** a screen reader is active
- **THEN** all input controls have descriptive labels
- **AND** state changes are announced
- **AND** the submit button announces "Create note" or "Create todo"

#### Scenario: Keyboard navigation
- **WHEN** using external keyboard navigation
- **THEN** Tab key moves between input controls
- **AND** Enter key submits the input
- **AND** Escape key closes the tag selector or clears focus

### Requirement: Input Feedback
The system SHALL provide immediate feedback for user actions.

#### Scenario: Submit success feedback
- **WHEN** a note or todo is successfully created
- **THEN** a brief haptic feedback is triggered
- **AND** the new item animates into the timeline
- **AND** no toast or snackbar is shown (to avoid clutter)

#### Scenario: Submit error feedback
- **WHEN** submission fails (e.g., database error)
- **THEN** an error snackbar appears with retry option
- **AND** the input content is preserved for retry

### Requirement: Quick Actions
The system SHALL provide shortcuts for common input patterns.

#### Scenario: Hashtag detection
- **WHEN** the user types "#tagname" in the content
- **THEN** the tag is automatically extracted and added to the tags list
- **AND** the hashtag remains in the content text

#### Scenario: Paste content
- **WHEN** the user pastes text from clipboard
- **THEN** the content is inserted at cursor position
- **AND** multi-line paste is supported
- **AND** formatting is stripped (plain text only)
