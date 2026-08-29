package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.BoostCampaign
import com.example.model.ChannelProfile
import com.example.ui.theme.HDCardBorder
import com.example.ui.theme.HDDarkText
import com.example.ui.theme.HDEmerald
import com.example.ui.theme.HDEmeraldContainer
import com.example.ui.theme.HDEmeraldText
import com.example.ui.theme.HDGold
import com.example.ui.theme.HDGoldContainer
import com.example.ui.theme.HDLavenderCard
import com.example.ui.theme.HDLiveRed
import com.example.ui.theme.HDOnPrimaryContainer
import com.example.ui.theme.HDPrimary
import com.example.ui.theme.HDPrimaryContainer
import com.example.ui.theme.HDPrimaryLight
import com.example.ui.theme.HDSecondaryContainer
import com.example.ui.theme.HDSurface
import com.example.ui.theme.HDTextMuted
import com.example.ui.theme.HDTextPrimary
import com.example.ui.theme.HDTextSecondary
import java.text.NumberFormat
import java.util.Locale

@Composable
fun ChannelHeaderCard(
    channel: ChannelProfile,
    activeCampaign: BoostCampaign?,
    boostEnergy: Int,
    onEditChannelClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val formatter = NumberFormat.getNumberInstance(Locale.US)
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1.0f,
        targetValue = 1.06f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("channel_header_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = HDSurface),
        border = androidx.compose.foundation.BorderStroke(1.dp, HDCardBorder)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Channel Identity Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Avatar Box
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                listOf(HDPrimary, HDPrimaryLight)
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = channel.avatarInitials,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = channel.name,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = HDTextPrimary
                            ),
                            maxLines = 1
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "Verified Status",
                            tint = HDPrimary,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    Text(
                        text = "${channel.handle} • ${channel.category.displayName}",
                        style = MaterialTheme.typography.bodySmall.copy(color = HDTextSecondary),
                        maxLines = 1
                    )
                }

                // Edit Channel Button
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = HDPrimaryContainer,
                    modifier = Modifier
                        .clickable { onEditChannelClick() }
                        .testTag("edit_channel_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "Change Channel",
                            tint = HDOnPrimaryContainer,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Switch",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = HDOnPrimaryContainer
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Channel Metrics Banner Grid
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = Color.White,
                        shape = RoundedCornerShape(14.dp)
                    )
                    .border(1.dp, HDCardBorder, RoundedCornerShape(14.dp))
                    .padding(vertical = 12.dp, horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Subscribers Counter with glowing indicator
                MetricColumn(
                    value = formatter.format(channel.subscribers),
                    label = "Subscribers",
                    accentColor = if (channel.isBoostActive) HDPrimary else HDTextPrimary,
                    isPulsing = channel.isBoostActive,
                    pulseScale = pulseScale
                )

                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .height(30.dp)
                        .background(HDCardBorder)
                )

                // Total Views
                MetricColumn(
                    value = formatter.format(channel.totalViews),
                    label = "Total Views",
                    accentColor = HDTextPrimary
                )

                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .height(30.dp)
                        .background(HDCardBorder)
                )

                // Health Growth Score
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "${channel.growthScore}",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.ExtraBold,
                                color = if (channel.growthScore >= 80) HDEmerald else HDPrimary
                            )
                        )
                        Text(
                            text = "/100",
                            style = MaterialTheme.typography.labelSmall.copy(color = HDTextMuted)
                        )
                    }
                    Text(
                        text = "Growth Index",
                        style = MaterialTheme.typography.labelSmall.copy(color = HDTextSecondary)
                    )
                }
            }

            // Live Boost Campaign Banner if Active
            AnimatedVisibility(visible = activeCampaign != null && activeCampaign.isActive) {
                activeCampaign?.let { campaign ->
                    Spacer(modifier = Modifier.height(12.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(HDLavenderCard)
                            .border(1.dp, HDSecondaryContainer, RoundedCornerShape(14.dp))
                            .padding(12.dp)
                    ) {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.RocketLaunch,
                                        contentDescription = "Active Boost",
                                        tint = HDPrimary,
                                        modifier = Modifier
                                            .size(18.dp)
                                            .scale(pulseScale)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "${campaign.multiplier} Instant Boost Active!",
                                        style = MaterialTheme.typography.labelLarge.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = HDDarkText
                                        )
                                    )
                                }
                                Text(
                                    text = "+${campaign.currentSubsDelivered} / ${campaign.targetSubsAdded} Subs",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontWeight = FontWeight.ExtraBold,
                                        color = HDPrimary
                                    )
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            val progress = if (campaign.targetSubsAdded > 0) {
                                (campaign.currentSubsDelivered.toFloat() / campaign.targetSubsAdded.toFloat()).coerceIn(0f, 1f)
                            } else 0f
                            LinearProgressIndicator(
                                progress = { progress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(3.dp)),
                                color = HDPrimary,
                                trackColor = HDSecondaryContainer
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MetricColumn(
    value: String,
    label: String,
    accentColor: Color,
    isPulsing: Boolean = false,
    pulseScale: Float = 1f
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.ExtraBold,
                color = accentColor
            ),
            modifier = if (isPulsing) Modifier.scale(pulseScale) else Modifier
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(color = HDTextSecondary)
        )
    }
}

