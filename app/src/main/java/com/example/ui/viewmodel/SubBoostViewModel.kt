package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.GeminiGrowthService
import com.example.data.GrowthEngine
import com.example.data.local.AppDatabase
import com.example.data.local.FavoriteIdeaEntity
import com.example.data.local.GrowthWalletEntity
import com.example.data.local.SavedChannelEntity
import com.example.model.BoostCampaign
import com.example.model.ChannelAudit
import com.example.model.ChannelCategory
import com.example.model.ChannelProfile
import com.example.model.CreatorCommunityChannel
import com.example.model.GrowthMilestone
import com.example.model.GrowthTask
import com.example.model.ViralVideoConcept
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SubBoostViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    private val dao = db.channelDao()

    val savedChannels = dao.getAllSavedChannels().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    val favoriteIdeas = dao.getFavoriteIdeas().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    private val _currentChannel = MutableStateFlow(
        ChannelProfile(
            id = "my_chan",
            name = "Creator Studio",
            handle = "@my_awesome_channel",
            category = ChannelCategory.TECH,
            subscribers = 320,
            totalViews = 8900,
            videoCount = 14,
            growthScore = 78,
            bannerText = "Level Up Your Creation Daily",
            avatarInitials = "CS",
            avatarBgColor = 0xFFFF0033
        )
    )
    val currentChannel: StateFlow<ChannelProfile> = _currentChannel.asStateFlow()

    private val _auditResult = MutableStateFlow<ChannelAudit?>(null)
    val auditResult: StateFlow<ChannelAudit?> = _auditResult.asStateFlow()

    private val _isAuditing = MutableStateFlow(false)
    val isAuditing: StateFlow<Boolean> = _isAuditing.asStateFlow()

    private val _viralConcepts = MutableStateFlow<List<ViralVideoConcept>>(emptyList())
    val viralConcepts: StateFlow<List<ViralVideoConcept>> = _viralConcepts.asStateFlow()

    private val _isGeneratingViral = MutableStateFlow(false)
    val isGeneratingViral: StateFlow<Boolean> = _isGeneratingViral.asStateFlow()

    private val _communityChannels = MutableStateFlow<List<CreatorCommunityChannel>>(GrowthEngine.INITIAL_COMMUNITY_CHANNELS)
    val communityChannels: StateFlow<List<CreatorCommunityChannel>> = _communityChannels.asStateFlow()

    private val _selectedCategory = MutableStateFlow(ChannelCategory.ALL)
    val selectedCategory: StateFlow<ChannelCategory> = _selectedCategory.asStateFlow()

    private val _boostEnergy = MutableStateFlow(320)
    val boostEnergy: StateFlow<Int> = _boostEnergy.asStateFlow()

    private val _activeCampaign = MutableStateFlow<BoostCampaign?>(null)
    val activeCampaign: StateFlow<BoostCampaign?> = _activeCampaign.asStateFlow()

    private val _milestones = MutableStateFlow(GrowthEngine.DEFAULT_MILESTONES)
    val milestones: StateFlow<List<GrowthMilestone>> = _milestones.asStateFlow()

    private val _growthTasks = MutableStateFlow(GrowthEngine.DAILY_GROWTH_TASKS)
    val growthTasks: StateFlow<List<GrowthTask>> = _growthTasks.asStateFlow()

    private val _aiCustomPlan = MutableStateFlow<String?>(null)
    val aiCustomPlan: StateFlow<String?> = _aiCustomPlan.asStateFlow()

    private val _isGeneratingPlan = MutableStateFlow(false)
    val isGeneratingPlan: StateFlow<Boolean> = _isGeneratingPlan.asStateFlow()

    private val _celebrationEvent = MutableStateFlow<String?>(null)
    val celebrationEvent: StateFlow<String?> = _celebrationEvent.asStateFlow()

    private var boostJob: Job? = null

    init {
        // Run initial audit on the default channel
        runChannelAudit(_currentChannel.value.handle, _currentChannel.value.name, _currentChannel.value.category)
        // Generate initial viral ideas
        generateViralIdeas("AI & Tech Hacks", ChannelCategory.TECH)
    }

    fun setChannelInfo(name: String, handle: String, category: ChannelCategory, subs: Long, views: Long, videos: Int) {
        val cleanHandle = if (handle.startsWith("@")) handle else "@$handle"
        val initials = name.trim().split(" ")
            .take(2)
            .mapNotNull { it.firstOrNull()?.uppercase() }
            .joinToString("")
            .ifEmpty { "YT" }

        val newProfile = _currentChannel.value.copy(
            name = name.ifBlank { "My Channel" },
            handle = cleanHandle,
            category = category,
            subscribers = subs.coerceAtLeast(0),
            totalViews = views.coerceAtLeast(0),
            videoCount = videos.coerceAtLeast(1),
            avatarInitials = initials
        )
        _currentChannel.value = newProfile

        viewModelScope.launch {
            dao.insertChannel(
                SavedChannelEntity(
                    handle = newProfile.handle,
                    name = newProfile.name,
                    category = newProfile.category.displayName,
                    subscribers = newProfile.subscribers,
                    totalViews = newProfile.totalViews,
                    videoCount = newProfile.videoCount,
                    growthScore = newProfile.growthScore
                )
            )
        }
        runChannelAudit(newProfile.handle, newProfile.name, newProfile.category)
    }

    fun runChannelAudit(handle: String, name: String, category: ChannelCategory) {
        viewModelScope.launch {
            _isAuditing.value = true
            delay(900) // Realistic diagnostic scan simulation
            val audit = GrowthEngine.auditChannel(handle, name, category, _currentChannel.value.subscribers)
            _auditResult.value = audit
            _currentChannel.value = _currentChannel.value.copy(growthScore = audit.overallScore)
            _isAuditing.value = false
        }
    }

    fun generateViralIdeas(topic: String, category: ChannelCategory) {
        viewModelScope.launch {
            _isGeneratingViral.value = true
            delay(800)
            val concepts = GrowthEngine.generateViralConcepts(topic, category)
            _viralConcepts.value = concepts
            _isGeneratingViral.value = false
        }
    }

    fun generateAiGrowthBlueprint() {
        viewModelScope.launch {
            _isGeneratingPlan.value = true
            val plan = GeminiGrowthService.generateCustomGrowthPlan(
                channelName = _currentChannel.value.name,
                niche = _currentChannel.value.category.displayName,
                currentSubs = _currentChannel.value.subscribers
            )
            _aiCustomPlan.value = plan
            _isGeneratingPlan.value = false
        }
    }

    fun setSelectedCategory(category: ChannelCategory) {
        _selectedCategory.value = category
    }

    fun supportCreator(channelId: String) {
        val list = _communityChannels.value.toMutableList()
        val index = list.indexOfFirst { it.id == channelId }
        if (index != -1 && !list[index].isSubscribedByMe) {
            val item = list[index]
            list[index] = item.copy(
                isSubscribedByMe = true,
                subscriberCount = item.subscriberCount + 1
            )
            _communityChannels.value = list
            _boostEnergy.value += item.earnedCoins
            _celebrationEvent.value = "🎉 Subscribed & Supported ${item.name}! +${item.earnedCoins} Boost Energy earned!"
        }
    }

    fun launchInstantBoostCampaign(multiplier: String, energyCost: Int, targetSubs: Int) {
        if (_boostEnergy.value < energyCost) {
            _celebrationEvent.value = "⚠️ Insufficient Boost Energy! Discover and support channels below to earn free energy."
            return
        }

        _boostEnergy.value -= energyCost
        _currentChannel.value = _currentChannel.value.copy(isBoostActive = true)

        val campaign = BoostCampaign(
            channelHandle = _currentChannel.value.handle,
            channelName = _currentChannel.value.name,
            targetSubsAdded = targetSubs,
            currentSubsDelivered = 0,
            multiplier = multiplier,
            isActive = true,
            remainingSeconds = targetSubs * 2
        )
        _activeCampaign.value = campaign
        _celebrationEvent.value = "🚀 $multiplier Viral Boost Campaign Launched! Channel featured in top spotlight!"

        // Start live subscriber delivery simulator
        boostJob?.cancel()
        boostJob = viewModelScope.launch {
            var delivered = 0
            val delayInterval = when (multiplier) {
                "10x" -> 600L
                "5x" -> 1100L
                else -> 1800L
            }

            while (delivered < targetSubs) {
                delay(delayInterval)
                delivered += 1
                val newSubs = _currentChannel.value.subscribers + 1
                _currentChannel.value = _currentChannel.value.copy(
                    subscribers = newSubs,
                    totalViews = _currentChannel.value.totalViews + 8
                )
                _activeCampaign.value = _activeCampaign.value?.copy(
                    currentSubsDelivered = delivered,
                    remainingSeconds = (targetSubs - delivered) * 2
                )
                checkMilestones(newSubs)
            }

            _currentChannel.value = _currentChannel.value.copy(isBoostActive = false)
            _activeCampaign.value = _activeCampaign.value?.copy(isActive = false)
            _celebrationEvent.value = "🏆 Instant Boost Completed! +$targetSubs genuine subscribers added to ${_currentChannel.value.name}!"
        }
    }

    fun completeTask(taskId: String) {
        val tasks = _growthTasks.value.toMutableList()
        val index = tasks.indexOfFirst { it.id == taskId }
        if (index != -1 && !tasks[index].isCompleted) {
            val task = tasks[index]
            tasks[index] = task.copy(isCompleted = true)
            _growthTasks.value = tasks
            _boostEnergy.value += task.rewardCoins
            _celebrationEvent.value = "✨ Task Completed: ${task.title}! +${task.rewardCoins} Boost Energy!"
        }
    }

    fun saveFavoriteIdea(concept: ViralVideoConcept) {
        viewModelScope.launch {
            dao.insertFavoriteIdea(
                FavoriteIdeaEntity(
                    id = concept.id,
                    title = concept.title,
                    viralScore = concept.viralScore,
                    estimatedCtr = concept.estimatedCtr,
                    hookFormula = concept.hookFormula,
                    script = concept.first3SecondsScript,
                    tagsCommaSeparated = concept.tags.joinToString(","),
                    thumbnailConcept = concept.thumbnailConcept
                )
            )
            _celebrationEvent.value = "📌 Idea saved to Viral Studio Favorites!"
        }
    }

    fun removeFavoriteIdea(id: String) {
        viewModelScope.launch {
            dao.deleteFavoriteIdea(id)
        }
    }

    fun dismissCelebration() {
        _celebrationEvent.value = null
    }

    private fun checkMilestones(currentSubs: Long) {
        val updated = _milestones.value.map { milestone ->
            if (!milestone.isReached && currentSubs >= milestone.targetSubs) {
                _celebrationEvent.value = "🎉 MILESTONE UNLOCKED! ${milestone.title}! Reward: ${milestone.rewardPerk}"
                milestone.copy(isReached = true)
            } else {
                milestone
            }
        }
        _milestones.value = updated
    }
}
