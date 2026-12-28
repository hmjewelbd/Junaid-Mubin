package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        LearnedItemEntity::class,
        QuizResultEntity::class,
        RoutineCompletionEntity::class,
        StarEventEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class JunaidDatabase : RoomDatabase() {
    abstract fun progressDao(): ProgressDao

    companion object {
        @Volatile
        private var INSTANCE: JunaidDatabase? = null

        fun getInstance(context: Context): JunaidDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    JunaidDatabase::class.java,
                    "junaid_mubin_learning.db"
                ).fallbackToDestructiveMigration(dropAllTables = true).build().also { INSTANCE = it }
            }
        }
    }
}
