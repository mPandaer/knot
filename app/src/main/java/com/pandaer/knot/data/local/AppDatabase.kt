package com.pandaer.knot.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.pandaer.knot.data.local.dao.NoteItemDao
import com.pandaer.knot.data.local.dao.TagDao
import com.pandaer.knot.data.local.entity.NoteItemEntity
import com.pandaer.knot.data.local.entity.TagEntity

/**
 * Room database for the Knot application.
 * Contains note_items and tags tables.
 */
@Database(
    entities = [NoteItemEntity::class, TagEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun noteItemDao(): NoteItemDao

    abstract fun tagDao(): TagDao

    companion object {
        const val DATABASE_NAME = "knot_database"
    }
}
