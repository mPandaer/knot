# Tasks

## Input UI
- [x] Create `InputBarTest` (Compose Test)
    - [x] Test: displays text field and submit button
    - [x] Test: submit button is disabled when text is empty
    - [x] Test: submit button is enabled when text is present
    - [x] Test: typing updates text state (callback)
    - [x] Test: type toggle changes state (callback)
    - [x] Test: submit click triggers callback
- [x] Implement `InputBar` composable
    - [x] Basic layout (TextField + IconButtons)
    - [x] **Multi-line configuration** (minLines=1, maxLines=5)
    - [x] Submit button enable/disable logic
    - [x] Type switching visual logic

## Timeline UI Items
- [x] Create `NoteCardTest`
    - [x] Test: displays content and time
- [x] Implement `NoteCard`
    - [x] Material Card styling
- [x] Create `TodoCardTest`
    - [x] Test: displays content and checkbox
    - [x] Test: displays strikethrough when done
    - [x] Test: checkbox click triggers callback
- [x] Implement `TodoCard`
    - [x] Checkbox logic
    - [x] Text styling

## Timeline Screen
- [x] Create `TimelineScreenTest`
    - [x] Test: renders list of items
    - [x] Test: displays empty state when list is empty
    - [x] Test: displays loading state when isLoading
- [x] Implement `TimelineScreen`
    - [x] `LazyColumn` setup
    - [x] Empty State view
    - [x] Connect `TimelineViewModel` state
    - [x] Integrate `InputBar` into the screen layout (or main scaffold)

## Integration
- [x] Update `MainActivity` to show `TimelineScreen`
- [ ] Manual verification of the flow
    - [ ] Verify input clears on submit
    - [ ] Verify keyboard behavior
    - [ ] Verify scrolling with multiple items
