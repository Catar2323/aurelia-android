
package com.catar.aurelia.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "memories")
data class Memory(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val category: String,
    val title: String,
    val content: String,
    val updatedAt: Long = System.currentTimeMillis()
)
