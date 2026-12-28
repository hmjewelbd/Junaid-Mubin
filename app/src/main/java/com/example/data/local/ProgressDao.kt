package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ProgressDao {

    @Query("SELECT * FROM learned_items")
    fun observeLearnedItems(): Flow<List<LearnedItemEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertLearnedItem(item: LearnedItemEntity): Long

    @Query("DELETE FROM learned_items WHERE itemKey = :key")
    suspend fun deleteLearnedItem(key: String)

    @Query("SELECT * FROM quiz_results ORDER BY playedAt DESC LIMIT 50")
    fun observeQuizResults(): Flow<List<QuizResultEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizResult(result: QuizResultEntity)

    @Query("SELECT * FROM routine_completions WHERE dateKey = :dateKey")
    fun observeRoutineForDate(dateKey: String): Flow<List<RoutineCompletionEntity>>

    @Query("SELECT * FROM routine_completions")
    fun observeAllRoutineCompletions(): Flow<List<RoutineCompletionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRoutineCompletion(completion: RoutineCompletionEntity)

    @Query("DELETE FROM routine_completions WHERE taskDateKey = :taskDateKey")
    suspend fun deleteRoutineCompletion(taskDateKey: String)

    @Query("SELECT * FROM star_events ORDER BY createdAt DESC LIMIT 100")
    fun observeStarEvents(): Flow<List<StarEventEntity>>

    @Query("SELECT COALESCE(SUM(stars), 0) FROM star_events")
    fun observeTotalStars(): Flow<Int>

    @Query("SELECT DISTINCT dateKey FROM star_events ORDER BY dateKey DESC")
    fun observeActiveDates(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStarEvent(event: StarEventEntity)

    // Parent Pocket Checklist
    @Query("SELECT * FROM parent_checklist_items ORDER BY isCustom ASC, id ASC")
    fun observeChecklistItems(): Flow<List<ParentChecklistItemEntity>>

    @Query("SELECT COUNT(*) FROM parent_checklist_items")
    suspend fun countChecklistItems(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChecklistItem(item: ParentChecklistItemEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChecklistItems(items: List<ParentChecklistItemEntity>)

    @Query("DELETE FROM parent_checklist_items WHERE id = :id")
    suspend fun deleteChecklistItem(id: Int)

    @Query("SELECT * FROM parent_checklist_checks WHERE dateKey = :dateKey")
    fun observeChecklistChecksForDate(dateKey: String): Flow<List<ParentChecklistCheckEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChecklistCheck(check: ParentChecklistCheckEntity)

    @Query("DELETE FROM parent_checklist_checks WHERE itemDateKey = :itemDateKey")
    suspend fun deleteChecklistCheck(itemDateKey: String)

    @Query("DELETE FROM learned_items")
    suspend fun clearLearnedItems()

    @Query("DELETE FROM quiz_results")
    suspend fun clearQuizResults()

    @Query("DELETE FROM routine_completions")
    suspend fun clearRoutineCompletions()

    @Query("DELETE FROM star_events")
    suspend fun clearStarEvents()
}
