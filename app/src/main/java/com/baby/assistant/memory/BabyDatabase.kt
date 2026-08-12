package com.baby.assistant.memory

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Entity
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Entity(tableName = "memories")
data class MemoryEntity(
    @androidx.room.PrimaryKey val id: String,
    val content: String,
    val category: String,
    val createdAt: Long
)

@Dao
interface MemoryDao {
    @Insert suspend fun insert(memory: MemoryEntity)
    @Query("SELECT * FROM memories ORDER BY createdAt DESC LIMIT 50")
    suspend fun recent(): List<MemoryEntity>
}

@Database(entities = [MemoryEntity::class], version = 1, exportSchema = false)
abstract class BabyDatabase : RoomDatabase() {
    abstract fun memoryDao(): MemoryDao
    companion object {
        @Volatile private var INSTANCE: BabyDatabase? = null
        fun get(context: Context): BabyDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    BabyDatabase::class.java,
                    "baby.db"
                ).build().also { INSTANCE = it }
            }
    }
}
