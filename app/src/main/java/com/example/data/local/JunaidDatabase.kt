package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        LearnedItemEntity::class,
        QuizResultEntity::class,
        RoutineCompletionEntity::class,
        StarEventEntity::class,
        ParentChecklistItemEntity::class,
        ParentChecklistCheckEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class JunaidDatabase : RoomDatabase() {
    abstract fun progressDao(): ProgressDao

    companion object {
        @Volatile
        private var INSTANCE: JunaidDatabase? = null

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `parent_checklist_items` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        `titleBn` TEXT NOT NULL,
                        `categoryBn` TEXT NOT NULL,
                        `isCustom` INTEGER NOT NULL,
                        `createdAt` INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `parent_checklist_checks` (
                        `itemDateKey` TEXT NOT NULL,
                        `dateKey` TEXT NOT NULL,
                        `itemId` INTEGER NOT NULL,
                        `checkedAt` INTEGER NOT NULL,
                        PRIMARY KEY(`itemDateKey`)
                    )
                    """.trimIndent()
                )
            }
        }

        fun getInstance(context: Context): JunaidDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    JunaidDatabase::class.java,
                    "junaid_mubin_learning.db"
                )
                    .addMigrations(MIGRATION_1_2)
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
