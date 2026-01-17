# Capability: Timeline Feed

## ADDED Requirements

### Requirement: Unified Timeline Display
The system SHALL display notes and todos in a single chronological feed.

#### Scenario: Load initial timeline
- **WHEN** the app opens to the home screen
- **THEN** the timeline displays the 50 most recent items
- **AND** items are sorted by createdAt in descending order (newest first)
- **AND** both notes and todos are shown together

#### Scenario: Mixed content rendering
- **WHEN** the timeline contains both notes and todos
- **THEN** notes are displayed with note-style cards
- **AND** todos are displayed with checkbox cards
- **AND** each card type is visually distinguishable

### Requirement: Infinite Scroll
The system SHALL load more items as the user scrolls down.

#### Scenario: Trigger load more
- **WHEN** the user scrolls to within 5 items of the bottom
- **THEN** the next batch of 50 items is loaded from the database
- **AND** a loading indicator appears briefly
- **AND** new items are appended smoothly

#### Scenario: Reached end of timeline
- **WHEN** all items have been loaded
- **THEN** a "You've reached the beginning" message is displayed
- **AND** no more loading attempts occur

#### Scenario: No items exist
- **WHEN** the timeline is empty (no notes or todos)
- **THEN** an empty state message is displayed
- **AND** suggests creating the first note or todo

### Requirement: Timeline Sorting
The system SHALL support multiple sorting options for the timeline.

#### Scenario: Sort by creation time (default)
- **WHEN** the timeline is displayed with default sorting
- **THEN** items are ordered by createdAt descending
- **AND** newest items appear at the top

#### Scenario: Sort by status
- **WHEN** the user selects "Sort by status"
- **THEN** active todos appear first
- **AND** followed by notes
- **AND** followed by completed todos
- **AND** within each group, items are sorted by createdAt descending

#### Scenario: Sort order persistence
- **WHEN** the user changes sort order
- **THEN** the preference is saved locally
- **AND** persists across app restarts

### Requirement: Timeline Filtering
The system SHALL support filtering the timeline by type and tags.

#### Scenario: Filter by type - notes only
- **WHEN** the user selects "Notes only" filter
- **THEN** only items with type=NOTE are displayed
- **AND** todos are hidden

#### Scenario: Filter by type - todos only
- **WHEN** the user selects "Todos only" filter
- **THEN** only items with type=TODO are displayed
- **AND** notes are hidden

#### Scenario: Filter by tag
- **WHEN** the user selects a tag filter
- **THEN** only items containing that tag are displayed
- **AND** both notes and todos can match

#### Scenario: Combined filters
- **WHEN** both type and tag filters are active
- **THEN** items must match both conditions
- **AND** the filter badge shows "Notes · #work" format

#### Scenario: Clear all filters
- **WHEN** the user taps "Clear filters"
- **THEN** all filter conditions are removed
- **AND** the full timeline is displayed

### Requirement: Pull to Refresh
The system SHALL support pull-to-refresh to reload the timeline.

#### Scenario: Pull to refresh gesture
- **WHEN** the user pulls down at the top of the timeline
- **THEN** a loading indicator appears
- **AND** the timeline reloads from the database
- **AND** scroll position returns to the top

#### Scenario: New items after refresh
- **WHEN** the timeline is refreshed
- **THEN** any new items created in background (unlikely in single-user app) are displayed
- **AND** the list updates smoothly

### Requirement: Timeline Item Actions
The system SHALL provide swipe and long-press actions on timeline items.

#### Scenario: Swipe to delete
- **WHEN** the user swipes left on a timeline item
- **THEN** a delete confirmation button appears
- **AND** tapping confirms deletion
- **AND** swiping right cancels the action

#### Scenario: Long-press menu
- **WHEN** the user long-presses a timeline item
- **THEN** a context menu appears with options
- **AND** options include: Edit, Delete, Duplicate, Share
- **AND** tapping an option executes that action

### Requirement: Timeline Performance
The system SHALL optimize timeline rendering for smooth scrolling.

#### Scenario: Large dataset performance
- **WHEN** the timeline contains 1000+ items
- **THEN** scrolling remains smooth at 60fps
- **AND** memory usage stays under 100MB
- **AND** LazyColumn recycling works correctly

#### Scenario: Image-free constraint
- **WHEN** items are displayed in the timeline
- **THEN** no images or media are loaded (text-only design)
- **AND** rendering is optimized for text display

### Requirement: Timeline Search
The system SHALL provide a search interface to filter timeline content.

#### Scenario: Open search
- **WHEN** the user taps the search icon
- **THEN** a search bar appears at the top
- **AND** the keyboard opens automatically
- **AND** the timeline remains visible below

#### Scenario: Search results
- **WHEN** the user enters a search query
- **THEN** the timeline updates in real-time
- **AND** shows only items containing the query text (case-insensitive)
- **AND** matches in both content and tags

#### Scenario: Clear search
- **WHEN** the user clears the search field or closes search
- **THEN** the full timeline is restored
- **AND** previous scroll position is maintained if possible

### Requirement: Timeline State Preservation
The system SHALL preserve scroll position and filters across navigation.

#### Scenario: Navigate away and return
- **WHEN** the user navigates to another screen and returns
- **THEN** the timeline scroll position is restored
- **AND** active filters remain applied
- **AND** no unnecessary reloading occurs

#### Scenario: App process death
- **WHEN** the app is killed by the system and restarted
- **THEN** filters and sort preferences are restored
- **AND** the timeline loads from the top
