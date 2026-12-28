package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.data.age.AgeRoutineEngine
import com.example.data.local.DefaultParentChecklist
import com.example.data.local.ParentChecklistItemEntity
import com.example.ui.components.BounceSurface
import com.example.ui.components.KidsTopBar
import com.example.ui.theme.LocalKidsThemeExtras

@Composable
fun ParentChecklistScreen(
    items: List<ParentChecklistItemEntity>,
    checkedIds: Set<Int>,
    totalStars: Int,
    isMuted: Boolean,
    onToggleMute: () -> Unit,
    onToggleDarkMode: () -> Unit,
    onAddCustomItem: (String, String) -> Unit,
    onToggleCheck: (Int) -> Unit,
    onDeleteItem: (Int) -> Unit,
    onBack: () -> Unit
) {
    val extras = LocalKidsThemeExtras.current
    var newText by remember { mutableStateOf("") }
    var newCategory by remember { mutableStateOf(DefaultParentChecklist.CAT_DAILY) }
    var filterCategory by remember { mutableStateOf("সব") }

    val filtered = remember(items, filterCategory) {
        if (filterCategory == "সব") items else items.filter { it.categoryBn == filterCategory }
    }
    val doneCount = items.count { checkedIds.contains(it.id) }
    val progress = if (items.isNotEmpty()) (doneCount.toFloat() / items.size.toFloat()).coerceIn(0f, 1f) else 0f

    Column(modifier = Modifier.fillMaxSize()) {
        KidsTopBar(
            titleBn = "মুবিনের জন্য চেকলিস্ট",
            subtitleEn = "অভিভাবক পকেট চেকলিস্ট",
            onBack = onBack,
            stars = totalStars,
            isMuted = isMuted,
            onToggleMute = onToggleMute,
            onToggleDarkMode = onToggleDarkMode,
            accentColor = MaterialTheme.colorScheme.primary
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Daily Progress Banner
            item {
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "অভিভাবক পকেট চেকলিস্ট",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Surface(
                                shape = RoundedCornerShape(50.dp),
                                color = MaterialTheme.colorScheme.surface
                            ) {
                                Text(
                                    text = "${AgeRoutineEngine.toBanglaDigits(doneCount)} / ${AgeRoutineEngine.toBanglaDigits(items.size)}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                                )
                            }
                        }
                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(RoundedCornerShape(10.dp)),
                            color = MaterialTheme.colorScheme.primary,
                            trackColor = MaterialTheme.colorScheme.surface
                        )
                        Text(
                            text = "জুনাইদ মুবিনের দৈনন্দিন যত্ন, পড়া ও মানসিক স্বাস্থ্যের প্রতিদিনের চেকলিস্ট",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }

            // Add Custom Checkpoint Card
            item {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.5.dp, extras.subtleBorder),
                    shadowElevation = 2.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedTextField(
                                value = newText,
                                onValueChange = { newText = it },
                                placeholder = {
                                    Text(
                                        text = "সন্তানের জন্য নিজের চেক পয়েন্ট লিখুন...",
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                },
                                singleLine = true,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("checklist_custom_input")
                            )
                            BounceSurface(
                                onClick = {
                                    if (newText.trim().isNotEmpty()) {
                                        onAddCustomItem(newText.trim(), newCategory)
                                        newText = ""
                                    }
                                },
                                color = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary,
                                shape = RoundedCornerShape(16.dp),
                                testTag = "checklist_add_button",
                                modifier = Modifier.height(52.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 14.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(Icons.Rounded.Add, contentDescription = "যোগ", modifier = Modifier.size(20.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("যোগ", fontWeight = FontWeight.Bold)
                                }
                            }
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            DefaultParentChecklist.categories.forEach { cat ->
                                FilterChip(
                                    selected = newCategory == cat,
                                    onClick = { newCategory = cat },
                                    label = { Text(cat, style = MaterialTheme.typography.labelSmall) },
                                    modifier = Modifier.height(48.dp),
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                                        selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                )
                            }
                        }
                    }
                }
            }

            // Category Filter Chips
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    (listOf("সব") + DefaultParentChecklist.categories).forEach { cat ->
                        FilterChip(
                            selected = filterCategory == cat,
                            onClick = { filterCategory = cat },
                            label = { Text(cat, fontWeight = FontWeight.Bold) },
                            modifier = Modifier.height(48.dp),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                            )
                        )
                    }
                }
            }

            // Checklist Cards
            items(filtered, key = { it.id }) { item ->
                val isChecked = checkedIds.contains(item.id)
                val badgeBg = when (item.categoryBn) {
                    DefaultParentChecklist.CAT_DAILY -> MaterialTheme.colorScheme.secondaryContainer
                    DefaultParentChecklist.CAT_EXAM -> MaterialTheme.colorScheme.primaryContainer
                    else -> MaterialTheme.colorScheme.tertiaryContainer
                }
                val badgeFg = when (item.categoryBn) {
                    DefaultParentChecklist.CAT_DAILY -> MaterialTheme.colorScheme.onSecondaryContainer
                    DefaultParentChecklist.CAT_EXAM -> MaterialTheme.colorScheme.onPrimaryContainer
                    else -> MaterialTheme.colorScheme.onTertiaryContainer
                }

                BounceSurface(
                    onClick = { onToggleCheck(item.id) },
                    color = if (isChecked) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.surface,
                    contentColor = if (isChecked) MaterialTheme.colorScheme.onTertiaryContainer else MaterialTheme.colorScheme.onSurface,
                    border = BorderStroke(
                        width = if (isChecked) 2.dp else 1.2.dp,
                        color = if (isChecked) MaterialTheme.colorScheme.tertiary else extras.subtleBorder
                    ),
                    shape = RoundedCornerShape(22.dp),
                    shadowElevation = if (isChecked) 1.dp else 2.dp,
                    testTag = "checklist_item_${item.id}"
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = if (isChecked) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                            contentDescription = if (isChecked) "সম্পন্ন" else "বাকি",
                            tint = if (isChecked) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(30.dp)
                        )
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = item.titleBn,
                                style = MaterialTheme.typography.titleSmall,
                                color = if (isChecked) MaterialTheme.colorScheme.onTertiaryContainer else MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.SemiBold,
                                textDecoration = if (isChecked) TextDecoration.LineThrough else TextDecoration.None
                            )
                            Surface(
                                shape = RoundedCornerShape(50.dp),
                                color = badgeBg
                            ) {
                                Text(
                                    text = item.categoryBn,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = badgeFg,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        }
                        if (item.isCustom) {
                            IconButton(
                                onClick = { onDeleteItem(item.id) }
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.DeleteOutline,
                                    contentDescription = "মুছুন",
                                    tint = MaterialTheme.colorScheme.error
                                )
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}
