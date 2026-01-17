package com.pandaer.knot.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.pandaer.knot.data.local.entity.TagEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for Tag operations.
 * Provides CRUD operations and queries for tag management.
 */
@Dao
interface TagDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(tag: TagEntity)

    @Update
    suspend fun update(tag: TagEntity)

    @Delete
    suspend fun delete(tag: TagEntity)

    @Query("DELETE FROM tags WHERE name = :name")
    suspend fun deleteByName(name: String)

    @Query("SELECT * FROM tags WHERE name = :name")
    suspend fun getByName(name: String): TagEntity?

    @Query("SELECT * FROM tags ORDER BY lastUsedAt DESC")
    fun getAllFlow(): Flow<List<TagEntity>>

    @Query("SELECT * FROM tags ORDER BY usageCount DESC")
    fun getAllByUsageFlow(): Flow<List<TagEntity>>

    @Query("SELECT * FROM tags WHERE name LIKE :query || '%' ORDER BY usageCount DESC LIMIT :limit")
    suspend fun searchByPrefix(query: String, limit: Int = 10): List<TagEntity>

    @Query("UPDATE tags SET usageCount = usageCount + 1, lastUsedAt = :timestamp WHERE name = :name")
    suspend fun incrementUsageCount(name: String, timestamp: Long)

    @Query("UPDATE tags SET usageCount = usageCount - 1 WHERE name = :name AND usageCount > 0")
    suspend fun decrementUsageCount(name: String)

    @Query("UPDATE tags SET color = :color WHERE name = :name")
    suspend fun updateColor(name: String, color: String)

    @Query("SELECT COUNT(*) FROM tags")
    suspend fun getCount(): Int
}
