package com.example.ui.screens

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.TaskAlt
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.ChannelProfile
import com.example.model.GrowthMilestone
import com.example.model.GrowthTask
import com.example.ui.theme.HDCardBorder
import com.example.ui.theme.HDDarkText
import com.example.ui.theme.HDEmerald
import com.example.ui.theme.HDEmeraldContainer
import com.example.ui.theme.HDEmeraldText
import com.example.ui.theme.HDGold
import com.example.ui.theme.HDGoldContainer
import com.example.ui.theme.HDLavenderCard
import com.example.ui.theme.HDNeutralCard
import com.example.ui.theme.HDOnPrimaryContainer
import com.example.ui.theme.HDOutline
import com.example.ui.theme.HDPrimary
import com.example.ui.theme.HDPrimaryContainer
import com.example.ui.theme.HDSecondaryContainer
import com.example.ui.theme.HDSurface
import com.example.ui.theme.HDTextMuted
import com.example.ui.theme.HDTextPrimary
import com.example.ui.theme.HDTextSecondary
import java.text.NumberFormat
import java.util.Locale

@Composable
fun GrowthMilestonesScreen(
    currentChannel: ChannelProfile,
    milestones: List<GrowthMilestone>,
    tasks: List<GrowthTask>,
    onCompleteTask: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val formatter = NumberFormat.getNumberInstance(Locale.US)
    val monetizationTarget = 1000L
    val monetizationProgress = (currentChannel.subscribers.toFloat() / monetizationTarget.toFloat()).coerceIn(0f, 1f)
    val subsNeeded = (monetizationTarget - currentChannel.subscribers).coerceAtLeast(0)

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(4.dp))
            // Hero Banner Image
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("milestone_hero_card"),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = HDSurface),
                border = androidx.compose.foundation.BorderStroke(1.dp, HDCardBorder)
            ) {
                Column {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(130.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_growth_hero),
                            contentDescription = "Growth Hero Banner",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(Color.Transparent, Color(0xAA000000))
                                    )
                                )
                        )
                        Row(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.EmojiEvents,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Subscriber Roadmaps & Perks",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            )
                        }
                    }
                }
            }
        }

        // Monetization Milestone (1K Subs Target)
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = HDLavenderCard),
                border = androidx.compose.foundation.BorderStroke(1.dp, HDSecondaryContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(42.dp)
                                    .clip(CircleShape)
                                    .background(HDPrimaryContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.MonetizationOn,
                                    contentDescription = null,
                                    tint = HDOnPrimaryContainer,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "1,000 Subs Partner Goal",
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = HDDarkText
                                    )
                                )
                                Text(
                                    text = if (subsNeeded > 0) "$subsNeeded subscribers remaining" else "🎉 Monetization unlocked!",
                                    style = MaterialTheme.typography.labelSmall.copy(color = HDTextSecondary)
                                )
                            }
                        }

                        Text(
                            text = "${(monetizationProgress * 100).toInt()}%",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                color = HDPrimary
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    LinearProgressIndicator(
                        progress = { monetizationProgress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = HDPrimary,
                        trackColor = HDSecondaryContainer.copy(alpha = 0.5f)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Current: ${formatter.format(currentChannel.subscribers)} subs",
                            style = MaterialTheme.typography.labelSmall.copy(color = HDTextSecondary)
                        )
                        Text(
                            text = "Target: 1,000 subs",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = HDTextPrimary
                            )
                        )
                    }
                }
            }
        }

        // Daily Growth Missions Header
        item {
            Text(
                text = "Daily Creator Growth Tasks",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = HDTextPrimary
                )
            )
        }

        // Tasks List
        items(tasks) { task ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("task_item_${task.id}"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = HDSurface),
                border = androidx.compose.foundation.BorderStroke(1.dp, HDCardBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(
                                    if (task.isCompleted) HDEmeraldContainer
                                    else HDPrimaryContainer
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (task.isCompleted) Icons.Default.Check else Icons.Default.Star,
                                contentDescription = null,
                                tint = if (task.isCompleted) HDEmeraldText else HDOnPrimaryContainer,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column {
                            Text(
                                text = task.title,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = HDTextPrimary
                                )
                            )
                            Text(
                                text = task.description,
                                style = MaterialTheme.typography.labelSmall.copy(color = HDTextSecondary)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Button(
                        onClick = { onCompleteTask(task.id) },
                        enabled = !task.isCompleted,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = HDPrimary,
                            contentColor = Color.White,
                            disabledContainerColor = HDSecondaryContainer.copy(alpha = 0.5f)
                        ),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.testTag("claim_task_${task.id}")
                    ) {
                        if (task.isCompleted) {
                            Text(
                                text = "Claimed",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = HDTextMuted
                                )
                            )
                        } else {
                            Text(
                                text = "+${task.rewardCoins} ⚡",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White
                                )
                            )
                        }
                    }
                }
            }
        }

        // All Milestones Path
        item {
            Text(
                text = "Milestone Trajectory & Unlocks",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = HDTextPrimary
                )
            )
        }

        items(milestones) { milestone ->
            val isPassed = currentChannel.subscribers >= milestone.targetSubs
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = HDSurface),
                border = androidx.compose.foundation.BorderStroke(
                    1.dp,
                    if (isPassed) HDEmerald.copy(alpha = 0.5f) else HDCardBorder
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(
                                if (isPassed) HDEmeraldContainer
                                else HDSecondaryContainer.copy(alpha = 0.5f)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isPassed) Icons.Default.CheckCircle else Icons.Default.EmojiEvents,
                            contentDescription = null,
                            tint = if (isPassed) HDEmeraldText else HDTextMuted,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = milestone.title,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = HDTextPrimary
                            )
                        )
                        Text(
                            text = "Reward: ${milestone.rewardPerk}",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = if (isPassed) HDEmeraldText else HDTextSecondary
                            )
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = if (isPassed) HDEmeraldContainer else HDSecondaryContainer.copy(alpha = 0.5f)
                    ) {
                        Text(
                            text = if (isPassed) "UNLOCKED" else "${formatter.format(milestone.targetSubs)} Subs",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = if (isPassed) HDEmeraldText else HDTextMuted
                            ),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

