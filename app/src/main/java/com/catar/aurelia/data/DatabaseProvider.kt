
package com.catar.aurelia.data

import android.content.Context
import androidx.room.Room

object DatabaseProvider {

    @Volatile
    private var INSTANCE: AureliaDatabase? = null

    fun getDatabase(context: Context): AureliaDatabase {
        return INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                AureliaDatabase::class.java,
                "aurelia_database"
            ).build()

            INSTANCE = instance
            instance
        }
    }
}
