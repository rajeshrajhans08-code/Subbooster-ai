package com.example.model

enum class ChannelCategory(val displayName: String, val iconEmoji: String) {
    ALL("All Niches", "🔥"),
    GAMING("Gaming", "🎮"),
    TECH("Tech & AI", "💻"),
    SHORTS("Shorts & Reels", "⚡"),
    ENTERTAINMENT("Comedy & Skits", "🎭"),
    EDUCATION("How-To & Guides", "📚"),
    VLOGS("Vlogs & Lifestyle", "✈️"),
    FINANCE("Finance & Crypto", "💰"),
    MUSIC("Music & Beats", "🎵"),
    FITNESS("Fitness & Health", "💪")
}

data class ChannelProfile(
    val id: String,
    val name: String,
    val handle: String,
    val category: ChannelCategory,
    val subscribers: Long,
    val totalViews: Long,
    val videoCount: Int,
    val growthScore: Int, // 0 - 100
    val bannerText: String = "",
    val avatarInitials: String = "",
    val avatarBgColor: Long = 0xFFFF0033,
    val isBoostActive: Boolean = false,
    val boostExpiresMinutes: Int = 0
)

data class AuditMetric(
    val name: String,
    val score: Int, // 0 - 100
    val status: String,
    val tip: String
)

data class ChannelAudit(
    val channelHandle: String,
    val channelName: String,
    val overallScore: Int,
    val potentialSubscribersMonth: Int,
    val metrics: List<AuditMetric>,
    val instantFixes: List<String>,
    val highTrafficKeywords: List<String>,
    val recommendedShortsHooks: List<String>
)

data class ViralVideoConcept(
    val id: String,
    val title: String,
    val viralScore: Int, // 0 - 100
    val estimatedCtr: Float, // e.g. 14.8%
    val hookFormula: String,
    val first3SecondsScript: String,
    val descriptionCta: String,
    val tags: List<String>,
    val thumbnailConcept: String,
    val isFavorite: Boolean = false
)

data class CreatorCommunityChannel(
    val id: String,
    val name: String,
    val handle: String,
    val category: ChannelCategory,
    val subscriberCount: Long,
    val videoCount: Int,
    val verified: Boolean = false,
    val isPromoted: Boolean = false,
    val recentUploadTitle: String,
    val earnedCoins: Int = 20,
    val isSubscribedByMe: Boolean = false
)

data class GrowthMilestone(
    val id: String,
    val title: String,
    val targetSubs: Long,
    val rewardCoins: Int,
    val rewardPerk: String,
    val isReached: Boolean = false,
    val iconName: String = "trophy"
)

data class BoostCampaign(
    val channelHandle: String,
    val channelName: String,
    val targetSubsAdded: Int,
    val currentSubsDelivered: Int,
    val multiplier: String,
    val isActive: Boolean,
    val remainingSeconds: Int
)

data class GrowthTask(
    val id: String,
    val title: String,
    val rewardCoins: Int,
    val description: String,
    val isCompleted: Boolean = false
)
