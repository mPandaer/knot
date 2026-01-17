# Implementation Tasks

## 1. Project Setup and Dependencies
- [x] 1.1 Update `app/build.gradle.kts` with Room, Hilt, and other dependencies
- [x] 1.2 Add Hilt plugin to project-level `build.gradle.kts`
- [x] 1.3 Create Application class with `@HiltAndroidApp` annotation
- [x] 1.4 Update `AndroidManifest.xml` with Application class and permissions
- [x] 1.5 Add notification permission (POST_NOTIFICATIONS for Android 13+)
- [x] 1.6 Add exact alarm permission (SCHEDULE_EXACT_ALARM)

## 2. Data Layer - Database Schema
- [x] 2.1 Create `data/local/entity/NoteItemEntity.kt` with Room annotations
- [x] 2.2 Create `data/local/entity/TagEntity.kt` for tag metadata (color, usage count)
- [x] 2.3 Create type converters for List<String>, UUID, and Enums
- [x] 2.4 Create `data/local/dao/NoteItemDao.kt` with CRUD operations
- [x] 2.5 Create `data/local/dao/TagDao.kt` for tag operations
- [x] 2.6 Create `data/local/AppDatabase.kt` with Room database configuration
- [ ] 2.7 Write database migration strategy (version 1 initial schema)

## 3. Data Layer - Repository Implementation
- [x] 3.1 Create `domain/model/NoteItem.kt` domain model
- [x] 3.2 Create `domain/model/Tag.kt` domain model
- [x] 3.3 Create `domain/model/ItemType.kt` and `ItemStatus.kt` enums
- [x] 3.4 Create `data/repository/NoteRepositoryImpl.kt`
- [x] 3.5 Create `domain/repository/NoteRepository.kt` interface
- [x] 3.6 Create `data/repository/TagRepositoryImpl.kt`
- [x] 3.7 Create `domain/repository/TagRepository.kt` interface
- [x] 3.8 Create mapper functions between entities and domain models

## 4. Domain Layer - Use Cases
- [ ] 4.1 Create `domain/usecase/note/CreateNoteUseCase.kt`
- [ ] 4.2 Create `domain/usecase/note/UpdateNoteUseCase.kt`
- [ ] 4.3 Create `domain/usecase/note/DeleteNoteUseCase.kt`
- [ ] 4.4 Create `domain/usecase/note/GetAllNotesUseCase.kt`
- [ ] 4.5 Create `domain/usecase/todo/CreateTodoUseCase.kt`
- [ ] 4.6 Create `domain/usecase/todo/ToggleTodoStatusUseCase.kt`
- [ ] 4.7 Create `domain/usecase/todo/UpdateTodoReminderUseCase.kt`
- [ ] 4.8 Create `domain/usecase/tag/CreateTagUseCase.kt`
- [ ] 4.9 Create `domain/usecase/tag/UpdateTagColorUseCase.kt`
- [ ] 4.10 Create `domain/usecase/tag/DeleteTagUseCase.kt`
- [ ] 4.11 Create `domain/usecase/tag/GetAllTagsUseCase.kt`
- [ ] 4.12 Create `domain/usecase/timeline/GetTimelineItemsUseCase.kt` with filtering

## 5. Notification System
- [ ] 5.1 Create `data/notification/NotificationHelper.kt` for notification creation
- [ ] 5.2 Create `data/notification/AlarmScheduler.kt` for scheduling reminders
- [ ] 5.3 Create `data/notification/AlarmReceiver.kt` BroadcastReceiver
- [ ] 5.4 Register AlarmReceiver in AndroidManifest.xml
- [ ] 5.5 Create notification channel for reminders
- [ ] 5.6 Implement notification tap action to open app
- [ ] 5.7 Handle notification permission request flow

## 6. Dependency Injection
- [x] 6.1 Create `di/DatabaseModule.kt` providing Room database and DAOs
- [x] 6.2 Create `di/RepositoryModule.kt` binding repository implementations
- [ ] 6.3 Create `di/NotificationModule.kt` providing notification components
- [ ] 6.4 Create `di/UseCaseModule.kt` if needed for complex use case dependencies

## 7. Presentation Layer - ViewModels
- [ ] 7.1 Create `presentation/timeline/TimelineViewModel.kt`
- [ ] 7.2 Create `presentation/timeline/TimelineUiState.kt` sealed class
- [ ] 7.3 Create `presentation/input/InputViewModel.kt`
- [ ] 7.4 Create `presentation/input/InputUiState.kt`
- [ ] 7.5 Create `presentation/tag/TagManagementViewModel.kt`
- [ ] 7.6 Create `presentation/tag/TagManagementUiState.kt`
- [ ] 7.7 Implement StateFlow for reactive UI updates

## 8. UI Components - Timeline Screen
- [ ] 8.1 Create `presentation/timeline/TimelineScreen.kt` composable
- [ ] 8.2 Create `presentation/timeline/components/NoteCard.kt`
- [ ] 8.3 Create `presentation/timeline/components/TodoCard.kt`
- [ ] 8.4 Create `presentation/timeline/components/TimelineItem.kt` wrapper
- [ ] 8.5 Implement LazyColumn with infinite scroll
- [ ] 8.6 Create `presentation/timeline/components/FilterBar.kt`
- [ ] 8.7 Create `presentation/timeline/components/SortMenu.kt`
- [ ] 8.8 Implement pull-to-refresh
- [ ] 8.9 Implement swipe-to-delete gesture
- [ ] 8.10 Create empty state composable

## 9. UI Components - Input Interface
- [ ] 9.1 Create `presentation/input/InputBar.kt` composable
- [ ] 9.2 Create `presentation/input/components/TypeToggle.kt`
- [ ] 9.3 Create `presentation/input/components/TagSelector.kt` bottom sheet
- [ ] 9.4 Create `presentation/input/components/TagChip.kt`
- [ ] 9.5 Create `presentation/input/components/ReminderPicker.kt` dialog
- [ ] 9.6 Implement tag autocomplete dropdown
- [ ] 9.7 Create submit button with loading state

## 10. UI Components - Tag Management
- [ ] 10.1 Create `presentation/tag/TagManagementScreen.kt`
- [ ] 10.2 Create `presentation/tag/components/TagListItem.kt`
- [ ] 10.3 Create `presentation/tag/components/ColorPicker.kt` dialog
- [ ] 10.4 Create `presentation/tag/components/TagEditDialog.kt`
- [ ] 10.5 Implement tag deletion confirmation dialog
- [ ] 10.6 Create tag usage count display

## 11. Navigation
- [ ] 11.1 Create `presentation/navigation/NavGraph.kt`
- [ ] 11.2 Define navigation routes as sealed class
- [ ] 11.3 Create `presentation/navigation/AppDrawer.kt` for navigation drawer
- [ ] 11.4 Implement navigation from timeline to tag management
- [ ] 11.5 Handle deep links for notification taps

## 12. Theme and Styling
- [ ] 12.1 Update `ui/theme/Color.kt` with Material 3 color scheme
- [ ] 12.2 Update `ui/theme/Theme.kt` with dynamic color support
- [ ] 12.3 Update `ui/theme/Type.kt` with typography scale
- [ ] 12.4 Create `ui/theme/Shape.kt` for consistent shapes
- [ ] 12.5 Define tag color palette (12+ colors)
- [ ] 12.6 Create custom composable modifiers for common patterns

## 13. Search Functionality
- [ ] 13.1 Add search query parameter to GetTimelineItemsUseCase
- [ ] 13.2 Implement content search in DAO query
- [ ] 13.3 Create `presentation/timeline/components/SearchBar.kt`
- [ ] 13.4 Add search state to TimelineViewModel
- [ ] 13.5 Implement real-time search filtering

## 14. State Persistence
- [ ] 14.1 Create `data/preferences/UserPreferences.kt` using DataStore
- [ ] 14.2 Save and restore timeline sort preference
- [ ] 14.3 Save and restore filter preferences
- [ ] 14.4 Implement ViewModel SavedStateHandle for input preservation
- [ ] 14.5 Handle process death and restoration

## 15. Testing - Unit Tests
- [ ] 15.1 Write tests for NoteRepositoryImpl
- [ ] 15.2 Write tests for TagRepositoryImpl
- [ ] 15.3 Write tests for all use cases
- [ ] 15.4 Write tests for TimelineViewModel
- [ ] 15.5 Write tests for InputViewModel
- [ ] 15.6 Write tests for TagManagementViewModel
- [ ] 15.7 Mock Room database for repository tests

## 16. Testing - UI Tests
- [ ] 16.1 Write UI test for creating a note
- [ ] 16.2 Write UI test for creating a todo with reminder
- [ ] 16.3 Write UI test for completing a todo
- [ ] 16.4 Write UI test for filtering by tag
- [ ] 16.5 Write UI test for tag management flow
- [ ] 16.6 Write UI test for search functionality

## 17. Edge Cases and Error Handling
- [ ] 17.1 Handle database errors with user-friendly messages
- [ ] 17.2 Handle notification permission denial gracefully
- [ ] 17.3 Handle exact alarm permission denial (Android 12+)
- [ ] 17.4 Validate reminder times (no past times)
- [ ] 17.5 Handle empty content submission
- [ ] 17.6 Handle very long content (10,000+ characters)
- [ ] 17.7 Handle special characters in tags
- [ ] 17.8 Handle app restart while notification is pending

## 18. Performance Optimization
- [ ] 18.1 Add database indices for frequently queried columns
- [ ] 18.2 Implement pagination for timeline (50 items per page)
- [ ] 18.3 Optimize LazyColumn key generation
- [ ] 18.4 Profile memory usage with large datasets
- [ ] 18.5 Optimize tag filtering queries
- [ ] 18.6 Add database query logging in debug builds

## 19. Accessibility
- [ ] 19.1 Add content descriptions to all interactive elements
- [ ] 19.2 Ensure minimum touch target sizes (48dp)
- [ ] 19.3 Test with TalkBack screen reader
- [ ] 19.4 Ensure sufficient color contrast ratios
- [ ] 19.5 Support dynamic text sizing
- [ ] 19.6 Add semantic properties to composables

## 20. Polish and Final Touches
- [ ] 20.1 Add haptic feedback for key actions
- [ ] 20.2 Implement smooth animations for item creation/deletion
- [ ] 20.3 Add loading states for all async operations
- [ ] 20.4 Create app icon and launcher resources
- [ ] 20.5 Update app name in strings.xml to "Knot"
- [ ] 20.6 Add ProGuard rules for release builds
- [ ] 20.7 Test on multiple screen sizes and orientations
- [ ] 20.8 Test on Android API 24 (minimum) through 36 (target)
- [ ] 20.9 Create README.md with project overview
- [ ] 20.10 Final code review and cleanup

## Dependencies to Add

```kotlin
// Room
implementation("androidx.room:room-runtime:2.6.1")
implementation("androidx.room:room-ktx:2.6.1")
ksp("androidx.room:room-compiler:2.6.1")

// Hilt
implementation("com.google.dagger:hilt-android:2.50")
ksp("com.google.dagger:hilt-compiler:2.50")
implementation("androidx.hilt:hilt-navigation-compose:1.1.0")

// DataStore
implementation("androidx.datastore:datastore-preferences:1.0.0")

// Lifecycle
implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")
implementation("androidx.lifecycle:lifecycle-runtime-compose:2.7.0")

// Navigation
implementation("androidx.navigation:navigation-compose:2.7.6")

// Testing
testImplementation("junit:junit:4.13.2")
testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.7.3")
testImplementation("app.cash.turbine:turbine:1.0.0")
androidTestImplementation("androidx.test.ext:junit:1.1.5")
androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
```
