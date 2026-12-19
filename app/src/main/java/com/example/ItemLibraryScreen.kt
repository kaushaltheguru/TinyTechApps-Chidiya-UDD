package com.example

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Block
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Flight
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SwapVert
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.DeepIndigoInk
import com.example.ui.theme.FeedbackWrongRed
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.MarigoldAmberContainer
import com.example.ui.theme.MarigoldAmberSecondary
import com.example.ui.theme.OnMarigoldAmberContainer
import com.example.ui.theme.OnPeacockTealContainer
import com.example.ui.theme.PeacockTealContainer
import com.example.ui.theme.PeacockTealPrimary
import kotlinx.coroutines.launch

// Navigation route constant for the Offline Item Library (DB View) screen
const val ROUTE_ITEM_LIBRARY = "item_library"

private enum class LibraryFilterTab {
    ALL,
    CAN_FLY,
    CANNOT_FLY,
    CUSTOM
}

/**
 * Full-featured offline Item Library (DB View) screen accessible from Settings.
 *
 * Allows users to:
 * - Browse, search, filter, and sort all items in the offline game library.
 * - Add their own custom items with an auto-generated, protected (uneditable) ID and
 *   an "Others" icon option when they are unsure which icon fits best.
 * - Edit any existing item's name, category, icon type, and flying rule while keeping its ID locked.
 * - Delete items (with confirmation and a guardrail preventing deletion of the last item).
 * - Reset the entire library back to the exact original 600 bundled items at any time.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemLibraryScreen(
    uiState: GameUiState,
    onAddItem: (name: String, category: String, iconType: String, canFly: Boolean) -> GameItem?,
    onUpdateItem: (id: Int, name: String, category: String, iconType: String, canFly: Boolean) -> Boolean,
    onDeleteItem: (id: Int) -> Boolean,
    onResetToOriginal: () -> Int,
    onNavigateBack: () -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf(LibraryFilterTab.ALL) }
    var sortNewestFirst by remember { mutableStateOf(true) }

    var showAddDialog by remember { mutableStateOf(false) }
    var editingItem by remember { mutableStateOf<GameItem?>(null) }
    var deletingItem by remember { mutableStateOf<GameItem?>(null) }
    var showResetConfirmDialog by remember { mutableStateOf(false) }

    val allItems = uiState.libraryItems
    val flyingCount by remember(allItems) {
        derivedStateOf { allItems.count { item -> item.canFly } }
    }
    val nonFlyingCount by remember(allItems) {
        derivedStateOf { allItems.count { item -> !item.canFly } }
    }
    val customAddedCount by remember(allItems) {
        derivedStateOf { allItems.count { item -> item.id > GameViewModel.ORIGINAL_DATASET_COUNT } }
    }

    val filteredItems by remember(allItems, searchQuery, selectedFilter, sortNewestFirst) {
        derivedStateOf {
            val normalizedQuery = searchQuery.trim().lowercase()
            val matching = allItems.filter { item ->
                val matchesTab = when (selectedFilter) {
                    LibraryFilterTab.ALL -> true
                    LibraryFilterTab.CAN_FLY -> item.canFly
                    LibraryFilterTab.CANNOT_FLY -> !item.canFly
                    LibraryFilterTab.CUSTOM -> item.id > GameViewModel.ORIGINAL_DATASET_COUNT
                }
                val matchesSearch = if (normalizedQuery.isEmpty()) {
                    true
                } else {
                    item.name.lowercase().contains(normalizedQuery) ||
                        item.category.lowercase().contains(normalizedQuery) ||
                        item.iconType.lowercase().contains(normalizedQuery) ||
                        GameVectorIcons.getLabelForIconType(item.iconType).lowercase().contains(normalizedQuery) ||
                        item.id.toString() == normalizedQuery ||
                        "#${item.id}" == normalizedQuery
                }
                matchesTab && matchesSearch
            }
            if (sortNewestFirst) {
                matching.sortedByDescending { item -> item.id }
            } else {
                matching.sortedBy { item -> item.id }
            }
        }
    }

    val isEditorOpen = showAddDialog || editingItem != null

    BackHandler(enabled = !isEditorOpen) {
        onNavigateBack()
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = stringResource(id = R.string.library_title),
                        style = MaterialTheme.typography.headlineMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onNavigateBack,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("library_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = stringResource(id = R.string.cd_back_button)
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = { sortNewestFirst = !sortNewestFirst },
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("library_sort_toggle_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.SwapVert,
                            contentDescription = if (sortNewestFirst) {
                                "Sort oldest ID first"
                            } else {
                                "Sort newest ID first"
                            },
                            tint = PeacockTealPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { showAddDialog = true },
                icon = {
                    Icon(
                        imageVector = Icons.Rounded.Add,
                        contentDescription = null
                    )
                },
                text = {
                    Text(
                        text = stringResource(id = R.string.action_add_item),
                        style = MaterialTheme.typography.titleMedium
                    )
                },
                containerColor = PeacockTealPrimary,
                contentColor = Color.White,
                modifier = Modifier.testTag("add_library_item_fab")
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 600.dp)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Database Summary & Reset to Original 600 Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${allItems.size} Items in Library",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = DeepIndigoInk
                                )
                                Text(
                                    text = "$flyingCount Flying • $nonFlyingCount Non-Flying • Sort: ${if (sortNewestFirst) "Newest ID" else "ID 1 → ${allItems.maxOfOrNull { it.id } ?: 0}"}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            OutlinedButton(
                                onClick = { showResetConfirmDialog = true },
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, MarigoldAmberSecondary),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = MarigoldAmberSecondary
                                ),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("library_reset_original_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Refresh,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = stringResource(id = R.string.action_reset_original_600),
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                    }
                }

                // Live Search Input (by Name, Category, Icon, or #ID)
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search name, category, icon, or #ID...") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(
                                onClick = { searchQuery = "" },
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("library_clear_search_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Close,
                                    contentDescription = "Clear search"
                                )
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("library_search_input")
                )

                // Filter Chips Row
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = selectedFilter == LibraryFilterTab.ALL,
                        onClick = { selectedFilter = LibraryFilterTab.ALL },
                        label = { Text("All (${allItems.size})") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = PeacockTealContainer,
                            selectedLabelColor = OnPeacockTealContainer
                        ),
                        modifier = Modifier.testTag("filter_chip_all")
                    )
                    FilterChip(
                        selected = selectedFilter == LibraryFilterTab.CAN_FLY,
                        onClick = { selectedFilter = LibraryFilterTab.CAN_FLY },
                        label = { Text("Can Fly ($flyingCount)") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = PeacockTealContainer,
                            selectedLabelColor = OnPeacockTealContainer
                        ),
                        modifier = Modifier.testTag("filter_chip_can_fly")
                    )
                    FilterChip(
                        selected = selectedFilter == LibraryFilterTab.CANNOT_FLY,
                        onClick = { selectedFilter = LibraryFilterTab.CANNOT_FLY },
                        label = { Text("Cannot Fly ($nonFlyingCount)") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MarigoldAmberContainer,
                            selectedLabelColor = OnMarigoldAmberContainer
                        ),
                        modifier = Modifier.testTag("filter_chip_cannot_fly")
                    )
                    FilterChip(
                        selected = selectedFilter == LibraryFilterTab.CUSTOM,
                        onClick = { selectedFilter = LibraryFilterTab.CUSTOM },
                        label = { Text("Custom ($customAddedCount)") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = PeacockTealContainer,
                            selectedLabelColor = OnPeacockTealContainer
                        ),
                        modifier = Modifier.testTag("filter_chip_custom")
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Scrollable Database Records List
            if (filteredItems.isEmpty()) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "No matching items found",
                            style = MaterialTheme.typography.titleLarge,
                            color = DeepIndigoInk
                        )
                        Text(
                            text = "Try clearing your search filter or tap Add Item to create your own card.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .widthIn(max = 600.dp)
                        .testTag("library_items_list"),
                    contentPadding = PaddingValues(
                        start = 16.dp,
                        end = 16.dp,
                        top = 4.dp,
                        bottom = 96.dp
                    ),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(
                        items = filteredItems,
                        key = { item -> item.id }
                    ) { item ->
                        LibraryItemRowCard(
                            item = item,
                            onEditClick = { editingItem = item },
                            onDeleteClick = { deletingItem = item }
                        )
                    }
                }
            }
        }
    }

        // Full-Screen Add New Item Editor (Auto-Generated Protected ID + Default "Others" Icon)
        if (showAddDialog) {
            ItemEditorFullScreen(
                modeTitle = stringResource(id = R.string.dialog_add_item_title),
                confirmButtonText = stringResource(id = R.string.action_add_to_library),
                protectedId = uiState.nextAutoGeneratedItemId,
                isNewItem = true,
                initialName = "",
                initialCategory = GameVectorIcons.CATEGORY_OTHER,
                initialIconType = GameVectorIcons.ICON_TYPE_OTHERS,
                initialCanFly = true,
                onDismiss = { showAddDialog = false },
                onConfirm = { name, category, iconType, canFly ->
                    val created = onAddItem(name, category, iconType, canFly)
                    showAddDialog = false
                    if (created != null) {
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar("Added \"${created.name}\" (ID #${created.id})")
                        }
                    }
                }
            )
        }

        // Full-Screen Edit Existing Item Editor (Protected Uneditable Original ID)
        val itemBeingEdited = editingItem
        if (itemBeingEdited != null) {
            ItemEditorFullScreen(
                modeTitle = stringResource(id = R.string.dialog_edit_item_title),
                confirmButtonText = stringResource(id = R.string.action_save_changes),
                protectedId = itemBeingEdited.id,
                isNewItem = false,
                initialName = itemBeingEdited.name,
                initialCategory = itemBeingEdited.category,
                initialIconType = itemBeingEdited.iconType,
                initialCanFly = itemBeingEdited.canFly,
                onDismiss = { editingItem = null },
                onConfirm = { name, category, iconType, canFly ->
                    val updated = onUpdateItem(itemBeingEdited.id, name, category, iconType, canFly)
                    editingItem = null
                    if (updated) {
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar("Saved changes to \"$name\" (ID #${itemBeingEdited.id})")
                        }
                    }
                }
            )
        }
    }

    // Delete Confirmation Dialog
    val itemBeingDeleted = deletingItem
    if (itemBeingDeleted != null) {
        AlertDialog(
            onDismissRequest = { deletingItem = null },
            icon = {
                Icon(
                    imageVector = Icons.Rounded.DeleteOutline,
                    contentDescription = null,
                    tint = FeedbackWrongRed
                )
            },
            title = {
                Text(
                    text = "Delete Item #${itemBeingDeleted.id}?",
                    style = MaterialTheme.typography.headlineMedium,
                    fontSize = 20.sp
                )
            },
            text = {
                Text(
                    text = "Remove \"${itemBeingDeleted.name}\" from the offline game library? You can restore the original 600 items anytime using Reset 600.",
                    style = MaterialTheme.typography.bodyMedium
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        val deleted = onDeleteItem(itemBeingDeleted.id)
                        deletingItem = null
                        coroutineScope.launch {
                            if (deleted) {
                                snackbarHostState.showSnackbar("Deleted \"${itemBeingDeleted.name}\" (ID #${itemBeingDeleted.id})")
                            } else {
                                snackbarHostState.showSnackbar("At least 1 item must remain in the library.")
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = FeedbackWrongRed),
                    modifier = Modifier.testTag("confirm_delete_item_button")
                ) {
                    Text("Delete")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { deletingItem = null },
                    modifier = Modifier.testTag("cancel_delete_item_button")
                ) {
                    Text("Cancel")
                }
            }
        )
    }

    // Reset to Original 600 Confirmation Dialog
    if (showResetConfirmDialog) {
        AlertDialog(
            onDismissRequest = { showResetConfirmDialog = false },
            icon = {
                Icon(
                    imageVector = Icons.Rounded.Refresh,
                    contentDescription = null,
                    tint = MarigoldAmberSecondary
                )
            },
            title = {
                Text(
                    text = "Reset to Original 600?",
                    style = MaterialTheme.typography.headlineMedium,
                    fontSize = 20.sp
                )
            },
            text = {
                Text(
                    text = "This will discard all added, edited, and deleted items and restore the original 600 Pan-India items from the start of the game.",
                    style = MaterialTheme.typography.bodyMedium
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        val restoredCount = onResetToOriginal()
                        showResetConfirmDialog = false
                        searchQuery = ""
                        selectedFilter = LibraryFilterTab.ALL
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar("Library reset to original $restoredCount items.")
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MarigoldAmberSecondary),
                    modifier = Modifier.testTag("confirm_reset_original_button")
                ) {
                    Text("Reset to 600")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showResetConfirmDialog = false },
                    modifier = Modifier.testTag("cancel_reset_original_button")
                ) {
                    Text("Cancel")
                }
            }
        )
    }
}

/**
 * Single row card in the offline Item Library DB list showing icon preview, locked #ID,
 * flying status badge, category, icon type label, and Edit/Delete actions.
 */
@Composable
private fun LibraryItemRowCard(
    item: GameItem,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    val categoryTint = GameVectorIcons.getCategoryAccentColor(item.category)
    val iconVector = GameVectorIcons.getIconForType(item.iconType)
    val iconLabel = GameVectorIcons.getLabelForIconType(item.iconType)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("library_item_row_${item.id}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Vector Icon Preview
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(CircleShape)
                    .background(categoryTint.copy(alpha = 0.14f))
                    .border(
                        width = 1.5.dp,
                        color = categoryTint.copy(alpha = 0.35f),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = iconVector,
                    contentDescription = item.name,
                    tint = categoryTint,
                    modifier = Modifier.size(26.dp)
                )
            }

            // Item Details
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Text(
                            text = "#${item.id}",
                            style = MaterialTheme.typography.labelSmall,
                            fontFamily = JetBrainsMonoFontFamily,
                            color = DeepIndigoInk,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = if (item.canFly) PeacockTealContainer else MarigoldAmberContainer
                    ) {
                        Text(
                            text = if (item.canFly) "CAN FLY" else "CAN'T FLY",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (item.canFly) OnPeacockTealContainer else OnMarigoldAmberContainer,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                        )
                    }
                }

                Text(
                    text = item.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = DeepIndigoInk,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = "${item.category} • Icon: $iconLabel",
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            // Edit & Delete Action Buttons (48dp minimum touch targets)
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = onEditClick,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("edit_item_${item.id}")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Edit,
                        contentDescription = "Edit ${item.name}",
                        tint = PeacockTealPrimary
                    )
                }
                IconButton(
                    onClick = onDeleteClick,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("delete_item_${item.id}")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.DeleteOutline,
                        contentDescription = "Delete ${item.name}",
                        tint = FeedbackWrongRed
                    )
                }
            }
        }
    }
}

/**
 * Full-screen Add / Edit Item editor built with a Material 3 [Scaffold] and pinned bottom bar
 * with [navigationBarsPadding] and [imePadding] so the entire form AND the complete Save button
 * remain 100% visible across all phone screen sizes, navigation bar styles, and keyboard states.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ItemEditorFullScreen(
    modeTitle: String,
    confirmButtonText: String,
    protectedId: Int,
    isNewItem: Boolean,
    initialName: String,
    initialCategory: String,
    initialIconType: String,
    initialCanFly: Boolean,
    onDismiss: () -> Unit,
    onConfirm: (name: String, category: String, iconType: String, canFly: Boolean) -> Unit
) {
    var nameText by remember(initialName) { mutableStateOf(initialName) }
    var selectedCategory by remember(initialCategory) {
        mutableStateOf(
            if (initialCategory.isBlank()) GameVectorIcons.CATEGORY_OTHER else initialCategory
        )
    }
    var selectedIconType by remember(initialIconType) {
        val normalized = initialIconType.trim().lowercase()
        val isKnown = GameVectorIcons.allIconTypeOptions.any { it.key == normalized }
        mutableStateOf(if (isKnown) normalized else GameVectorIcons.ICON_TYPE_OTHERS)
    }
    var canFly by remember(initialCanFly) { mutableStateOf(initialCanFly) }
    var showBlankNameError by remember { mutableStateOf(false) }

    val availableCategories = remember(initialCategory) {
        if (initialCategory.isNotBlank() && GameVectorIcons.standardCategories.none {
                it.equals(initialCategory, ignoreCase = true)
            }
        ) {
            listOf(initialCategory) + GameVectorIcons.standardCategories
        } else {
            GameVectorIcons.standardCategories
        }
    }

    val attemptSave = {
        if (nameText.isBlank()) {
            showBlankNameError = true
        } else {
            onConfirm(
                nameText.trim(),
                selectedCategory,
                selectedIconType,
                canFly
            )
        }
    }

    BackHandler(enabled = true) {
        onDismiss()
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = modeTitle,
                        style = MaterialTheme.typography.headlineMedium,
                        fontSize = 22.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("editor_close_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "Close editor"
                        )
                    }
                },
                actions = {
                    TextButton(
                        onClick = attemptSave,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("editor_top_save_button")
                    ) {
                        Text(
                            text = "Save",
                            style = MaterialTheme.typography.titleMedium,
                            color = PeacockTealPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        bottomBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 10.dp,
                tonalElevation = 3.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .imePadding()
                ) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.7f))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 560.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            OutlinedButton(
                                onClick = onDismiss,
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 52.dp)
                                    .testTag("editor_cancel_button"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text("Cancel")
                            }
                            Button(
                                onClick = attemptSave,
                                modifier = Modifier
                                    .weight(1.5f)
                                    .heightIn(min = 52.dp)
                                    .testTag("editor_save_button"),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = PeacockTealPrimary)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = confirmButtonText,
                                    style = MaterialTheme.typography.titleMedium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 560.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Protected, Uneditable Auto-Generated ID Banner
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("editor_protected_id_badge"),
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Lock,
                            contentDescription = "Protected item ID",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Item ID: #$protectedId",
                                style = MaterialTheme.typography.titleMedium,
                                fontFamily = JetBrainsMonoFontFamily,
                                color = DeepIndigoInk
                            )
                            Text(
                                text = if (isNewItem) {
                                    "Auto-generated & protected (read-only)"
                                } else {
                                    "Protected ID — cannot be edited"
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // Item Name Field
                OutlinedTextField(
                    value = nameText,
                    onValueChange = { input ->
                        nameText = input.take(60)
                        if (showBlankNameError && input.isNotBlank()) {
                            showBlankNameError = false
                        }
                    },
                    label = { Text("Item Name (e.g., Paper Rocket, Chidiya)") },
                    isError = showBlankNameError,
                    supportingText = if (showBlankNameError) {
                        { Text("Please enter a name for this item.") }
                    } else {
                        null
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("editor_name_input")
                )

                // Can Fly / Cannot Fly Selector
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Flying Rule",
                        style = MaterialTheme.typography.titleMedium,
                        color = DeepIndigoInk
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        FlyChoiceTile(
                            modifier = Modifier
                                .weight(1f)
                                .testTag("editor_can_fly_option"),
                            label = "Can Fly",
                            icon = Icons.Rounded.Flight,
                            selected = canFly,
                            activeColor = PeacockTealPrimary,
                            onClick = { canFly = true }
                        )
                        FlyChoiceTile(
                            modifier = Modifier
                                .weight(1f)
                                .testTag("editor_cannot_fly_option"),
                            label = "Cannot Fly",
                            icon = Icons.Rounded.Block,
                            selected = !canFly,
                            activeColor = MarigoldAmberSecondary,
                            onClick = { canFly = false }
                        )
                    }
                }

                // Category Quick Picker
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Category",
                        style = MaterialTheme.typography.titleMedium,
                        color = DeepIndigoInk
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        availableCategories.forEach { categoryOption ->
                            val isSelected = selectedCategory.equals(categoryOption, ignoreCase = true)
                            FilterChip(
                                selected = isSelected,
                                onClick = { selectedCategory = categoryOption },
                                label = { Text(categoryOption) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = PeacockTealContainer,
                                    selectedLabelColor = OnPeacockTealContainer
                                )
                            )
                        }
                    }
                }

                // Visual Icon Type Picker (with "Others" right at the top!)
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    val previewTint = GameVectorIcons.getCategoryAccentColor(selectedCategory)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Icon Type",
                                style = MaterialTheme.typography.titleMedium,
                                color = DeepIndigoInk
                            )
                            Text(
                                text = "Not sure? Pick \"Others\" for a neutral icon.",
                                style = MaterialTheme.typography.bodyMedium,
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = previewTint.copy(alpha = 0.14f),
                            border = BorderStroke(1.dp, previewTint.copy(alpha = 0.4f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = GameVectorIcons.getIconForType(selectedIconType),
                                    contentDescription = null,
                                    tint = previewTint,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = GameVectorIcons.getLabelForIconType(selectedIconType),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = DeepIndigoInk
                                )
                            }
                        }
                    }

                    // Common Category Icons at top for quick selection (Utensil, Tool, Building, Vehicle, etc.)
                    val commonIconRows = remember { GameVectorIcons.commonCategoryIconOptions.chunked(3) }
                    val specificIconRows = remember { GameVectorIcons.specificIconTypeOptions.chunked(3) }

                    Text(
                        text = "Common Category Icons",
                        style = MaterialTheme.typography.labelLarge,
                        color = PeacockTealPrimary,
                        modifier = Modifier.testTag("common_icons_section_header")
                    )

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        commonIconRows.forEach { rowOptions ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                rowOptions.forEach { option ->
                                    val isSelected = selectedIconType == option.key
                                    IconPickerCell(
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("icon_option_${option.key}"),
                                        option = option,
                                        selected = isSelected,
                                        tint = previewTint,
                                        onClick = { selectedIconType = option.key }
                                    )
                                }
                                repeat(3 - rowOptions.size) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 4.dp),
                        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)
                    )

                    Text(
                        text = "More Specific Icons",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.testTag("specific_icons_section_header")
                    )

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        specificIconRows.forEach { rowOptions ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                rowOptions.forEach { option ->
                                    val isSelected = selectedIconType == option.key
                                    IconPickerCell(
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("icon_option_${option.key}"),
                                        option = option,
                                        selected = isSelected,
                                        tint = previewTint,
                                        onClick = { selectedIconType = option.key }
                                    )
                                }
                                repeat(3 - rowOptions.size) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun FlyChoiceTile(
    modifier: Modifier = Modifier,
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    selected: Boolean,
    activeColor: Color,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier
            .heightIn(min = 52.dp)
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        color = if (selected) activeColor else MaterialTheme.colorScheme.surfaceVariant,
        border = if (selected) {
            BorderStroke(2.dp, activeColor)
        } else {
            BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
        }
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (selected) Color.White else DeepIndigoInk,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.titleMedium,
                fontSize = 14.sp,
                color = if (selected) Color.White else DeepIndigoInk
            )
        }
    }
}

@Composable
private fun IconPickerCell(
    modifier: Modifier = Modifier,
    option: IconTypeOption,
    selected: Boolean,
    tint: Color,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier
            .heightIn(min = 66.dp)
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        color = if (selected) PeacockTealPrimary else MaterialTheme.colorScheme.surfaceVariant,
        border = if (selected) {
            BorderStroke(2.dp, PeacockTealPrimary)
        } else {
            BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
        }
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = GameVectorIcons.getIconForType(option.key),
                contentDescription = option.label,
                tint = if (selected) Color.White else tint,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = option.label,
                style = MaterialTheme.typography.labelSmall,
                fontSize = 11.sp,
                color = if (selected) Color.White else DeepIndigoInk,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center
            )
        }
    }
}
