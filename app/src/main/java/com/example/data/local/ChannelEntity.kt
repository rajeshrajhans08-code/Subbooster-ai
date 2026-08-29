package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "saved_channels")
data class SavedChannelEntity(
    @PrimaryKey val handle: String,
    val name: String,
    val category: String,
    val subscribers: Long,
    val totalViews: Long,
    val videoCount: Int,
    val growthScore: Int,
    val lastAuditedTime: Long = System.currentTimeMillis()
)

@Entity(tableName = "favorite_viral_ideas")
data class FavoriteIdeaEntity(
    @PrimaryKey val id: String,
    val title: String,
    val viralScore: Int,
    val estimatedCtr: Float,
    val hookFormula: String,
    val script: String,
    val tagsCommaSeparated: String,
    val thumbnailConcept: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "growth_wallet")
data class GrowthWalletEntity(
    @PrimaryKey val id: Int = 1,
    val boostEnergy: Int = 250,
    val channelsBoostedCount: Int = 0,
    val totalSubsGained: Int = 0,
    val currentActiveMultiplier: Int = 1,
    val activeBoostExpires: Long = 0L
)
