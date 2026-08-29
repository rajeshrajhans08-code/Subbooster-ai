package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.ChannelCategory
import com.example.model.ChannelProfile
import com.example.ui.theme.HDCardBorder
import com.example.ui.theme.HDDarkText
import com.example.ui.theme.HDOnPrimaryContainer
import com.example.ui.theme.HDOutline
import com.example.ui.theme.HDPrimary
import com.example.ui.theme.HDPrimaryContainer
import com.example.ui.theme.HDSurface
import com.example.ui.theme.HDTextMuted
import com.example.ui.theme.HDTextPrimary
import com.example.ui.theme.HDTextSecondary

@Composable
fun EditChannelDialog(
    initialProfile: ChannelProfile,
    onDismiss: () -> Unit,
    onSave: (name: String, handle: String, category: ChannelCategory, subs: Long, views: Long, videos: Int) -> Unit
) {
    var name by remember { mutableStateOf(initialProfile.name) }
    var handle by remember { mutableStateOf(initialProfile.handle) }
    var category by remember { mutableStateOf(initialProfile.category) }
    var subscribersText by remember { mutableStateOf(initialProfile.subscribers.toString()) }
    var viewsText by remember { mutableStateOf(initialProfile.totalViews.toString()) }
    var videosText by remember { mutableStateOf(initialProfile.videoCount.toString()) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Target YouTube Channel",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = HDDarkText
                )
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Configure any channel to audit, optimize, and launch subscriber growth campaigns.",
                    style = MaterialTheme.typography.bodySmall.copy(color = HDTextSecondary)
                )

                // Channel Name
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Channel Title") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("channel_name_input"),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = HDPrimary,
                        unfocusedBorderColor = HDOutline,
                        focusedTextColor = HDTextPrimary,
                        unfocusedTextColor = HDTextPrimary
                    ),
                    singleLine = true
                )

                // Channel Handle
                OutlinedTextField(
                    value = handle,
                    onValueChange = { handle = it },
                    label = { Text("YouTube Handle (@channel)") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("channel_handle_input"),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = HDPrimary,
                        unfocusedBorderColor = HDOutline,
                        focusedTextColor = HDTextPrimary,
                        unfocusedTextColor = HDTextPrimary
                    ),
                    singleLine = true
                )

                // Current Subscribers & Videos
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = subscribersText,
                        onValueChange = { subscribersText = it },
                        label = { Text("Subscribers") },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = HDPrimary,
                            unfocusedBorderColor = HDOutline,
                            focusedTextColor = HDTextPrimary,
                            unfocusedTextColor = HDTextPrimary
                        ),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = videosText,
                        onValueChange = { videosText = it },
                        label = { Text("Videos") },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = HDPrimary,
                            unfocusedBorderColor = HDOutline,
                            focusedTextColor = HDTextPrimary,
                            unfocusedTextColor = HDTextPrimary
                        ),
                        singleLine = true
                    )
                }

                // Category Selector
                Text(
                    text = "Select Niche:",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.SemiBold,
                        color = HDTextSecondary
                    )
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(ChannelCategory.values().filter { it != ChannelCategory.ALL }) { cat ->
                        val isSelected = category == cat
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (isSelected) HDPrimaryContainer else Color.White,
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (isSelected) HDPrimary else HDCardBorder
                            ),
                            modifier = Modifier.clickable { category = cat }
                        ) {
                            Text(
                                text = "${cat.iconEmoji} ${cat.displayName}",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = if (isSelected) HDOnPrimaryContainer else HDTextSecondary,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                ),
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val subs = subscribersText.toLongOrNull() ?: initialProfile.subscribers
                    val views = viewsText.toLongOrNull() ?: initialProfile.totalViews
                    val vids = videosText.toIntOrNull() ?: initialProfile.videoCount
                    onSave(name, handle, category, subs, views, vids)
                },
                colors = ButtonDefaults.buttonColors(containerColor = HDPrimary),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.testTag("save_channel_button")
            ) {
                Text("Save & Audit Channel", fontWeight = FontWeight.Bold, color = Color.White)
            }
        },
        dismissButton = {
            OutlinedButton(
                onClick = onDismiss,
                shape = RoundedCornerShape(10.dp)
            ) {
                Text("Cancel", color = HDTextSecondary)
            }
        },
        containerColor = HDSurface,
        shape = RoundedCornerShape(20.dp)
    )
}

