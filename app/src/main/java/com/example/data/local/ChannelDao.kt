package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ChannelDao {
    @Query("SELECT * FROM saved_channels ORDER BY lastAuditedTime DESC")
    fun getAllSavedChannels(): Flow<List<SavedChannelEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChannel(channel: SavedChannelEntity)

    @Query("DELETE FROM saved_channels WHERE handle = :handle")
    suspend fun deleteChannel(handle: String)

    @Query("SELECT * FROM favorite_viral_ideas ORDER BY timestamp DESC")
    fun getFavoriteIdeas(): Flow<List<FavoriteIdeaEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavoriteIdea(idea: FavoriteIdeaEntity)

    @Query("DELETE FROM favorite_viral_ideas WHERE id = :id")
    suspend fun deleteFavoriteIdea(id: String)

    @Query("SELECT * FROM growth_wallet WHERE id = 1")
    fun getWallet(): Flow<GrowthWalletEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun updateWallet(wallet: GrowthWalletEntity)
}
