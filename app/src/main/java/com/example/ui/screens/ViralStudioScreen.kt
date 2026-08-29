package com.example.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ChannelCategory
import com.example.model.ViralVideoConcept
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
import com.example.ui.theme.HDPrimary
import com.example.ui.theme.HDPrimaryContainer
import com.example.ui.theme.HDSecondaryContainer
import com.example.ui.theme.HDSurface
import com.example.ui.theme.HDTextMuted
import com.example.ui.theme.HDTextPrimary
import com.example.ui.theme.HDTextSecondary

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ViralStudioScreen(
    viralConcepts: List<ViralVideoConcept>,
    isGeneratingViral: Boolean,
    aiCustomPlan: String?,
    isGeneratingPlan: Boolean,
    onGenerateViral: (String, ChannelCategory) -> Unit,
    onGenerateAiPlan: () -> Unit,
    onSaveFavorite: (ViralVideoConcept) -> Unit,
    modifier: Modifier = Modifier
) {
    var searchTopic by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(ChannelCategory.TECH) }
    val clipboardManager = LocalClipboardManager.current
    val context = LocalContext.current

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(4.dp))
            // Studio Header & Input Form
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("viral_studio_input_card"),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = HDSurface),
                border = androidx.compose.foundation.BorderStroke(1.dp, HDCardBorder)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.ElectricBolt,
                            contentDescription = null,
                            tint = HDPrimary,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Viral Video & Subscriber Hook Studio",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = HDTextPrimary
                            )
                        )
                    }

                    Text(
                        text = "Generate high-CTR titles, 3-second retention hooks, and ranked SEO tags",
                        style = MaterialTheme.typography.bodySmall.copy(color = HDTextSecondary),
                        modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
                    )

                    // Topic Input
                    OutlinedTextField(
                        value = searchTopic,
                        onValueChange = { searchTopic = it },
                        placeholder = { Text("e.g. Minecraft speedrun, AI coding tools, budget travel...") },
                        leadingIcon = {
                            Icon(imageVector = Icons.Default.Search, contentDescription = null, tint = HDTextMuted)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("viral_topic_input"),
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = HDPrimary,
                            unfocusedBorderColor = HDCardBorder,
                            focusedTextColor = HDTextPrimary,
                            unfocusedTextColor = HDTextPrimary,
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White
                        ),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Niche Category Selector Chips
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(ChannelCategory.values().filter { it != ChannelCategory.ALL }) { cat ->
                            val isSelected = selectedCategory == cat
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (isSelected) HDPrimaryContainer else Color.White,
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    if (isSelected) HDPrimary else HDCardBorder
                                ),
                                modifier = Modifier.clickable { selectedCategory = cat }
                            ) {
                                Text(
                                    text = "${cat.iconEmoji} ${cat.displayName}",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = if (isSelected) HDOnPrimaryContainer else HDTextSecondary,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                                    ),
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Generate Button
                    Button(
                        onClick = { onGenerateViral(searchTopic, selectedCategory) },
                        enabled = !isGeneratingViral,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = HDPrimary,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("generate_viral_button")
                    ) {
                        if (isGeneratingViral) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                color = Color.White,
                                strokeWidth = 2.dp
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Formulating Viral Concepts...", fontWeight = FontWeight.Bold)
                        } else {
                            Icon(
                                imageVector = Icons.Default.AutoAwesome,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Generate High-CTR Concepts & Tags", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // AI 7-Day Growth Sprint Generator Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("ai_blueprint_card"),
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
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(HDPrimaryContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Psychology,
                                    contentDescription = null,
                                    tint = HDOnPrimaryContainer,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "AI 7-Day Growth Sprint",
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = HDDarkText
                                    )
                                )
                                Text(
                                    text = "Tailored 1K Subs Algorithm Roadmap",
                                    style = MaterialTheme.typography.labelSmall.copy(color = HDTextSecondary)
                                )
                            }
                        }

                        Button(
                            onClick = onGenerateAiPlan,
                            enabled = !isGeneratingPlan,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = HDPrimary,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.testTag("generate_ai_plan_button")
                        ) {
                            if (isGeneratingPlan) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(14.dp),
                                    color = Color.White,
                                    strokeWidth = 2.dp
                                )
                            } else {
                                Text("Ask Gemini", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    aiCustomPlan?.let { plan ->
                        Spacer(modifier = Modifier.height(14.dp))
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color.White,
                            border = androidx.compose.foundation.BorderStroke(1.dp, HDCardBorder),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = plan,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = HDTextPrimary,
                                        lineHeight = 20.sp
                                    )
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.End
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = HDPrimaryContainer,
                                        modifier = Modifier.clickable {
                                            clipboardManager.setText(AnnotatedString(plan))
                                            Toast.makeText(context, "Roadmap copied to clipboard!", Toast.LENGTH_SHORT).show()
                                        }
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.ContentCopy,
                                                contentDescription = "Copy",
                                                tint = HDOnPrimaryContainer,
                                                modifier = Modifier.size(14.dp)
                                            )
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text(
                                                text = "Copy Blueprint",
                                                style = MaterialTheme.typography.labelSmall.copy(
                                                    fontWeight = FontWeight.Bold,
                                                    color = HDOnPrimaryContainer
                                                )
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Generated Concepts Header
        item {
            Text(
                text = "Algorithm-Ranked Video Concepts (${viralConcepts.size})",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = HDTextPrimary
                )
            )
        }

        // Video Concepts Cards
        items(viralConcepts) { concept ->
            ViralConceptCard(
                concept = concept,
                onSaveFavorite = { onSaveFavorite(concept) },
                onCopy = { text, label ->
                    clipboardManager.setText(AnnotatedString(text))
                    Toast.makeText(context, "$label copied to clipboard!", Toast.LENGTH_SHORT).show()
                }
            )
        }

        item {
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ViralConceptCard(
    concept: ViralVideoConcept,
    onSaveFavorite: () -> Unit,
    onCopy: (String, String) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("viral_concept_card_${concept.id}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = HDSurface),
        border = androidx.compose.foundation.BorderStroke(1.dp, HDCardBorder)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header with Viral Score and Estimated CTR
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = HDPrimaryContainer,
                        border = androidx.compose.foundation.BorderStroke(1.dp, HDSecondaryContainer)
                    ) {
                        Text(
                            text = "🔥 ${concept.viralScore}/100 Viral Index",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = HDOnPrimaryContainer
                            ),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = HDEmeraldContainer,
                        border = androidx.compose.foundation.BorderStroke(1.dp, HDEmerald.copy(alpha = 0.4f))
                    ) {
                        Text(
                            text = "⚡ ~${concept.estimatedCtr}% CTR",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = HDEmeraldText
                            ),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }

                IconButton(
                    onClick = onSaveFavorite,
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        imageVector = if (concept.isFavorite) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                        contentDescription = "Save favorite",
                        tint = if (concept.isFavorite) HDPrimary else HDTextMuted
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Title
            Text(
                text = concept.title,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = HDTextPrimary
                )
            )

            Spacer(modifier = Modifier.height(10.dp))

            // 3-Second Hook Script Box
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color.White,
                border = androidx.compose.foundation.BorderStroke(1.dp, HDCardBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onCopy(concept.first3SecondsScript, "Hook Script") }
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "⚡ 3-SECOND RETENTION HOOK",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.ExtraBold,
                                color = HDPrimary
                            )
                        )
                        Icon(
                            imageVector = Icons.Default.ContentCopy,
                            contentDescription = "Copy script",
                            tint = HDTextMuted,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = concept.first3SecondsScript,
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = HDTextPrimary,
                            lineHeight = 18.sp
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Thumbnail Concept
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = HDNeutralCard,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Visibility,
                        contentDescription = null,
                        tint = HDPrimary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Thumbnail Idea: ${concept.thumbnailConcept}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = HDDarkText,
                            lineHeight = 16.sp
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // SEO Tags
            Text(
                text = "Optimized SEO Tags (Tap to Copy):",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.SemiBold,
                    color = HDTextSecondary
                )
            )

            Spacer(modifier = Modifier.height(6.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                concept.tags.forEach { tag ->
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = HDPrimaryContainer,
                        border = androidx.compose.foundation.BorderStroke(1.dp, HDSecondaryContainer),
                        modifier = Modifier.clickable { onCopy(tag, "Tag #$tag") }
                    ) {
                        Text(
                            text = "#$tag",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = HDOnPrimaryContainer,
                                fontWeight = FontWeight.Medium
                            ),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }
}

