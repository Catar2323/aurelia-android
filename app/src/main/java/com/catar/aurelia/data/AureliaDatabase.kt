
package com.catar.aurelia.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [Memory::class],
    version = 1,
    exportSchema = false
)
abstract class AureliaDatabase : RoomDatabase() {
    abstract fun memoryDao(): MemoryDao
}
