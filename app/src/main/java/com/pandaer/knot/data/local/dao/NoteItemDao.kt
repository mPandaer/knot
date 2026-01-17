package com.pandaer.knot.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.pandaer.knot.data.local.entity.NoteItemEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for NoteItem operations.
 * Provides CRUD operations and various queries for timeline display.
 */
@Dao
interface NoteItemDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: NoteItemEntity)

    @Update
    suspend fun update(item: NoteItemEntity)

    @Delete
    suspend fun delete(item: NoteItemEntity)

    @Query("DELETE FROM note_items WHERE id = :id")
    suspend fun deleteById(id: String)

    @Query("SELECT * FROM note_items WHERE id = :id")
    suspend fun getById(id: String): NoteItemEntity?

    @Query("SELECT * FROM note_items ORDER BY createdAt DESC")
    fun getAllFlow(): Flow<List<NoteItemEntity>>

    @Query("SELECT * FROM note_items ORDER BY createdAt DESC LIMIT :limit OFFSET :offset")
    suspend fun getItemsPaginated(limit: Int, offset: Int): List<NoteItemEntity>

    @Query("SELECT * FROM note_items WHERE type = :type ORDER BY createdAt DESC")
    fun getByTypeFlow(type: String): Flow<List<NoteItemEntity>>

    @Query("SELECT * FROM note_items WHERE status = :status ORDER BY createdAt DESC")
    fun getByStatusFlow(status: String): Flow<List<NoteItemEntity>>

    @Query("SELECT * FROM note_items WHERE type = :type AND status = :status ORDER BY createdAt DESC")
    fun getByTypeAndStatusFlow(type: String, status: String): Flow<List<NoteItemEntity>>

    @Query("SELECT * FROM note_items WHERE tags LIKE '%' || :tag || '%' ORDER BY createdAt DESC")
    fun getByTagFlow(tag: String): Flow<List<NoteItemEntity>>

    @Query("SELECT * FROM note_items WHERE content LIKE '%' || :query || '%' OR tags LIKE '%' || :query || '%' ORDER BY createdAt DESC")
    fun searchFlow(query: String): Flow<List<NoteItemEntity>>

    @Query("SELECT COUNT(*) FROM note_items")
    suspend fun getCount(): Int

    @Query("SELECT COUNT(*) FROM note_items WHERE type = 'TODO' AND status = 'ACTIVE'")
    suspend fun getActiveTodoCount(): Int
}
