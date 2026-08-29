package com.example.ui.screens

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ChannelCategory
import com.example.model.CreatorCommunityChannel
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
fun CommunityExchangeScreen(
    communityChannels: List<CreatorCommunityChannel>,
    selectedCategory: ChannelCategory,
    boostEnergy: Int,
    isBoostActive: Boolean,
    onCategorySelected: (ChannelCategory) -> Unit,
    onSupportCreator: (String) -> Unit,
    onLaunchBoost: (String, Int, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val formatter = NumberFormat.getNumberInstance(Locale.US)
    val filteredChannels = if (selectedCategory == ChannelCategory.ALL) {
        communityChannels
    } else {
        communityChannels.filter { it.category == selectedCategory }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(4.dp))
            // Boost Energy Balance & Promo Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("boost_energy_card"),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = HDSurface),
                border = androidx.compose.foundation.BorderStroke(1.dp, HDCardBorder)
            ) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "Boost Energy Balance",
                                    style = MaterialTheme.typography.labelSmall.copy(color = HDTextSecondary)
                                )
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Bolt,
                                        contentDescription = null,
                                        tint = HDPrimary,
                                        modifier = Modifier.size(28.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "$boostEnergy",
                                        style = MaterialTheme.typography.headlineMedium.copy(
                                            fontWeight = FontWeight.ExtraBold,
                                            color = HDPrimary
                                        )
                                    )
                                    Text(
                                        text = " Energy",
                                        style = MaterialTheme.typography.titleSmall.copy(
                                            color = HDTextSecondary,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    )
                                }
                            }

                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = HDEmeraldContainer,
                                border = androidx.compose.foundation.BorderStroke(1.dp, HDEmerald.copy(alpha = 0.4f))
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.LocalFireDepartment,
                                        contentDescription = null,
                                        tint = HDEmeraldText,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "100% Free Growth",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = HDEmeraldText
                                        )
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = "🚀 Launch Instant Channel Boost",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = HDTextPrimary
                            )
                        )
                        Text(
                            text = "Promote your channel into the community top spotlight for instant genuine creator subscribers!",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = HDTextSecondary,
                                lineHeight = 16.sp
                            ),
                            modifier = Modifier.padding(top = 2.dp, bottom = 12.dp)
                        )

                        // Boost Tier Cards Row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            // 2x Boost
                            BoostPackageCard(
                                title = "2x Velocity",
                                addedSubs = "+10 Subs",
                                energyCost = 50,
                                isAffordable = boostEnergy >= 50,
                                isBoostActive = isBoostActive,
                                onLaunch = { onLaunchBoost("2x", 50, 10) },
                                modifier = Modifier.weight(1f)
                            )

                            // 5x Turbo
                            BoostPackageCard(
                                title = "5x Turbo",
                                addedSubs = "+25 Subs",
                                energyCost = 100,
                                isAffordable = boostEnergy >= 100,
                                isBoostActive = isBoostActive,
                                onLaunch = { onLaunchBoost("5x", 100, 25) },
                                modifier = Modifier.weight(1f),
                                isHighlighted = true
                            )

                            // 10x Mega
                            BoostPackageCard(
                                title = "10x Mega",
                                addedSubs = "+60 Subs",
                                energyCost = 250,
                                isAffordable = boostEnergy >= 250,
                                isBoostActive = isBoostActive,
                                onLaunch = { onLaunchBoost("10x", 250, 60) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }

        // Creator Discovery Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Earn Free Energy: Creator Discovery",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = HDTextPrimary
                        )
                    )
                    Text(
                        text = "Support active creators & earn +25 to +50 Boost Energy instantly",
                        style = MaterialTheme.typography.bodySmall.copy(color = HDTextSecondary)
                    )
                }
            }
        }

        // Category Filter Chips
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(ChannelCategory.values()) { category ->
                    val isSelected = selectedCategory == category
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isSelected) HDPrimaryContainer else Color.White,
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (isSelected) HDPrimary else HDCardBorder
                        ),
                        modifier = Modifier.clickable { onCategorySelected(category) }
                    ) {
                        Text(
                            text = "${category.iconEmoji} ${category.displayName}",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = if (isSelected) HDOnPrimaryContainer else HDTextSecondary,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                            ),
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        )
                    }
                }
            }
        }

        // Creator Channels List
        items(filteredChannels) { creator ->
            CreatorChannelItemCard(
                channel = creator,
                formatter = formatter,
                onSupportClick = { onSupportCreator(creator.id) }
            )
        }

        item {
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

@Composable
private fun BoostPackageCard(
    title: String,
    addedSubs: String,
    energyCost: Int,
    isAffordable: Boolean,
    isBoostActive: Boolean,
    onLaunch: () -> Unit,
    modifier: Modifier = Modifier,
    isHighlighted: Boolean = false
) {
    Card(
        modifier = modifier.clickable(enabled = isAffordable && !isBoostActive) { onLaunch() },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isHighlighted) HDPrimaryContainer else Color.White
        ),
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            if (isHighlighted) HDPrimary else HDCardBorder
        )
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = if (isHighlighted) HDOnPrimaryContainer else HDTextPrimary
                ),
                maxLines = 1
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = addedSubs,
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = if (isHighlighted) HDPrimary else HDPrimary
                )
            )
            Spacer(modifier = Modifier.height(6.dp))
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = if (isAffordable) (if (isHighlighted) HDPrimary else HDPrimaryContainer) else HDSecondaryContainer.copy(alpha = 0.5f)
            ) {
                Text(
                    text = "⚡ $energyCost",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = if (isAffordable) (if (isHighlighted) Color.White else HDOnPrimaryContainer) else HDTextMuted
                    ),
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
            }
        }
    }
}

@Composable
private fun CreatorChannelItemCard(
    channel: CreatorCommunityChannel,
    formatter: NumberFormat,
    onSupportClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("creator_card_${channel.id}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = HDSurface),
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            if (channel.isPromoted) HDPrimary else HDCardBorder
        )
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Channel Avatar
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(CircleShape)
                        .background(HDPrimaryContainer)
                        .border(1.dp, if (channel.isPromoted) HDPrimary else HDCardBorder, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = channel.name.take(2).uppercase(),
                        color = HDOnPrimaryContainer,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = channel.name,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = HDTextPrimary
                            ),
                            maxLines = 1
                        )
                        if (channel.verified) {
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = "Verified",
                                tint = HDPrimary,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }
                    Text(
                        text = "${channel.handle} • ${formatter.format(channel.subscriberCount)} subs • ${channel.videoCount} vids",
                        style = MaterialTheme.typography.labelSmall.copy(color = HDTextSecondary),
                        maxLines = 1
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                // Subscribe & Earn Button
                Button(
                    onClick = onSupportClick,
                    enabled = !channel.isSubscribedByMe,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (channel.isSubscribedByMe) HDEmeraldContainer else HDPrimary,
                        disabledContainerColor = HDEmeraldContainer
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.testTag("support_button_${channel.id}")
                ) {
                    if (channel.isSubscribedByMe) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = "Supported",
                            tint = HDEmeraldText,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Joined",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = HDEmeraldText
                            )
                        )
                    } else {
                        Text(
                            text = "+${channel.earnedCoins} ⚡",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Recent Video preview
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = HDNeutralCard,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Recent: ",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = HDDarkText
                        )
                    )
                    Text(
                        text = channel.recentUploadTitle,
                        style = MaterialTheme.typography.labelSmall.copy(color = HDTextSecondary),
                        maxLines = 1
                    )
                }
            }
        }
    }
}

