
package com.catar.aurelia.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MemoryDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun save(memory: Memory)

    @Query("SELECT * FROM memories ORDER BY updatedAt DESC")
    fun getAll(): Flow<List<Memory>>

    @Query("SELECT * FROM memories WHERE category = :category")
    fun getByCategory(category: String): Flow<List<Memory>>

    @Query("DELETE FROM memories WHERE id = :id")
    suspend fun delete(id: Int)
}
