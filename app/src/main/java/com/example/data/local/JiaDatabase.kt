package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        OfflineResourceEntity::class,
        LocalQuizAttemptEntity::class,
        LocalTpProgressEntity::class,
        AiChatMessageEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class JiaDatabase : RoomDatabase() {
    abstract fun jiaDao(): JiaDao

    companion object {
        @Volatile
        private var INSTANCE: JiaDatabase? = null

        fun getInstance(context: Context): JiaDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    JiaDatabase::class.java,
                    "jia_academy_local.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
