# Change: Add Core Todo Logic

## Why
Phase 2 of the roadmap requires implementing the domain logic for Todo items to separate business rules from UI and Data layers. This enables the app to handle Todo specific operations like creation, completion toggling, and reminder updates.

## What Changes
- Implement `CreateTodoUseCase` to handle Todo creation validation and defaults.
- Implement `ToggleTodoStatusUseCase` to switch Todos between ACTIVE and DONE.
- Implement `UpdateTodoReminderUseCase` to update the `remindedAt` timestamp for Todos.

## Impact
- **Affected Specs**: `todo-core` (New functionality)
- **Affected Code**: `domain/usecase/`
