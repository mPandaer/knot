# Capability: Tag Management

## ADDED Requirements

### Requirement: Tag Creation
The system SHALL allow users to create new tags with optional color assignment.

#### Scenario: Auto-create tag on first use
- **WHEN** a user types a new tag name in the input interface
- **THEN** the tag is created when the note/todo is saved
- **AND** the tag receives a default color from a predefined palette
- **AND** the tag becomes available for future use

#### Scenario: Manual tag creation
- **WHEN** a user creates a tag in the tag management screen
- **THEN** the tag is added to the system
- **AND** can be assigned a custom color
- **AND** appears in tag selection lists

### Requirement: Tag Display
The system SHALL display tags as colored chips throughout the interface.

#### Scenario: Tag chip rendering
- **WHEN** a tag is displayed on a note or todo card
- **THEN** it appears as a rounded chip with the tag's assigned color
- **AND** the text color contrasts appropriately with the background
- **AND** the chip is tappable to filter by that tag

#### Scenario: Tag color consistency
- **WHEN** the same tag appears on multiple items
- **THEN** it uses the same color everywhere
- **AND** color persists across app restarts

### Requirement: Tag Filtering
The system SHALL allow filtering the timeline by one or multiple tags.

#### Scenario: Filter by single tag
- **WHEN** a user selects a tag filter
- **THEN** only items containing that tag are displayed
- **AND** the filter badge shows the active tag name
- **AND** the timeline scrolls to the top

#### Scenario: Clear tag filter
- **WHEN** a user taps the clear filter button
- **THEN** all items are displayed again
- **AND** the filter badge disappears

#### Scenario: Empty filter results
- **WHEN** no items match the selected tag
- **THEN** an empty state message is displayed
- **AND** suggests clearing the filter or creating new items

### Requirement: Tag Color Customization
The system SHALL allow users to change tag colors.

#### Scenario: Open color picker
- **WHEN** a user taps a tag in the tag management screen
- **THEN** a color picker dialog appears
- **AND** shows a predefined palette of colors

#### Scenario: Change tag color
- **WHEN** a user selects a new color
- **THEN** the tag's color is updated in the database
- **AND** all instances of the tag in the timeline immediately reflect the new color

#### Scenario: Color picker palette
- **WHEN** the color picker is displayed
- **THEN** it shows at least 12 distinct colors
- **AND** includes Material 3 theme colors for consistency
- **AND** prevents selecting the same color for adjacent tags (suggestion, not enforced)

### Requirement: Tag Management Interface
The system SHALL provide a dedicated screen for managing all tags.

#### Scenario: Navigate to tag management
- **WHEN** a user opens the navigation drawer and selects "Manage Tags"
- **THEN** the tag management screen is displayed
- **AND** shows all tags sorted alphabetically

#### Scenario: Tag list display
- **WHEN** the tag management screen is open
- **THEN** each tag shows its name, color chip, and usage count
- **AND** usage count indicates how many items have this tag
- **AND** tags with zero usage are shown but visually distinct

#### Scenario: Edit tag name
- **WHEN** a user long-presses a tag and selects "Rename"
- **THEN** an edit dialog appears with the current name
- **AND** saving updates the tag name everywhere
- **AND** validation prevents duplicate tag names

#### Scenario: Delete tag
- **WHEN** a user long-presses a tag and selects "Delete"
- **THEN** a confirmation dialog appears showing usage count
- **AND** confirming removes the tag from all items
- **AND** the tag is deleted from the system

#### Scenario: Delete unused tag
- **WHEN** a tag with zero usage is deleted
- **THEN** it is removed without affecting any items
- **AND** no confirmation is required

### Requirement: Tag Autocomplete
The system SHALL suggest existing tags during input.

#### Scenario: Show tag suggestions
- **WHEN** a user types in the tag input field
- **THEN** matching tags appear in a dropdown below the field
- **AND** suggestions are filtered by prefix match
- **AND** show the tag color chip next to each suggestion

#### Scenario: Select suggested tag
- **WHEN** a user taps a suggested tag
- **THEN** the tag is added to the current item
- **AND** the tag input field clears
- **AND** the input remains focused for adding more tags

#### Scenario: No matching tags
- **WHEN** a user's input doesn't match any existing tags
- **THEN** no suggestions are shown
- **AND** a hint indicates "Press Enter to create new tag"

### Requirement: Tag Usage Analytics
The system SHALL track tag usage for sorting and insights.

#### Scenario: Sort by usage frequency
- **WHEN** the tag management screen displays tags
- **THEN** tags can be sorted by usage count (descending)
- **AND** most frequently used tags appear first

#### Scenario: Last used timestamp
- **WHEN** a tag is applied to a new or existing item
- **THEN** the tag's "last used" timestamp is updated
- **AND** recent tags can be prioritized in suggestions

### Requirement: Tag Deletion Impact
The system SHALL handle tag deletion cleanly without breaking item display.

#### Scenario: Remove tag from items
- **WHEN** a tag is deleted
- **THEN** it is removed from the tags array of all items
- **AND** items that had only that tag now have an empty tags array
- **AND** no orphaned tag references remain

#### Scenario: Timeline update after deletion
- **WHEN** a tag is deleted while the timeline is filtered by that tag
- **THEN** the filter is cleared automatically
- **AND** the full timeline is displayed
