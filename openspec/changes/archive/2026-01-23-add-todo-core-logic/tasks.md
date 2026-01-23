## 1. CreateTodoUseCase Implementation (TDD)
- [x] 1.1 Write test: empty content throws exception
- [x] 1.2 Write test: blank content throws exception
- [x] 1.3 Write test: successful todo creation with defaults (type=TODO, status=ACTIVE)
- [x] 1.4 Write test: creation with tags
- [x] 1.5 Write test: creation with future reminder time
- [x] 1.6 Write test: past reminder time throws exception
- [x] 1.7 Implement CreateTodoUseCase to pass all tests
- [x] 1.8 Refactor if needed

## 2. ToggleTodoStatusUseCase Implementation (TDD)
- [x] 2.1 Write test: toggle ACTIVE to DONE
- [x] 2.2 Write test: toggle DONE to ACTIVE
- [x] 2.3 Write test: reject NOTE items (throw exception)
- [x] 2.4 Write test: handle non-existent item gracefully
- [x] 2.5 Implement ToggleTodoStatusUseCase to pass tests
- [x] 2.6 Refactor if needed

## 3. UpdateTodoReminderUseCase Implementation (TDD)
- [x] 3.1 Write test: set valid future reminder
- [x] 3.2 Write test: reject past reminder time
- [x] 3.3 Write test: clear reminder (set to null)
- [x] 3.4 Write test: reject NOTE items (throw exception)
- [x] 3.5 Implement UpdateTodoReminderUseCase to pass tests
- [x] 3.6 Refactor if needed

## 4. Quality Assurance
- [x] 4.1 Run all tests and verify passing (`./gradlew testDebugUnitTest`)
- [x] 4.2 Verify test coverage >80% for domain layer
- [x] 4.3 Code review and refactoring
