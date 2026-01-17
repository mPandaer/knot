# Capability: Todo Management

## ADDED Requirements

### Requirement: Todo Creation
The system SHALL allow users to create todo items with optional reminders.

#### Scenario: Create a basic todo
- **WHEN** a user enters text and submits it as a todo
- **THEN** a new NoteItem is created with type=TODO
- **AND** content is set to the user's input
- **AND** status is set to ACTIVE
- **AND** createdAt is set to the current Unix timestamp
- **AND** remindedAt is null

#### Scenario: Create todo with reminder
- **WHEN** a user sets a reminder time while creating a todo
- **THEN** remindedAt is set to the selected Unix timestamp
- **AND** a notification is scheduled for that time

### Requirement: Todo Completion
The system SHALL allow users to mark todos as complete or incomplete.

#### Scenario: Complete a todo
- **WHEN** a user taps the checkbox on an active todo
- **THEN** status changes to DONE
- **AND** the todo card displays strikethrough text
- **AND** the checkbox shows a checkmark
- **AND** the change persists in the database

#### Scenario: Uncomplete a todo
- **WHEN** a user taps the checkbox on a completed todo
- **THEN** status changes back to ACTIVE
- **AND** the strikethrough styling is removed
- **AND** the checkbox becomes empty

#### Scenario: Completed todos in timeline
- **WHEN** completed todos are displayed in the timeline
- **THEN** they remain visible but visually distinct
- **AND** are sorted by completion time (newest first) within completed group
- **AND** appear below active todos if sorted by status

### Requirement: Todo Display
The system SHALL display todos with a checkbox and distinct visual style.

#### Scenario: Todo card rendering
- **WHEN** a todo is displayed in the timeline
- **THEN** it shows an interactive checkbox on the left
- **AND** displays the content text
- **AND** shows all associated tags as colored chips
- **AND** displays reminder time if set (e.g., "Remind at 3:00 PM Today")
- **AND** uses a distinct visual style to differentiate from notes

#### Scenario: Overdue reminder indication
- **WHEN** a todo's remindedAt time has passed and status is ACTIVE
- **THEN** the reminder time is displayed in red
- **AND** shows "Overdue" label

### Requirement: Todo Reminders
The system SHALL schedule and deliver system notifications for todos with reminder times.

#### Scenario: Schedule reminder notification
- **WHEN** a todo with remindedAt is created or updated
- **THEN** an exact alarm is scheduled using AlarmManager
- **AND** the alarm includes the todo's id and content

#### Scenario: Deliver notification
- **WHEN** the reminder time arrives
- **THEN** a system notification is displayed
- **AND** the notification contains the todo content
- **AND** tapping the notification opens the app to the timeline

#### Scenario: Cancel reminder
- **WHEN** a todo's reminder is removed or the todo is completed
- **THEN** any scheduled alarm is cancelled
- **AND** no notification is delivered

#### Scenario: Update reminder time
- **WHEN** a todo's remindedAt time is changed
- **THEN** the old alarm is cancelled
- **AND** a new alarm is scheduled for the new time

### Requirement: Todo Editing
The system SHALL allow users to edit existing todos.

#### Scenario: Edit todo content
- **WHEN** a user taps a todo to edit it
- **THEN** the input field is populated with the current content
- **AND** the current reminder time is shown if set
- **AND** saving updates the content, tags, and reminder
- **AND** createdAt timestamp remains unchanged

### Requirement: Todo Deletion
The system SHALL allow users to delete todos with confirmation.

#### Scenario: Delete a todo with reminder
- **WHEN** a user deletes a todo that has a reminder
- **THEN** the scheduled notification is cancelled
- **AND** the todo is removed from the database
- **AND** the timeline updates immediately

#### Scenario: Delete completed todo
- **WHEN** a user deletes a completed todo
- **THEN** it is removed permanently
- **AND** no undo option is provided for completed items (to keep UI simple)

### Requirement: Reminder Time Selection
The system SHALL provide an intuitive date-time picker for setting reminders.

#### Scenario: Open reminder picker
- **WHEN** a user taps "Add Reminder" button
- **THEN** a date-time picker dialog appears
- **AND** defaults to the next hour on the current day

#### Scenario: Select reminder time
- **WHEN** a user selects a date and time
- **THEN** the selected timestamp is displayed in the input interface
- **AND** the picker closes

#### Scenario: Clear reminder
- **WHEN** a user taps "Clear Reminder" button
- **THEN** remindedAt is set to null
- **AND** any scheduled notification is cancelled
- **AND** the reminder display is removed

### Requirement: Notification Permission
The system SHALL request notification permission when needed.

#### Scenario: First reminder creation
- **WHEN** a user creates their first todo with a reminder
- **THEN** the app requests notification permission if not granted
- **AND** explains why the permission is needed

#### Scenario: Permission denied
- **WHEN** notification permission is denied
- **THEN** the reminder is still saved
- **AND** a message explains notifications won't work without permission
- **AND** provides a link to app settings
