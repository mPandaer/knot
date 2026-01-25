## ADDED Requirements
### Requirement: Timeline Feed State
The system SHALL manage the state of the chronological item feed, including loading, content, and error states.

#### Scenario: Initial Loading
- **WHEN** the view model is initialized
- **THEN** the UI SHALL show a loading indicator
- **AND** the content list SHALL be empty initially

#### Scenario: Content Loaded
- **WHEN** the data source returns a list of items
- **THEN** the UI SHALL hide the loading indicator
- **AND** display the items in the timeline

#### Scenario: Empty State
- **WHEN** the data source returns an empty list
- **THEN** the UI SHALL display an empty state message or illustration
- **AND** hide the loading indicator

#### Scenario: Item Status Toggling
- **WHEN** the user toggles the status of a Todo item
- **THEN** the system SHALL invoke the status toggle logic
- **AND** the UI SHALL reflect the change via the data stream update (Single Source of Truth) without optimistic local state modification