package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface JiaDao {
    // Offline courses & library downloads
    @Query("SELECT * FROM offline_resources ORDER BY savedAtMillis DESC")
    fun observeOfflineResources(): Flow<List<OfflineResourceEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveOfflineResource(entity: OfflineResourceEntity)

    @Query("DELETE FROM offline_resources WHERE id = :id")
    suspend fun removeOfflineResource(id: String)

    // Local quiz attempts + offline sync queue
    @Query("SELECT * FROM local_quiz_attempts WHERE userId = :userId ORDER BY createdAtMillis DESC")
    fun observeLocalQuizAttempts(userId: String): Flow<List<LocalQuizAttemptEntity>>

    @Query("SELECT * FROM local_quiz_attempts WHERE userId = :userId AND syncedToCloud = 0")
    suspend fun getUnsyncedQuizAttempts(userId: String): List<LocalQuizAttemptEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizAttempt(entity: LocalQuizAttemptEntity): Long

    @Query("UPDATE local_quiz_attempts SET syncedToCloud = 1 WHERE localId = :localId")
    suspend fun markQuizAttemptSynced(localId: Long)

    // Local TP progress + offline sync queue
    @Query("SELECT * FROM local_tp_progress WHERE userId = :userId")
    fun observeLocalTpProgress(userId: String): Flow<List<LocalTpProgressEntity>>

    @Query("SELECT * FROM local_tp_progress WHERE userId = :userId AND syncedToCloud = 0")
    suspend fun getUnsyncedTpProgress(userId: String): List<LocalTpProgressEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertTpProgress(entity: LocalTpProgressEntity)

    @Query("UPDATE local_tp_progress SET syncedToCloud = 1 WHERE `key` = :key")
    suspend fun markTpProgressSynced(key: String)

    // JIA AI Chat History
    @Query("SELECT * FROM ai_chat_messages WHERE userId = :userId AND sessionId = :sessionId ORDER BY id ASC")
    fun observeAiMessages(userId: String, sessionId: String): Flow<List<AiChatMessageEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAiMessage(entity: AiChatMessageEntity): Long

    @Query("DELETE FROM ai_chat_messages WHERE userId = :userId AND sessionId = :sessionId")
    suspend fun clearAiSession(userId: String, sessionId: String)
}
