# Input UI Specification

## Purpose
Define the behavior and visual requirements for the input component where users create new notes and todos.

## ADDED Requirements

### Requirement: Text Entry
The Input Bar SHALL allow users to enter multi-line text.

#### Scenario: Basic Text Entry
- **WHEN** the user taps the input field
- **THEN** the keyboard appears and text can be typed
- **AND** the submit button becomes enabled if text is not empty

#### Scenario: Multi-line Input
- **WHEN** the user enters long text or newlines
- **THEN** the input field expands vertically (up to a reasonable limit, e.g., 5 lines) before scrolling

### Requirement: Item Type Selection
The Input Bar SHALL allow users to toggle between "Note" and "Todo" creation modes.

#### Scenario: Default Mode
- **GIVEN** the app is launched (fresh start)
- **THEN** the default type is "NOTE" (selection is not persisted across sessions)

#### Scenario: Switch to Todo
- **WHEN** the user taps the "Todo" icon/button
- **THEN** the input mode changes to "Todo"
- **AND** the UI visual indicator updates (e.g., icon change or highlight)

### Requirement: Submission
The Input Bar SHALL emit a submit event when triggered with valid content.

#### Scenario: Submit Action
- **WHEN** the user taps the submit button (enabled)
- **THEN** the `onSubmit` event is triggered
- **AND** the input field is cleared (handled by state update)

#### Scenario: Empty State
- **WHEN** the input text is empty or blank
- **THEN** the submit button is disabled
- **AND** the `onSubmit` event cannot be triggered
