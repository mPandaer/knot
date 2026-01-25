# Tasks

## Input UI
- [ ] Create `InputBarTest` (Compose Test)
    - [ ] Test: displays text field and submit button
    - [ ] Test: submit button is disabled when text is empty
    - [ ] Test: submit button is enabled when text is present
    - [ ] Test: typing updates text state (callback)
    - [ ] Test: type toggle changes state (callback)
    - [ ] Test: submit click triggers callback
- [ ] Implement `InputBar` composable
    - [ ] Basic layout (TextField + IconButtons)
    - [ ] **Multi-line configuration** (minLines=1, maxLines=5)
    - [ ] Submit button enable/disable logic
    - [ ] Type switching visual logic

## Timeline UI Items
- [ ] Create `NoteCardTest`
    - [ ] Test: displays content and time
- [ ] Implement `NoteCard`
    - [ ] Material Card styling
- [ ] Create `TodoCardTest`
    - [ ] Test: displays content and checkbox
    - [ ] Test: displays strikethrough when done
    - [ ] Test: checkbox click triggers callback
- [ ] Implement `TodoCard`
    - [ ] Checkbox logic
    - [ ] Text styling

## Timeline Screen
- [ ] Create `TimelineScreenTest`
    - [ ] Test: renders list of items
    - [ ] Test: displays empty state when list is empty
- [ ] Implement `TimelineScreen`
    - [ ] `LazyColumn` setup
    - [ ] Empty State view
    - [ ] Connect `TimelineViewModel` state
    - [ ] Integrate `InputBar` into the screen layout (or main scaffold)

## Integration
- [ ] Update `MainActivity` to show `TimelineScreen`
- [ ] Manual verification of the flow
    - [ ] Verify input clears on submit
    - [ ] Verify keyboard behavior
    - [ ] Verify scrolling with multiple items
