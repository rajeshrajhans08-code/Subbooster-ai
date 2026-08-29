package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.Group
import androidx.compose.material.icons.outlined.Speed
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.ChannelHeaderCard
import com.example.ui.components.EditChannelDialog
import com.example.ui.theme.HDBackground
import com.example.ui.theme.HDCardBorder
import com.example.ui.theme.HDLiveRed
import com.example.ui.theme.HDOnPrimaryContainer
import com.example.ui.theme.HDOutline
import com.example.ui.theme.HDPrimary
import com.example.ui.theme.HDPrimaryContainer
import com.example.ui.theme.HDSecondaryContainer
import com.example.ui.theme.HDSurface
import com.example.ui.theme.HDTextMuted
import com.example.ui.theme.HDTextPrimary
import com.example.ui.theme.HDTextSecondary
import com.example.ui.viewmodel.SubBoostViewModel

enum class NavigationTab(
    val title: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    AUDIT("Audit & SEO", Icons.Filled.Speed, Icons.Outlined.Speed),
    VIRAL("Viral Studio", Icons.Filled.AutoAwesome, Icons.Outlined.AutoAwesome),
    COMMUNITY("Community", Icons.Filled.RocketLaunch, Icons.Outlined.Group),
    MILESTONES("Milestones", Icons.Filled.EmojiEvents, Icons.Outlined.EmojiEvents)
}

@Composable
fun MainScreen(
    viewModel: SubBoostViewModel,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableStateOf(NavigationTab.AUDIT) }
    var showEditDialog by remember { mutableStateOf(false) }

    val currentChannel by viewModel.currentChannel.collectAsState()
    val auditResult by viewModel.auditResult.collectAsState()
    val isAuditing by viewModel.isAuditing.collectAsState()
    val viralConcepts by viewModel.viralConcepts.collectAsState()
    val isGeneratingViral by viewModel.isGeneratingViral.collectAsState()
    val aiCustomPlan by viewModel.aiCustomPlan.collectAsState()
    val isGeneratingPlan by viewModel.isGeneratingPlan.collectAsState()
    val communityChannels by viewModel.communityChannels.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val boostEnergy by viewModel.boostEnergy.collectAsState()
    val activeCampaign by viewModel.activeCampaign.collectAsState()
    val milestones by viewModel.milestones.collectAsState()
    val growthTasks by viewModel.growthTasks.collectAsState()
    val celebrationEvent by viewModel.celebrationEvent.collectAsState()

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .background(HDBackground),
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .background(HDBackground)
                    .padding(horizontal = 16.dp, vertical = 10.dp)
            ) {
                // App Bar Brand & Energy Points
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(HDPrimary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.PlayCircle,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "SubBoost",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Black,
                                        color = HDTextPrimary
                                    )
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = HDPrimaryContainer
                                ) {
                                    Text(
                                        text = "AI",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.ExtraBold,
                                            color = HDOnPrimaryContainer
                                        ),
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                            Text(
                                text = "Channel Growth Accelerator",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = HDTextSecondary,
                                    fontWeight = FontWeight.Medium
                                )
                            )
                        }
                    }

                    // Energy Wallet Pill
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = HDPrimaryContainer,
                        border = androidx.compose.foundation.BorderStroke(1.dp, HDSecondaryContainer),
                        modifier = Modifier
                            .clickable { selectedTab = NavigationTab.COMMUNITY }
                            .testTag("energy_wallet_badge")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Bolt,
                                contentDescription = null,
                                tint = HDOnPrimaryContainer,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "$boostEnergy",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    color = HDOnPrimaryContainer
                                )
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Energy",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.SemiBold,
                                    color = HDTextSecondary
                                )
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Sticky Channel Overview Header Card
                ChannelHeaderCard(
                    channel = currentChannel,
                    activeCampaign = activeCampaign,
                    boostEnergy = boostEnergy,
                    onEditChannelClick = { showEditDialog = true }
                )
            }
        },
        bottomBar = {
            NavigationBar(
                containerColor = HDSurface,
                tonalElevation = 4.dp,
                modifier = Modifier
                    .navigationBarsPadding()
                    .testTag("main_bottom_nav")
            ) {
                NavigationTab.values().forEach { tab ->
                    val isSelected = selectedTab == tab
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = { selectedTab = tab },
                        icon = {
                            Icon(
                                imageVector = if (isSelected) tab.selectedIcon else tab.unselectedIcon,
                                contentDescription = tab.title,
                                tint = if (isSelected) HDPrimary else HDTextSecondary
                            )
                        },
                        label = {
                            Text(
                                text = tab.title,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isSelected) HDPrimary else HDTextSecondary
                                )
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = HDPrimaryContainer,
                            selectedIconColor = HDPrimary,
                            unselectedIconColor = HDTextSecondary,
                            selectedTextColor = HDPrimary,
                            unselectedTextColor = HDTextSecondary
                        ),
                        modifier = Modifier.testTag("nav_tab_${tab.name.lowercase()}")
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(HDBackground)
        ) {
            when (selectedTab) {
                NavigationTab.AUDIT -> {
                    AuditScreen(
                        currentChannel = currentChannel,
                        auditResult = auditResult,
                        isAuditing = isAuditing,
                        onRunAudit = {
                            viewModel.runChannelAudit(
                                currentChannel.handle,
                                currentChannel.name,
                                currentChannel.category
                            )
                        }
                    )
                }
                NavigationTab.VIRAL -> {
                    ViralStudioScreen(
                        viralConcepts = viralConcepts,
                        isGeneratingViral = isGeneratingViral,
                        aiCustomPlan = aiCustomPlan,
                        isGeneratingPlan = isGeneratingPlan,
                        onGenerateViral = { topic, cat ->
                            viewModel.generateViralIdeas(topic, cat)
                        },
                        onGenerateAiPlan = {
                            viewModel.generateAiGrowthBlueprint()
                        },
                        onSaveFavorite = { concept ->
                            viewModel.saveFavoriteIdea(concept)
                        }
                    )
                }
                NavigationTab.COMMUNITY -> {
                    CommunityExchangeScreen(
                        communityChannels = communityChannels,
                        selectedCategory = selectedCategory,
                        boostEnergy = boostEnergy,
                        isBoostActive = currentChannel.isBoostActive,
                        onCategorySelected = { cat -> viewModel.setSelectedCategory(cat) },
                        onSupportCreator = { id -> viewModel.supportCreator(id) },
                        onLaunchBoost = { mult, cost, target ->
                            viewModel.launchInstantBoostCampaign(mult, cost, target)
                        }
                    )
                }
                NavigationTab.MILESTONES -> {
                    GrowthMilestonesScreen(
                        currentChannel = currentChannel,
                        milestones = milestones,
                        tasks = growthTasks,
                        onCompleteTask = { id -> viewModel.completeTask(id) }
                    )
                }
            }

            // Celebration Toast / Banner Popup
            AnimatedVisibility(
                visible = celebrationEvent != null,
                enter = slideInVertically(initialOffsetY = { -it }) + fadeIn(),
                exit = slideOutVertically(targetOffsetY = { -it }) + fadeOut(),
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(16.dp)
            ) {
                celebrationEvent?.let { message ->
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = HDPrimaryContainer),
                        border = androidx.compose.foundation.BorderStroke(1.dp, HDPrimary),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = message,
                                style = MaterialTheme.typography.bodySmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = HDOnPrimaryContainer
                                ),
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(
                                onClick = { viewModel.dismissCelebration() },
                                modifier = Modifier.size(28.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Dismiss",
                                    tint = HDOnPrimaryContainer,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        if (showEditDialog) {
            EditChannelDialog(
                initialProfile = currentChannel,
                onDismiss = { showEditDialog = false },
                onSave = { name, handle, category, subs, views, vids ->
                    viewModel.setChannelInfo(name, handle, category, subs, views, vids)
                    showEditDialog = false
                }
            )
        }
    }
}
