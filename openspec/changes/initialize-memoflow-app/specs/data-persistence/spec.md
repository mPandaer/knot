# Capability: Data Persistence

## ADDED Requirements

### Requirement: Room Database Configuration
The system SHALL use Room database for local data persistence with proper configuration and migration support.

#### Scenario: Database initialization
- **WHEN** the app launches for the first time
- **THEN** Room creates the database file with the correct schema
- **AND** no migration errors occur

#### Scenario: Database access
- **WHEN** any data operation is performed
- **THEN** the database connection is available and thread-safe
- **AND** operations execute on background threads (not main thread)

### Requirement: NoteItem Entity
The system SHALL define a NoteItem entity with all required fields for notes and todos.

#### Scenario: Entity structure
- **WHEN** the entity is created
- **THEN** it contains id (UUID), content (String), type (NOTE/TODO enum), status (ACTIVE/DONE enum), tags (List<String>), createdAt (Long), and remindedAt (Long nullable)
- **AND** id is the primary key
- **AND** all fields have appropriate Room annotations

#### Scenario: Type converters
- **WHEN** complex types (List<String>, UUID, Enum) are stored
- **THEN** Room type converters properly serialize and deserialize them
- **AND** data integrity is maintained across reads and writes

### Requirement: NoteItem DAO
The system SHALL provide a Data Access Object with CRUD operations for NoteItem entities.

#### Scenario: Create operation
- **WHEN** a new NoteItem is inserted
- **THEN** it is stored in the database with a unique id
- **AND** the operation completes successfully

#### Scenario: Read all items
- **WHEN** all items are queried
- **THEN** they are returned in descending order by createdAt (newest first)
- **AND** the result is a Flow for reactive updates

#### Scenario: Read by type
- **WHEN** items are filtered by type (NOTE or TODO)
- **THEN** only items of that type are returned
- **AND** results maintain descending createdAt order

#### Scenario: Read by tag
- **WHEN** items are filtered by a specific tag
- **THEN** only items containing that tag are returned
- **AND** results maintain descending createdAt order

#### Scenario: Update operation
- **WHEN** an existing NoteItem is updated
- **THEN** the changes are persisted to the database
- **AND** the createdAt timestamp remains unchanged

#### Scenario: Delete operation
- **WHEN** a NoteItem is deleted
- **THEN** it is removed from the database permanently
- **AND** no orphaned data remains

### Requirement: Repository Pattern
The system SHALL implement repository classes to abstract data access logic from business logic.

#### Scenario: Repository initialization
- **WHEN** a repository is created
- **THEN** it receives the DAO via dependency injection
- **AND** provides clean domain-layer interfaces

#### Scenario: Data flow exposure
- **WHEN** data changes in the database
- **THEN** repositories expose Kotlin Flow streams
- **AND** UI observers receive automatic updates

### Requirement: Database Transaction Support
The system SHALL support atomic transactions for operations affecting multiple records.

#### Scenario: Batch operations
- **WHEN** multiple items are inserted or updated together
- **THEN** all operations succeed or all fail atomically
- **AND** database consistency is guaranteed

### Requirement: Tag Storage
The system SHALL store tags as a normalized list within each NoteItem entity.

#### Scenario: Multiple tags per item
- **WHEN** an item has multiple tags
- **THEN** all tags are stored as a JSON array in a single column
- **AND** tags can be queried efficiently for filtering

#### Scenario: Tag extraction
- **WHEN** all unique tags are needed
- **THEN** the system can extract and deduplicate tags from all items
- **AND** return them sorted alphabetically
