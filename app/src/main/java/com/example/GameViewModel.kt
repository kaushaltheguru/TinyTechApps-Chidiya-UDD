package com.example

import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import android.os.SystemClock
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.util.Locale
import kotlin.math.roundToInt

/**
 * Represents a single Pan-India Hinglish item loaded offline from assets/items.json.
 */
data class GameItem(
    val id: Int,
    val name: String,
    val category: String,
    val iconType: String,
    val canFly: Boolean
)

/**
 * Identifies the two seated players in the split-screen duel.
 */
enum class PlayerId {
    PLAYER_ONE,
    PLAYER_TWO
}

/**
 * Visual flash tone displayed during the 1.5-second inter-round feedback overlay.
 */
enum class FeedbackTone {
    MEGA_FAST,
    SUCCESS,
    WRONG,
    NEUTRAL
}

/**
 * Feedback message rendered inside an individual player's half between rounds.
 */
data class PlayerFeedback(
    val headline: String,
    val subtext: String,
    val tone: FeedbackTone
)

/**
 * Result of evaluating a flying-item tap against the tiered speed scoring table.
 */
data class FlyingScoreResult(
    val points: Double,
    val callout: String,
    val isMegaFast: Boolean
)

/**
 * Lifecycle phase of an active Chidiya Udd match.
 */
enum class GamePhase {
    IDLE,
    ACTIVE_ROUND,
    ROUND_FEEDBACK,
    PAUSED,
    VICTORY
}

/**
 * Seating layout mode for two-player play on a single phone.
 *
 * - [FACE_TO_FACE]: Players sit opposite each other at the top and bottom of the portrait phone
 *   (Player 2 top half rotated 180°, Player 1 bottom half upright 0°).
 * - [SIDE_BY_SIDE]: Players sit horizontally side-by-side with the phone turned sideways in
 *   landscape while keeping the exact 50/50 split (both halves' interface & icons rotated 90°).
 */
enum class PlayLayoutMode {
    FACE_TO_FACE,
    SIDE_BY_SIDE
}

/**
 * User-configurable settings persisted offline in SharedPreferences.
 */
data class GameSettings(
    val roundTimerSeconds: Int = DEFAULT_ROUND_TIMER_SECONDS,
    val nonFlyingDismissSeconds: Int = DEFAULT_NON_FLYING_DISMISS_SECONDS,
    val secondPlayerWaitSeconds: Int = DEFAULT_SECOND_PLAYER_WAIT_SECONDS,
    val winningScore: Int = DEFAULT_WINNING_SCORE,
    val soundAndHapticsEnabled: Boolean = true,
    val playerOneName: String = DEFAULT_PLAYER_ONE_NAME,
    val playerTwoName: String = DEFAULT_PLAYER_TWO_NAME,
    val playLayoutMode: PlayLayoutMode = PlayLayoutMode.FACE_TO_FACE
) {
    companion object {
        const val MIN_ROUND_TIMER_SECONDS = 3
        const val MAX_ROUND_TIMER_SECONDS = 30
        const val DEFAULT_ROUND_TIMER_SECONDS = 10

        const val MIN_NON_FLYING_DISMISS_SECONDS = 1
        const val MAX_NON_FLYING_DISMISS_SECONDS = 10
        const val DEFAULT_NON_FLYING_DISMISS_SECONDS = 3

        const val MIN_SECOND_PLAYER_WAIT_SECONDS = 1
        const val MAX_SECOND_PLAYER_WAIT_SECONDS = 10
        const val DEFAULT_SECOND_PLAYER_WAIT_SECONDS = 3

        const val MIN_WINNING_SCORE = 30
        const val MAX_WINNING_SCORE = 500
        const val DEFAULT_WINNING_SCORE = 100

        const val DEFAULT_PLAYER_ONE_NAME = "Player 1"
        const val DEFAULT_PLAYER_TWO_NAME = "Player 2"
    }
}

/**
 * Persisted summary of a completed match stored offline for the Last 10 Match History view.
 */
data class MatchHistoryEntry(
    val id: Long,
    val timestampMillis: Long,
    val playerOneName: String,
    val playerTwoName: String,
    val playerOneScore: Double,
    val playerTwoScore: Double,
    val winningScoreTarget: Int,
    val winnerName: String,
    val winnerPlayer: PlayerId,
    val totalRoundsPlayed: Int,
    val fastestReactionTimeMs: Long?,
    val accuracyPercentage: Int
)

/**
 * Aggregated match analytics shown on the celebratory Victory Screen.
 */
data class MatchStats(
    val totalRoundsPlayed: Int = 0,
    val fastestReactionTimeMs: Long? = null,
    val fastestReactionPlayer: PlayerId? = null,
    val allTapReactionTimesMs: List<Long> = emptyList(),
    val correctDecisions: Int = 0,
    val totalDecisions: Int = 0,
    val playerOneCorrectTaps: Int = 0,
    val playerOneWrongTaps: Int = 0,
    val playerTwoCorrectTaps: Int = 0,
    val playerTwoWrongTaps: Int = 0
) {
    /**
     * Average tap speed across all recorded taps in the match, or null if no taps occurred.
     */
    val averageTapSpeedMs: Long?
        get() = if (allTapReactionTimesMs.isEmpty()) {
            null
        } else {
            (allTapReactionTimesMs.sum().toDouble() / allTapReactionTimesMs.size.toDouble()).roundToInt().toLong()
        }

    /**
     * Overall match decision accuracy percentage (0..100).
     */
    val accuracyPercentage: Int
        get() = if (totalDecisions <= 0) {
            100
        } else {
            ((correctDecisions.toDouble() / totalDecisions.toDouble()) * 100.0).roundToInt().coerceIn(0, 100)
        }
}

/**
 * Immutable UI state exposed by [GameViewModel] via [StateFlow].
 */
data class GameUiState(
    val phase: GamePhase = GamePhase.IDLE,
    val settings: GameSettings = GameSettings(),
    val currentRoundNumber: Int = 0,
    val currentItem: GameItem? = null,
    val playerOneScore: Double = 0.0,
    val playerTwoScore: Double = 0.0,
    val timerProgress: Float = 1f,
    val remainingSecondsDisplay: String = "10.0s",
    val playerOneTappedTimeMs: Long? = null,
    val playerTwoTappedTimeMs: Long? = null,
    val playerOneTappedDisplay: String? = null,
    val playerTwoTappedDisplay: String? = null,
    val playerOneFeedback: PlayerFeedback? = null,
    val playerTwoFeedback: PlayerFeedback? = null,
    val winner: PlayerId? = null,
    val matchStats: MatchStats = MatchStats(),
    val libraryItems: List<GameItem> = emptyList(),
    val nextAutoGeneratedItemId: Int = 601,
    val isLibraryModified: Boolean = false,
    val matchHistory: List<MatchHistoryEntry> = emptyList()
)

/**
 * Core MVVM ViewModel managing the entire Chidiya Udd game loop, offline JSON dataset,
 * random card selection, tiered speed-based scoring, and high-precision timer.
 */
class GameViewModel(application: Application) : AndroidViewModel(application) {

    companion object {
        private const val PREFS_NAME = "chidiya_udd_offline_prefs"
        private const val KEY_ROUND_TIMER_SECONDS = "round_timer_seconds"
        private const val KEY_NON_FLYING_DISMISS_SECONDS = "non_flying_dismiss_seconds"
        private const val KEY_SECOND_PLAYER_WAIT_SECONDS = "second_player_wait_seconds"
        private const val KEY_WINNING_SCORE = "winning_score"
        private const val KEY_SOUND_HAPTICS_ENABLED = "sound_haptics_enabled"
        private const val KEY_PLAYER_ONE_NAME = "player_one_name"
        private const val KEY_PLAYER_TWO_NAME = "player_two_name"
        private const val KEY_PLAY_LAYOUT_MODE = "play_layout_mode"
        private const val KEY_MATCH_HISTORY_JSON = "match_history_json"
        private const val KEY_ICON_CATALOG_VERSION = "icon_catalog_version"
        private const val CURRENT_ICON_CATALOG_VERSION = 2

        private const val USER_LIBRARY_FILE_NAME = "user_items_library.json"
        private const val USER_LIBRARY_TEMP_FILE_NAME = "user_items_library.json.tmp"
        const val ORIGINAL_DATASET_COUNT = 600
        const val MAX_MATCH_HISTORY_COUNT = 10

        private const val ROUND_FEEDBACK_DURATION_MS = 1_500L
        private const val TIMER_TICK_INTERVAL_MS = 16L
        private const val WRONG_TAP_OPPONENT_BONUS_POINTS = 10.0

        private const val MEGA_FAST_TIER_1_MS = 100L
        private const val MEGA_FAST_TIER_2_MS = 200L
        private const val MEGA_FAST_TIER_3_MS = 300L
        private const val MEGA_FAST_TIER_1_POINTS = 20.0
        private const val MEGA_FAST_TIER_2_POINTS = 18.0
        private const val MEGA_FAST_TIER_3_POINTS = 15.0
        private const val STANDARD_DECIMAL_SCORE_BASE = 11.0
        private const val MIN_FLYING_TAP_POINTS = 1.0

        /**
         * Rounds any score value cleanly to 1 decimal place (tenths) to avoid binary
         * floating-point drift when summing decimal scores across rounds.
         */
        fun roundToOneDecimal(value: Double): Double {
            return (value * 10.0).roundToInt() / 10.0
        }

        /**
         * Formats a score to 1 decimal place when fractional (e.g. "9.2", "8.8"),
         * or as a clean whole number when exact (e.g. "0", "10", "20").
         */
        fun formatScore(score: Double): String {
            val tenths = (score * 10.0).roundToInt()
            return if (tenths % 10 == 0) {
                (tenths / 10).toString()
            } else {
                String.format(Locale.US, "%.1f", tenths / 10.0)
            }
        }

        /**
         * Computes the effective round end deadline in milliseconds:
         * - Before any player taps:
         *     - Flying items wait until the full [roundDurationMs].
         *     - Non-flying items auto-dismiss at `min(nonFlyingDismissMs, roundDurationMs)` (default 3s).
         * - Once the first player taps at [firstTapElapsedMs]:
         *     - Gives the second player exactly [secondPlayerWaitMs] (default 3s) to respond,
         *       capped at [roundDurationMs].
         */
        fun calculateEffectiveRoundEndMs(
            canFly: Boolean,
            roundDurationMs: Long,
            nonFlyingDismissMs: Long,
            secondPlayerWaitMs: Long,
            firstTapElapsedMs: Long?
        ): Long {
            val baseThresholdMs = if (canFly) {
                roundDurationMs
            } else {
                minOf(nonFlyingDismissMs, roundDurationMs)
            }
            return if (firstTapElapsedMs != null) {
                minOf(roundDurationMs, firstTapElapsedMs + secondPlayerWaitMs)
            } else {
                baseThresholdMs
            }
        }

        /**
         * Auto-generates the next strictly unique, immutable positive integer ID for a new library item.
         * Users cannot manually edit item IDs, preventing collisions with existing items.
         */
        fun generateNextItemId(existingItems: List<GameItem>): Int {
            val highestExistingId = existingItems.maxOfOrNull { item -> item.id } ?: 0
            return highestExistingId.coerceAtLeast(0) + 1
        }

        /**
         * Computes speed-based points with 1-decimal-place precision for a valid tap on a flying item:
         * - Within 0.1s (<= 100ms): 20 pts — MEGA FAST!
         * - Within 0.2s (<= 200ms): 18 pts — MEGA FAST!
         * - Within 0.3s (<= 300ms): 15 pts — MEGA FAST!
         * - After 0.3s: continuously decreases by 0.1 pts per 0.1s (`11.0 - seconds`), e.g.:
         *     1.0s -> 10.0, 1.8s -> 9.2, 2.0s -> 9.0, 2.2s -> 8.8, 3.0s -> 8.0, ..., floored at 1.0.
         */
        fun calculateFlyingTapScore(reactionTimeMs: Long): FlyingScoreResult {
            val safeMs = reactionTimeMs.coerceAtLeast(0L)
            return when {
                safeMs <= MEGA_FAST_TIER_1_MS -> FlyingScoreResult(
                    points = MEGA_FAST_TIER_1_POINTS,
                    callout = "MEGA FAST!",
                    isMegaFast = true
                )
                safeMs <= MEGA_FAST_TIER_2_MS -> FlyingScoreResult(
                    points = MEGA_FAST_TIER_2_POINTS,
                    callout = "MEGA FAST!",
                    isMegaFast = true
                )
                safeMs <= MEGA_FAST_TIER_3_MS -> FlyingScoreResult(
                    points = MEGA_FAST_TIER_3_POINTS,
                    callout = "MEGA FAST!",
                    isMegaFast = true
                )
                else -> {
                    val reactionSeconds = safeMs.toDouble() / 1000.0
                    val decimalPoints = roundToOneDecimal(STANDARD_DECIMAL_SCORE_BASE - reactionSeconds)
                        .coerceAtLeast(MIN_FLYING_TAP_POINTS)
                    val callout = when {
                        safeMs <= 1_000L -> "FAST TAP!"
                        safeMs <= 3_000L -> "GOOD TAP!"
                        else -> "GOT IT!"
                    }
                    FlyingScoreResult(
                        points = decimalPoints,
                        callout = callout,
                        isMegaFast = false
                    )
                }
            }
        }
    }

    private val sharedPreferences: SharedPreferences =
        application.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val soundManager: SoundManager = SoundManager(application)

    // Offline items loaded from customized local storage (if edited) or bundled assets/items.json
    private var allItems: List<GameItem> = emptyList()

    // Lock guarding atomic file writes/deletes to user_items_library.json on Dispatchers.IO
    private val libraryFileLock = Any()

    // Coroutine jobs and monotonic clock markers for accurate countdown & pause/resume
    private var countdownTimerJob: Job? = null
    private var feedbackTransitionJob: Job? = null
    private var roundStartElapsedRealtimeMs: Long = 0L
    private var elapsedBeforePauseMs: Long = 0L

    private val _uiState = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()

    init {
        val loadedSettings = loadSettingsFromPreferences()
        loadOfflineDataset(loadedSettings)
    }

    /**
     * Loads the active offline item library:
     * - If the user has added, edited, or deleted items locally, loads from internal storage
     *   (`user_items_library.json`).
     * - Otherwise loads the original 600 bundled items from `app/src/main/assets/items.json`.
     */
    private fun loadOfflineDataset(settings: GameSettings) {
        val userLibraryFile = getUserLibraryFile()
        val customLoadedItems = if (userLibraryFile.exists()) {
            try {
                parseItemsFromJsonString(userLibraryFile.readText())
            } catch (_: Exception) {
                emptyList()
            }
        } else {
            emptyList()
        }

        val isModified = customLoadedItems.isNotEmpty()
        allItems = if (isModified) {
            migrateBuiltInIconsIfNeeded(customLoadedItems)
        } else {
            sharedPreferences.edit()
                .putInt(KEY_ICON_CATALOG_VERSION, CURRENT_ICON_CATALOG_VERSION)
                .apply()
            parseItemsJsonFromAssets()
        }

        val savedHistory = loadMatchHistoryFromPreferences()

        _uiState.update { current ->
            current.copy(
                settings = settings,
                remainingSecondsDisplay = formatOneDecimalSeconds(settings.roundTimerSeconds * 1000L),
                libraryItems = allItems,
                nextAutoGeneratedItemId = generateNextItemId(allItems),
                isLibraryModified = isModified,
                matchHistory = savedHistory
            )
        }
    }

    private fun getUserLibraryFile(): File {
        return File(getApplication<Application>().filesDir, USER_LIBRARY_FILE_NAME)
    }

    private fun getUserLibraryTempFile(): File {
        return File(getApplication<Application>().filesDir, USER_LIBRARY_TEMP_FILE_NAME)
    }

    private fun parseItemsJsonFromAssets(): List<GameItem> {
        return try {
            val jsonText = getApplication<Application>()
                .assets
                .open("items.json")
                .bufferedReader()
                .use { reader -> reader.readText() }

            val parsed = parseItemsFromJsonString(jsonText)
            if (parsed.isNotEmpty()) parsed else fallbackEmergencyItems()
        } catch (_: Exception) {
            fallbackEmergencyItems()
        }
    }

    private fun parseItemsFromJsonString(jsonText: String): List<GameItem> {
        val jsonArray = JSONArray(jsonText)
        val resultList = ArrayList<GameItem>(jsonArray.length())

        for (index in 0 until jsonArray.length()) {
            val jsonObject = jsonArray.getJSONObject(index)
            resultList.add(
                GameItem(
                    id = jsonObject.getInt("id"),
                    name = jsonObject.getString("name"),
                    category = jsonObject.getString("category"),
                    iconType = jsonObject.getString("iconType"),
                    canFly = jsonObject.getBoolean("canFly")
                )
            )
        }
        return resultList
    }

    private fun serializeItemsToJsonString(items: List<GameItem>): String {
        val jsonArray = JSONArray()
        for (item in items) {
            val jsonObject = JSONObject().apply {
                put("id", item.id)
                put("name", item.name)
                put("category", item.category)
                put("iconType", item.iconType)
                put("canFly", item.canFly)
            }
            jsonArray.put(jsonObject)
        }
        return jsonArray.toString()
    }

    private fun persistLibrarySnapshotAsync(itemsSnapshot: List<GameItem>) {
        val serializedJson = serializeItemsToJsonString(itemsSnapshot)
        viewModelScope.launch(Dispatchers.IO) {
            synchronized(libraryFileLock) {
                try {
                    val tempFile = getUserLibraryTempFile()
                    val targetFile = getUserLibraryFile()
                    tempFile.writeText(serializedJson)
                    if (!tempFile.renameTo(targetFile)) {
                        targetFile.writeText(serializedJson)
                        tempFile.delete()
                    }
                } catch (_: Exception) {
                    // Fail silently if storage is temporarily unavailable; in-memory state stays intact
                }
            }
        }
    }

    /**
     * One-time upgrade for existing users who already saved a local `user_items_library.json`:
     * refreshes the [GameItem.iconType] for any unmodified built-in item (ID 1..600 whose name
     * still matches the bundled asset item) while keeping all user-created items and edits intact.
     */
    private fun migrateBuiltInIconsIfNeeded(savedItems: List<GameItem>): List<GameItem> {
        val savedVersion = sharedPreferences.getInt(KEY_ICON_CATALOG_VERSION, 1)
        if (savedVersion >= CURRENT_ICON_CATALOG_VERSION) {
            return savedItems
        }

        val bundledById = parseItemsJsonFromAssets().associateBy { item -> item.id }
        var anyIconUpdated = false
        val migratedItems = savedItems.map { item ->
            val bundledItem = bundledById[item.id]
            if (
                bundledItem != null &&
                bundledItem.name == item.name &&
                bundledItem.iconType != item.iconType
            ) {
                anyIconUpdated = true
                item.copy(iconType = bundledItem.iconType)
            } else {
                item
            }
        }

        sharedPreferences.edit()
            .putInt(KEY_ICON_CATALOG_VERSION, CURRENT_ICON_CATALOG_VERSION)
            .apply()

        if (anyIconUpdated) {
            persistLibrarySnapshotAsync(migratedItems)
        }
        return migratedItems
    }

    private fun fallbackEmergencyItems(): List<GameItem> {
        return listOf(
            GameItem(
                id = 1,
                name = "Chidiya (Sparrow)",
                category = "Bird",
                iconType = "songbird",
                canFly = true
            ),
            GameItem(
                id = 2,
                name = "Samosa",
                category = "Food",
                iconType = "samosa",
                canFly = false
            )
        )
    }

    // ============================================================================================
    // OFFLINE ITEM LIBRARY CRUD (PROTECTED AUTO-GENERATED IDs + RESET TO ORIGINAL 600)
    // ============================================================================================

    /**
     * Adds a brand-new user-created item to the offline library with a protected, auto-generated ID.
     *
     * @return the newly created [GameItem], or null if [name] is blank.
     */
    fun addLibraryItem(
        name: String,
        category: String,
        iconType: String,
        canFly: Boolean
    ): GameItem? {
        val sanitizedName = name.trim().take(60)
        if (sanitizedName.isEmpty()) {
            return null
        }

        val sanitizedCategory = category.trim().take(24).ifBlank { GameVectorIcons.CATEGORY_OTHER }
        val normalizedIconType = normalizeIconTypeKey(iconType)
        val autoGeneratedId = generateNextItemId(allItems)

        val createdItem = GameItem(
            id = autoGeneratedId,
            name = sanitizedName,
            category = sanitizedCategory,
            iconType = normalizedIconType,
            canFly = canFly
        )

        val updatedList = allItems + createdItem
        allItems = updatedList
        persistLibrarySnapshotAsync(updatedList)

        _uiState.update { current ->
            current.copy(
                libraryItems = updatedList,
                nextAutoGeneratedItemId = generateNextItemId(updatedList),
                isLibraryModified = true
            )
        }
        return createdItem
    }

    /**
     * Updates an existing item's editable fields while keeping its [id] strictly protected and immutable.
     *
     * @return true if the item was found and updated, false otherwise.
     */
    fun updateLibraryItem(
        id: Int,
        name: String,
        category: String,
        iconType: String,
        canFly: Boolean
    ): Boolean {
        val sanitizedName = name.trim().take(60)
        if (sanitizedName.isEmpty()) {
            return false
        }

        val itemIndex = allItems.indexOfFirst { item -> item.id == id }
        if (itemIndex == -1) {
            return false
        }

        val existingItem = allItems[itemIndex]
        val sanitizedCategory = category.trim().take(24).ifBlank { GameVectorIcons.CATEGORY_OTHER }
        val normalizedIconType = normalizeIconTypeKey(iconType)

        // ID is explicitly copied from existingItem so it can never be mutated
        val updatedItem = existingItem.copy(
            name = sanitizedName,
            category = sanitizedCategory,
            iconType = normalizedIconType,
            canFly = canFly
        )

        val updatedList = allItems.toMutableList().apply {
            this[itemIndex] = updatedItem
        }.toList()

        allItems = updatedList
        persistLibrarySnapshotAsync(updatedList)

        _uiState.update { current ->
            current.copy(
                libraryItems = updatedList,
                nextAutoGeneratedItemId = generateNextItemId(updatedList),
                isLibraryModified = true,
                currentItem = if (current.currentItem?.id == existingItem.id) {
                    updatedItem
                } else {
                    current.currentItem
                }
            )
        }
        return true
    }

    /**
     * Deletes an item by its [id]. Prevents deleting the final remaining item so gameplay
     * always has at least one playable card.
     *
     * @return true if deleted, false if not found or if only one item remains.
     */
    fun deleteLibraryItem(id: Int): Boolean {
        if (allItems.size <= 1) {
            return false
        }
        val exists = allItems.any { item -> item.id == id }
        if (!exists) {
            return false
        }

        val updatedList = allItems.filterNot { item -> item.id == id }
        allItems = updatedList
        persistLibrarySnapshotAsync(updatedList)

        _uiState.update { current ->
            current.copy(
                libraryItems = updatedList,
                nextAutoGeneratedItemId = generateNextItemId(updatedList),
                isLibraryModified = true
            )
        }
        return true
    }

    /**
     * Discards all local additions, edits, and deletions and restores the exact original 600 items
     * bundled in `assets/items.json` at the start of the game.
     *
     * @return the count of restored original items (600).
     */
    fun resetLibraryToOriginal(): Int {
        val originalItems = parseItemsJsonFromAssets()
        allItems = originalItems

        viewModelScope.launch(Dispatchers.IO) {
            synchronized(libraryFileLock) {
                try {
                    getUserLibraryFile().delete()
                    getUserLibraryTempFile().delete()
                } catch (_: Exception) {
                    // Safe to ignore if file does not exist
                }
            }
        }

        _uiState.update { current ->
            current.copy(
                libraryItems = originalItems,
                nextAutoGeneratedItemId = generateNextItemId(originalItems),
                isLibraryModified = false
            )
        }
        return originalItems.size
    }

    private fun normalizeIconTypeKey(iconType: String): String {
        val candidate = iconType.trim().lowercase()
        val isKnownKey = GameVectorIcons.allIconTypeOptions.any { option -> option.key == candidate }
        return if (isKnownKey) candidate else GameVectorIcons.ICON_TYPE_OTHERS
    }

    /**
     * Picks a random [GameItem] directly from the offline dataset (avoiding an immediate
     * back-to-back repeat of the previous round's card when multiple items exist).
     */
    private fun pickRandomItem(): GameItem {
        if (allItems.size <= 1) {
            return allItems.first()
        }
        val previousItemId = _uiState.value.currentItem?.id
        var chosenItem = allItems.random()
        while (chosenItem.id == previousItemId) {
            chosenItem = allItems.random()
        }
        return chosenItem
    }

    /**
     * Starts a brand new match from 0 - 0 and immediately launches Round 1.
     */
    fun startNewMatch() {
        cancelAllRoundJobs()
        _uiState.update { current ->
            current.copy(
                phase = GamePhase.ACTIVE_ROUND,
                currentRoundNumber = 0,
                currentItem = null,
                playerOneScore = 0.0,
                playerTwoScore = 0.0,
                playerOneTappedTimeMs = null,
                playerTwoTappedTimeMs = null,
                playerOneTappedDisplay = null,
                playerTwoTappedDisplay = null,
                playerOneFeedback = null,
                playerTwoFeedback = null,
                winner = null,
                matchStats = MatchStats()
            )
        }
        startNextRound()
    }

    /**
     * Picks a random item from the offline dataset and starts the high-precision countdown timer.
     */
    private fun startNextRound() {
        cancelAllRoundJobs()

        val nextItem = pickRandomItem()
        val settings = _uiState.value.settings
        val roundDurationMs = settings.roundTimerSeconds * 1000L

        roundStartElapsedRealtimeMs = SystemClock.elapsedRealtime()
        elapsedBeforePauseMs = 0L

        _uiState.update { current ->
            current.copy(
                phase = GamePhase.ACTIVE_ROUND,
                currentRoundNumber = current.currentRoundNumber + 1,
                currentItem = nextItem,
                timerProgress = 1f,
                remainingSecondsDisplay = formatOneDecimalSeconds(roundDurationMs),
                playerOneTappedTimeMs = null,
                playerTwoTappedTimeMs = null,
                playerOneTappedDisplay = null,
                playerTwoTappedDisplay = null,
                playerOneFeedback = null,
                playerTwoFeedback = null
            )
        }

        launchRoundCountdownLoop(activeItem = nextItem, roundDurationMs = roundDurationMs)
    }

    /**
     * Runs the 60fps countdown loop using [SystemClock.elapsedRealtime].
     *
     * IMPORTANT GAME RULES:
     * - For non-flying items (before any tap), auto-dismisses at `min(nonFlyingDismissSeconds, roundTimer)`.
     * - Once the first player taps, gives the second player `secondPlayerWaitSeconds` (default 3s)
     *   to respond (capped at the full round timer) before resolving the round.
     * - The [GameUiState.timerProgress] bar ALWAYS animates against the full [roundDurationMs]
     *   so players cannot distinguish flying vs. non-flying items from bar speed.
     */
    private fun launchRoundCountdownLoop(activeItem: GameItem, roundDurationMs: Long) {
        countdownTimerJob?.cancel()

        countdownTimerJob = viewModelScope.launch {
            while (true) {
                val nowElapsedMs = SystemClock.elapsedRealtime()
                val elapsedMs = (nowElapsedMs - roundStartElapsedRealtimeMs).coerceAtLeast(0L)

                // Always compute progress against the full configured roundDurationMs
                val remainingForBarMs = (roundDurationMs - elapsedMs).coerceAtLeast(0L)
                val barProgress = (remainingForBarMs.toFloat() / roundDurationMs.toFloat()).coerceIn(0f, 1f)

                _uiState.update { current ->
                    if (current.phase == GamePhase.ACTIVE_ROUND) {
                        current.copy(
                            timerProgress = barProgress,
                            remainingSecondsDisplay = formatOneDecimalSeconds(remainingForBarMs)
                        )
                    } else {
                        current
                    }
                }

                val liveState = _uiState.value
                val nonFlyingDismissMs = liveState.settings.nonFlyingDismissSeconds * 1000L
                val secondPlayerWaitMs = liveState.settings.secondPlayerWaitSeconds * 1000L
                val firstTapElapsedMs = listOfNotNull(
                    liveState.playerOneTappedTimeMs,
                    liveState.playerTwoTappedTimeMs
                ).minOrNull()

                val effectiveEndThresholdMs = calculateEffectiveRoundEndMs(
                    canFly = activeItem.canFly,
                    roundDurationMs = roundDurationMs,
                    nonFlyingDismissMs = nonFlyingDismissMs,
                    secondPlayerWaitMs = secondPlayerWaitMs,
                    firstTapElapsedMs = firstTapElapsedMs
                )

                if (elapsedMs >= effectiveEndThresholdMs) {
                    handleRoundTimerExpired(activeItem = activeItem)
                    break
                }

                delay(TIMER_TICK_INTERVAL_MS)
            }
        }
    }

    /**
     * Called immediately when either Player 1 or Player 2 taps their half of the screen.
     *
     * Even after the first player taps, the countdown continues so the OTHER player also has
     * time to respond. The round resolves immediately once BOTH players have tapped, or when
     * the round timer expires.
     */
    fun onPlayerTap(tappingPlayer: PlayerId) {
        val currentState = _uiState.value
        if (currentState.phase != GamePhase.ACTIVE_ROUND) {
            return
        }
        val activeItem = currentState.currentItem ?: return

        // Ignore duplicate taps from a player who already locked in their response this round
        if (tappingPlayer == PlayerId.PLAYER_ONE && currentState.playerOneTappedTimeMs != null) {
            return
        }
        if (tappingPlayer == PlayerId.PLAYER_TWO && currentState.playerTwoTappedTimeMs != null) {
            return
        }

        // Capture exact monotonic reaction time in milliseconds
        val tapTimestampMs = SystemClock.elapsedRealtime()
        val roundDurationMs = currentState.settings.roundTimerSeconds * 1000L
        val reactionTimeMs = (tapTimestampMs - roundStartElapsedRealtimeMs).coerceIn(0L, roundDurationMs)
        val formattedReactionTime = formatReactionSeconds(reactionTimeMs)

        // Neutral tactile tap confirmation so we do not spoil the item before the opponent responds
        soundManager.playTapFeedback(currentState.settings.soundAndHapticsEnabled)

        val updatedP1TapMs = if (tappingPlayer == PlayerId.PLAYER_ONE) {
            reactionTimeMs
        } else {
            currentState.playerOneTappedTimeMs
        }
        val updatedP2TapMs = if (tappingPlayer == PlayerId.PLAYER_TWO) {
            reactionTimeMs
        } else {
            currentState.playerTwoTappedTimeMs
        }

        _uiState.update { current ->
            current.copy(
                playerOneTappedTimeMs = updatedP1TapMs,
                playerTwoTappedTimeMs = updatedP2TapMs,
                playerOneTappedDisplay = if (tappingPlayer == PlayerId.PLAYER_ONE) {
                    formattedReactionTime
                } else {
                    current.playerOneTappedDisplay
                },
                playerTwoTappedDisplay = if (tappingPlayer == PlayerId.PLAYER_TWO) {
                    formattedReactionTime
                } else {
                    current.playerTwoTappedDisplay
                }
            )
        }

        // If BOTH players have now tapped, resolve the round immediately!
        if (updatedP1TapMs != null && updatedP2TapMs != null) {
            countdownTimerJob?.cancel()
            resolveCurrentRound(
                activeItem = activeItem,
                playerOneTapMs = updatedP1TapMs,
                playerTwoTapMs = updatedP2TapMs
            )
        }
    }

    /**
     * Handles round completion when the effective timer expires (with 0 or 1 player having tapped).
     */
    private fun handleRoundTimerExpired(activeItem: GameItem) {
        val currentState = _uiState.value
        if (currentState.phase != GamePhase.ACTIVE_ROUND) {
            return
        }
        resolveCurrentRound(
            activeItem = activeItem,
            playerOneTapMs = currentState.playerOneTappedTimeMs,
            playerTwoTapMs = currentState.playerTwoTappedTimeMs
        )
    }

    /**
     * Evaluates both players' responses simultaneously once both have tapped or the timer ends.
     */
    private fun resolveCurrentRound(
        activeItem: GameItem,
        playerOneTapMs: Long?,
        playerTwoTapMs: Long?
    ) {
        val currentState = _uiState.value
        if (currentState.phase != GamePhase.ACTIVE_ROUND) {
            return
        }

        val settings = currentState.settings
        val soundEnabled = settings.soundAndHapticsEnabled

        if (activeItem.canFly) {
            val p1Result = playerOneTapMs?.let { ms -> calculateFlyingTapScore(ms) }
            val p2Result = playerTwoTapMs?.let { ms -> calculateFlyingTapScore(ms) }

            val p1Points = p1Result?.points ?: 0.0
            val p2Points = p2Result?.points ?: 0.0

            val p1Feedback = buildFlyingPlayerFeedback(
                activeItem = activeItem,
                myTapMs = playerOneTapMs,
                myResult = p1Result,
                opponentName = settings.playerTwoName,
                opponentTapMs = playerTwoTapMs,
                opponentPoints = p2Points
            )
            val p2Feedback = buildFlyingPlayerFeedback(
                activeItem = activeItem,
                myTapMs = playerTwoTapMs,
                myResult = p2Result,
                opponentName = settings.playerOneName,
                opponentTapMs = playerOneTapMs,
                opponentPoints = p1Points
            )

            val updatedStats = recordFlyingRoundStats(
                existingStats = currentState.matchStats,
                playerOneTapMs = playerOneTapMs,
                playerTwoTapMs = playerTwoTapMs
            )

            if (p1Points > 0.0 || p2Points > 0.0) {
                soundManager.playCorrectDing(soundEnabled)
            } else {
                soundManager.playGoodHoldChime(soundEnabled)
            }

            enterRoundFeedbackPhase(
                updatedPlayerOneScore = roundToOneDecimal(currentState.playerOneScore + p1Points),
                updatedPlayerTwoScore = roundToOneDecimal(currentState.playerTwoScore + p2Points),
                playerOneFeedback = p1Feedback,
                playerTwoFeedback = p2Feedback,
                updatedStats = updatedStats
            )
        } else {
            // NON-FLYING ITEM: Evaluate all four outcomes (neither tapped, only P1, only P2, both tapped)
            val p1Tapped = playerOneTapMs != null
            val p2Tapped = playerTwoTapMs != null

            val p1PointsEarned: Double
            val p2PointsEarned: Double
            val p1Feedback: PlayerFeedback
            val p2Feedback: PlayerFeedback
            val bonusLabel = formatScore(WRONG_TAP_OPPONENT_BONUS_POINTS)

            when {
                !p1Tapped && !p2Tapped -> {
                    p1PointsEarned = 0.0
                    p2PointsEarned = 0.0
                    val holdFeedback = PlayerFeedback(
                        headline = "GOOD HOLD! It can't fly",
                        subtext = "Smart patience by both players (+0 pts)",
                        tone = FeedbackTone.SUCCESS
                    )
                    p1Feedback = holdFeedback
                    p2Feedback = holdFeedback
                    soundManager.playGoodHoldChime(soundEnabled)
                }

                p1Tapped && !p2Tapped -> {
                    p1PointsEarned = 0.0
                    p2PointsEarned = WRONG_TAP_OPPONENT_BONUS_POINTS
                    val p1TimeText = formatReactionSeconds(playerOneTapMs!!)
                    p1Feedback = PlayerFeedback(
                        headline = "WRONG! It can't fly",
                        subtext = "Tapped in $p1TimeText • ${settings.playerTwoName} gets +$bonusLabel pts",
                        tone = FeedbackTone.WRONG
                    )
                    p2Feedback = PlayerFeedback(
                        headline = "GOOD HOLD! (+$bonusLabel pts)",
                        subtext = "${settings.playerOneName} tapped on ${activeItem.name}!",
                        tone = FeedbackTone.SUCCESS
                    )
                    soundManager.playWrongBuzzer(soundEnabled)
                }

                !p1Tapped && p2Tapped -> {
                    p1PointsEarned = WRONG_TAP_OPPONENT_BONUS_POINTS
                    p2PointsEarned = 0.0
                    val p2TimeText = formatReactionSeconds(playerTwoTapMs!!)
                    p1Feedback = PlayerFeedback(
                        headline = "GOOD HOLD! (+$bonusLabel pts)",
                        subtext = "${settings.playerTwoName} tapped on ${activeItem.name}!",
                        tone = FeedbackTone.SUCCESS
                    )
                    p2Feedback = PlayerFeedback(
                        headline = "WRONG! It can't fly",
                        subtext = "Tapped in $p2TimeText • ${settings.playerOneName} gets +$bonusLabel pts",
                        tone = FeedbackTone.WRONG
                    )
                    soundManager.playWrongBuzzer(soundEnabled)
                }

                else -> {
                    // Both players mistakenly tapped a non-flying item -> 0 points to both
                    p1PointsEarned = 0.0
                    p2PointsEarned = 0.0
                    val p1TimeText = formatReactionSeconds(playerOneTapMs!!)
                    val p2TimeText = formatReactionSeconds(playerTwoTapMs!!)
                    p1Feedback = PlayerFeedback(
                        headline = "WRONG! It can't fly",
                        subtext = "Both tapped! ($p1TimeText) • No points awarded",
                        tone = FeedbackTone.WRONG
                    )
                    p2Feedback = PlayerFeedback(
                        headline = "WRONG! It can't fly",
                        subtext = "Both tapped! ($p2TimeText) • No points awarded",
                        tone = FeedbackTone.WRONG
                    )
                    soundManager.playWrongBuzzer(soundEnabled)
                }
            }

            val updatedStats = recordNonFlyingRoundStats(
                existingStats = currentState.matchStats,
                playerOneTapMs = playerOneTapMs,
                playerTwoTapMs = playerTwoTapMs
            )

            enterRoundFeedbackPhase(
                updatedPlayerOneScore = roundToOneDecimal(currentState.playerOneScore + p1PointsEarned),
                updatedPlayerTwoScore = roundToOneDecimal(currentState.playerTwoScore + p2PointsEarned),
                playerOneFeedback = p1Feedback,
                playerTwoFeedback = p2Feedback,
                updatedStats = updatedStats
            )
        }
    }

    private fun buildFlyingPlayerFeedback(
        activeItem: GameItem,
        myTapMs: Long?,
        myResult: FlyingScoreResult?,
        opponentName: String,
        opponentTapMs: Long?,
        opponentPoints: Double
    ): PlayerFeedback {
        val opponentPointsText = formatScore(opponentPoints)
        return if (myTapMs != null && myResult != null) {
            val myTimeText = formatReactionSeconds(myTapMs)
            val myPointsText = formatScore(myResult.points)
            val opponentSummary = if (opponentTapMs != null) {
                "$opponentName: ${formatReactionSeconds(opponentTapMs)} (+$opponentPointsText pts)"
            } else {
                "$opponentName missed (+0 pts)"
            }
            PlayerFeedback(
                headline = "${myResult.callout} $myTimeText (+$myPointsText pts)",
                subtext = "${activeItem.name} flies! • $opponentSummary",
                tone = if (myResult.isMegaFast) FeedbackTone.MEGA_FAST else FeedbackTone.SUCCESS
            )
        } else {
            val opponentSummary = if (opponentTapMs != null) {
                "$opponentName tapped in ${formatReactionSeconds(opponentTapMs)} (+$opponentPointsText pts)"
            } else {
                "${activeItem.name} CAN fly!"
            }
            PlayerFeedback(
                headline = if (opponentTapMs != null) "MISSED! (+0 pts)" else "TOO SLOW! (+0 pts)",
                subtext = opponentSummary,
                tone = FeedbackTone.NEUTRAL
            )
        }
    }

    /**
     * Shows the 1.5-second inter-round feedback overlay in both halves, then either
     * declares the match winner or automatically starts the next round.
     */
    private fun enterRoundFeedbackPhase(
        updatedPlayerOneScore: Double,
        updatedPlayerTwoScore: Double,
        playerOneFeedback: PlayerFeedback,
        playerTwoFeedback: PlayerFeedback,
        updatedStats: MatchStats
    ) {
        _uiState.update { current ->
            current.copy(
                phase = GamePhase.ROUND_FEEDBACK,
                playerOneScore = updatedPlayerOneScore,
                playerTwoScore = updatedPlayerTwoScore,
                playerOneFeedback = playerOneFeedback,
                playerTwoFeedback = playerTwoFeedback,
                matchStats = updatedStats
            )
        }

        feedbackTransitionJob?.cancel()
        feedbackTransitionJob = viewModelScope.launch {
            delay(ROUND_FEEDBACK_DURATION_MS)

            val stateAfterFeedback = _uiState.value
            if (stateAfterFeedback.phase != GamePhase.ROUND_FEEDBACK) {
                return@launch
            }

            val winningPlayer = determineMatchWinner(
                playerOneScore = stateAfterFeedback.playerOneScore,
                playerTwoScore = stateAfterFeedback.playerTwoScore,
                targetScore = stateAfterFeedback.settings.winningScore
            )

            if (winningPlayer != null) {
                completeMatchWithVictory(winningPlayer = winningPlayer)
            } else {
                startNextRound()
            }
        }
    }

    /**
     * Finalizes a completed match into [GamePhase.VICTORY], plays the victory fanfare,
     * and prepends the match summary to the persisted Last 10 Match History list.
     */
    private fun completeMatchWithVictory(winningPlayer: PlayerId) {
        val snapshot = _uiState.value
        soundManager.playVictoryFanfare(snapshot.settings.soundAndHapticsEnabled)

        val nowMillis = System.currentTimeMillis()
        val winnerName = if (winningPlayer == PlayerId.PLAYER_ONE) {
            snapshot.settings.playerOneName
        } else {
            snapshot.settings.playerTwoName
        }

        val historyEntry = MatchHistoryEntry(
            id = nowMillis,
            timestampMillis = nowMillis,
            playerOneName = snapshot.settings.playerOneName,
            playerTwoName = snapshot.settings.playerTwoName,
            playerOneScore = snapshot.playerOneScore,
            playerTwoScore = snapshot.playerTwoScore,
            winningScoreTarget = snapshot.settings.winningScore,
            winnerName = winnerName,
            winnerPlayer = winningPlayer,
            totalRoundsPlayed = snapshot.matchStats.totalRoundsPlayed,
            fastestReactionTimeMs = snapshot.matchStats.fastestReactionTimeMs,
            accuracyPercentage = snapshot.matchStats.accuracyPercentage
        )

        val updatedHistory = (listOf(historyEntry) + snapshot.matchHistory)
            .take(MAX_MATCH_HISTORY_COUNT)
        persistMatchHistoryToPreferences(updatedHistory)

        _uiState.update { current ->
            current.copy(
                phase = GamePhase.VICTORY,
                winner = winningPlayer,
                playerOneFeedback = null,
                playerTwoFeedback = null,
                matchHistory = updatedHistory
            )
        }
    }

    /**
     * Clears all saved entries from the offline Last 10 Match History list.
     */
    fun clearMatchHistory() {
        sharedPreferences.edit().remove(KEY_MATCH_HISTORY_JSON).apply()
        _uiState.update { current ->
            current.copy(matchHistory = emptyList())
        }
    }

    private fun persistMatchHistoryToPreferences(history: List<MatchHistoryEntry>) {
        val jsonArray = JSONArray()
        for (entry in history) {
            val obj = JSONObject().apply {
                put("id", entry.id)
                put("timestampMillis", entry.timestampMillis)
                put("playerOneName", entry.playerOneName)
                put("playerTwoName", entry.playerTwoName)
                put("playerOneScore", entry.playerOneScore)
                put("playerTwoScore", entry.playerTwoScore)
                put("winningScoreTarget", entry.winningScoreTarget)
                put("winnerName", entry.winnerName)
                put("winnerPlayer", entry.winnerPlayer.name)
                put("totalRoundsPlayed", entry.totalRoundsPlayed)
                if (entry.fastestReactionTimeMs != null) {
                    put("fastestReactionTimeMs", entry.fastestReactionTimeMs)
                }
                put("accuracyPercentage", entry.accuracyPercentage)
            }
            jsonArray.put(obj)
        }
        sharedPreferences.edit()
            .putString(KEY_MATCH_HISTORY_JSON, jsonArray.toString())
            .apply()
    }

    private fun loadMatchHistoryFromPreferences(): List<MatchHistoryEntry> {
        val rawJson = sharedPreferences.getString(KEY_MATCH_HISTORY_JSON, null) ?: return emptyList()
        return try {
            val jsonArray = JSONArray(rawJson)
            val parsed = ArrayList<MatchHistoryEntry>(jsonArray.length())
            for (index in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(index)
                val winnerPlayer = PlayerId.entries.firstOrNull {
                    it.name == obj.optString("winnerPlayer")
                } ?: PlayerId.PLAYER_ONE
                val fastestMs = if (obj.has("fastestReactionTimeMs") && !obj.isNull("fastestReactionTimeMs")) {
                    obj.getLong("fastestReactionTimeMs")
                } else {
                    null
                }
                parsed.add(
                    MatchHistoryEntry(
                        id = obj.optLong("id", obj.optLong("timestampMillis", index.toLong())),
                        timestampMillis = obj.optLong("timestampMillis", 0L),
                        playerOneName = obj.optString("playerOneName", GameSettings.DEFAULT_PLAYER_ONE_NAME),
                        playerTwoName = obj.optString("playerTwoName", GameSettings.DEFAULT_PLAYER_TWO_NAME),
                        playerOneScore = roundToOneDecimal(obj.optDouble("playerOneScore", 0.0)),
                        playerTwoScore = roundToOneDecimal(obj.optDouble("playerTwoScore", 0.0)),
                        winningScoreTarget = obj.optInt("winningScoreTarget", GameSettings.DEFAULT_WINNING_SCORE),
                        winnerName = obj.optString("winnerName", GameSettings.DEFAULT_PLAYER_ONE_NAME),
                        winnerPlayer = winnerPlayer,
                        totalRoundsPlayed = obj.optInt("totalRoundsPlayed", 0),
                        fastestReactionTimeMs = fastestMs,
                        accuracyPercentage = obj.optInt("accuracyPercentage", 100)
                    )
                )
            }
            parsed.take(MAX_MATCH_HISTORY_COUNT)
        } catch (_: Exception) {
            emptyList()
        }
    }

    /**
     * Determines if a player has won the match. If both players cross the target score in the
     * same round, the higher total score wins; if strictly tied, play continues to a tiebreaker round.
     */
    private fun determineMatchWinner(
        playerOneScore: Double,
        playerTwoScore: Double,
        targetScore: Int
    ): PlayerId? {
        val targetDouble = targetScore.toDouble()
        val p1Reached = playerOneScore >= targetDouble
        val p2Reached = playerTwoScore >= targetDouble
        return when {
            p1Reached && p2Reached -> when {
                playerOneScore > playerTwoScore -> PlayerId.PLAYER_ONE
                playerTwoScore > playerOneScore -> PlayerId.PLAYER_TWO
                else -> null
            }
            p1Reached -> PlayerId.PLAYER_ONE
            p2Reached -> PlayerId.PLAYER_TWO
            else -> null
        }
    }

    private fun recordFlyingRoundStats(
        existingStats: MatchStats,
        playerOneTapMs: Long?,
        playerTwoTapMs: Long?
    ): MatchStats {
        var fastestMs = existingStats.fastestReactionTimeMs
        var fastestPlayer = existingStats.fastestReactionPlayer
        val newTapTimes = ArrayList<Long>(2)
        var correctCount = 0

        if (playerOneTapMs != null) {
            newTapTimes.add(playerOneTapMs)
            correctCount += 1
            if (fastestMs == null || playerOneTapMs < fastestMs) {
                fastestMs = playerOneTapMs
                fastestPlayer = PlayerId.PLAYER_ONE
            }
        }
        if (playerTwoTapMs != null) {
            newTapTimes.add(playerTwoTapMs)
            correctCount += 1
            if (fastestMs == null || playerTwoTapMs < fastestMs) {
                fastestMs = playerTwoTapMs
                fastestPlayer = PlayerId.PLAYER_TWO
            }
        }

        return existingStats.copy(
            totalRoundsPlayed = existingStats.totalRoundsPlayed + 1,
            fastestReactionTimeMs = fastestMs,
            fastestReactionPlayer = fastestPlayer,
            allTapReactionTimesMs = existingStats.allTapReactionTimesMs + newTapTimes,
            correctDecisions = existingStats.correctDecisions + correctCount,
            totalDecisions = existingStats.totalDecisions + 2,
            playerOneCorrectTaps = existingStats.playerOneCorrectTaps + if (playerOneTapMs != null) 1 else 0,
            playerTwoCorrectTaps = existingStats.playerTwoCorrectTaps + if (playerTwoTapMs != null) 1 else 0
        )
    }

    private fun recordNonFlyingRoundStats(
        existingStats: MatchStats,
        playerOneTapMs: Long?,
        playerTwoTapMs: Long?
    ): MatchStats {
        val newTapTimes = ArrayList<Long>(2)
        if (playerOneTapMs != null) newTapTimes.add(playerOneTapMs)
        if (playerTwoTapMs != null) newTapTimes.add(playerTwoTapMs)

        val correctHolds = (if (playerOneTapMs == null) 1 else 0) + (if (playerTwoTapMs == null) 1 else 0)

        return existingStats.copy(
            totalRoundsPlayed = existingStats.totalRoundsPlayed + 1,
            allTapReactionTimesMs = existingStats.allTapReactionTimesMs + newTapTimes,
            correctDecisions = existingStats.correctDecisions + correctHolds,
            totalDecisions = existingStats.totalDecisions + 2,
            playerOneWrongTaps = existingStats.playerOneWrongTaps + if (playerOneTapMs != null) 1 else 0,
            playerTwoWrongTaps = existingStats.playerTwoWrongTaps + if (playerTwoTapMs != null) 1 else 0
        )
    }

    /**
     * Pauses an active round while preserving the exact elapsed milliseconds.
     */
    fun pauseGame() {
        val currentState = _uiState.value
        if (currentState.phase != GamePhase.ACTIVE_ROUND && currentState.phase != GamePhase.ROUND_FEEDBACK) {
            return
        }
        if (currentState.phase == GamePhase.ACTIVE_ROUND) {
            elapsedBeforePauseMs = (SystemClock.elapsedRealtime() - roundStartElapsedRealtimeMs)
                .coerceAtLeast(0L)
        }
        cancelAllRoundJobs()
        _uiState.update { current ->
            current.copy(phase = GamePhase.PAUSED)
        }
    }

    /**
     * Resumes a paused match from the exact saved countdown position (or advances if paused during feedback).
     */
    fun resumeGame() {
        val currentState = _uiState.value
        if (currentState.phase != GamePhase.PAUSED) {
            return
        }
        val activeItem = currentState.currentItem
        if (activeItem == null || currentState.playerOneFeedback != null) {
            // If paused while showing inter-round feedback, cleanly start the next round on resume
            val winningPlayer = determineMatchWinner(
                playerOneScore = currentState.playerOneScore,
                playerTwoScore = currentState.playerTwoScore,
                targetScore = currentState.settings.winningScore
            )
            if (winningPlayer != null) {
                completeMatchWithVictory(winningPlayer = winningPlayer)
            } else {
                startNextRound()
            }
            return
        }

        val roundDurationMs = currentState.settings.roundTimerSeconds * 1000L
        roundStartElapsedRealtimeMs = SystemClock.elapsedRealtime() - elapsedBeforePauseMs
        _uiState.update { current ->
            current.copy(phase = GamePhase.ACTIVE_ROUND)
        }
        launchRoundCountdownLoop(activeItem = activeItem, roundDurationMs = roundDurationMs)
    }

    /**
     * Stops the current match and returns state cleanly to [GamePhase.IDLE].
     */
    fun exitMatchToHome() {
        cancelAllRoundJobs()
        _uiState.update { current ->
            current.copy(
                phase = GamePhase.IDLE,
                playerOneFeedback = null,
                playerTwoFeedback = null
            )
        }
    }

    /**
     * Quickly switches between Face-to-Face (portrait) and Side-by-Side (landscape) modes
     * directly during gameplay without interrupting the active round or timer.
     */
    fun togglePlayLayoutMode() {
        val nextMode = if (_uiState.value.settings.playLayoutMode == PlayLayoutMode.FACE_TO_FACE) {
            PlayLayoutMode.SIDE_BY_SIDE
        } else {
            PlayLayoutMode.FACE_TO_FACE
        }
        updatePlayLayoutMode(nextMode)
    }

    /**
     * Quickly toggles between Face-to-Face and Side-by-Side seating modes and persists immediately.
     */
    fun updatePlayLayoutMode(layoutMode: PlayLayoutMode) {
        updateSettings(playLayoutMode = layoutMode)
    }

    /**
     * Persists updated user settings to SharedPreferences and updates reactive [uiState].
     */
    fun updateSettings(
        roundTimerSeconds: Int = _uiState.value.settings.roundTimerSeconds,
        nonFlyingDismissSeconds: Int = _uiState.value.settings.nonFlyingDismissSeconds,
        secondPlayerWaitSeconds: Int = _uiState.value.settings.secondPlayerWaitSeconds,
        winningScore: Int = _uiState.value.settings.winningScore,
        soundAndHapticsEnabled: Boolean = _uiState.value.settings.soundAndHapticsEnabled,
        playerOneName: String = _uiState.value.settings.playerOneName,
        playerTwoName: String = _uiState.value.settings.playerTwoName,
        playLayoutMode: PlayLayoutMode = _uiState.value.settings.playLayoutMode
    ) {
        val sanitizedTimer = roundTimerSeconds.coerceIn(
            GameSettings.MIN_ROUND_TIMER_SECONDS,
            GameSettings.MAX_ROUND_TIMER_SECONDS
        )
        val sanitizedNonFlyingDismiss = nonFlyingDismissSeconds.coerceIn(
            GameSettings.MIN_NON_FLYING_DISMISS_SECONDS,
            GameSettings.MAX_NON_FLYING_DISMISS_SECONDS
        )
        val sanitizedSecondPlayerWait = secondPlayerWaitSeconds.coerceIn(
            GameSettings.MIN_SECOND_PLAYER_WAIT_SECONDS,
            GameSettings.MAX_SECOND_PLAYER_WAIT_SECONDS
        )
        val sanitizedWinningScore = winningScore.coerceIn(
            GameSettings.MIN_WINNING_SCORE,
            GameSettings.MAX_WINNING_SCORE
        )
        val sanitizedP1Name = playerOneName.trim().take(18).ifBlank {
            GameSettings.DEFAULT_PLAYER_ONE_NAME
        }
        val sanitizedP2Name = playerTwoName.trim().take(18).ifBlank {
            GameSettings.DEFAULT_PLAYER_TWO_NAME
        }

        val updatedSettings = GameSettings(
            roundTimerSeconds = sanitizedTimer,
            nonFlyingDismissSeconds = sanitizedNonFlyingDismiss,
            secondPlayerWaitSeconds = sanitizedSecondPlayerWait,
            winningScore = sanitizedWinningScore,
            soundAndHapticsEnabled = soundAndHapticsEnabled,
            playerOneName = sanitizedP1Name,
            playerTwoName = sanitizedP2Name,
            playLayoutMode = playLayoutMode
        )

        sharedPreferences.edit()
            .putInt(KEY_ROUND_TIMER_SECONDS, updatedSettings.roundTimerSeconds)
            .putInt(KEY_NON_FLYING_DISMISS_SECONDS, updatedSettings.nonFlyingDismissSeconds)
            .putInt(KEY_SECOND_PLAYER_WAIT_SECONDS, updatedSettings.secondPlayerWaitSeconds)
            .putInt(KEY_WINNING_SCORE, updatedSettings.winningScore)
            .putBoolean(KEY_SOUND_HAPTICS_ENABLED, updatedSettings.soundAndHapticsEnabled)
            .putString(KEY_PLAYER_ONE_NAME, updatedSettings.playerOneName)
            .putString(KEY_PLAYER_TWO_NAME, updatedSettings.playerTwoName)
            .putString(KEY_PLAY_LAYOUT_MODE, updatedSettings.playLayoutMode.name)
            .apply()

        _uiState.update { current ->
            current.copy(
                settings = updatedSettings,
                remainingSecondsDisplay = if (current.phase == GamePhase.IDLE) {
                    formatOneDecimalSeconds(updatedSettings.roundTimerSeconds * 1000L)
                } else {
                    current.remainingSecondsDisplay
                }
            )
        }
    }

    private fun loadSettingsFromPreferences(): GameSettings {
        val timerSeconds = sharedPreferences.getInt(
            KEY_ROUND_TIMER_SECONDS,
            GameSettings.DEFAULT_ROUND_TIMER_SECONDS
        ).coerceIn(
            GameSettings.MIN_ROUND_TIMER_SECONDS,
            GameSettings.MAX_ROUND_TIMER_SECONDS
        )

        val nonFlyingDismissSeconds = sharedPreferences.getInt(
            KEY_NON_FLYING_DISMISS_SECONDS,
            GameSettings.DEFAULT_NON_FLYING_DISMISS_SECONDS
        ).coerceIn(
            GameSettings.MIN_NON_FLYING_DISMISS_SECONDS,
            GameSettings.MAX_NON_FLYING_DISMISS_SECONDS
        )

        val secondPlayerWaitSeconds = sharedPreferences.getInt(
            KEY_SECOND_PLAYER_WAIT_SECONDS,
            GameSettings.DEFAULT_SECOND_PLAYER_WAIT_SECONDS
        ).coerceIn(
            GameSettings.MIN_SECOND_PLAYER_WAIT_SECONDS,
            GameSettings.MAX_SECOND_PLAYER_WAIT_SECONDS
        )

        val winningScore = sharedPreferences.getInt(
            KEY_WINNING_SCORE,
            GameSettings.DEFAULT_WINNING_SCORE
        ).coerceIn(
            GameSettings.MIN_WINNING_SCORE,
            GameSettings.MAX_WINNING_SCORE
        )

        val soundEnabled = sharedPreferences.getBoolean(KEY_SOUND_HAPTICS_ENABLED, true)

        val playerOneName = sharedPreferences.getString(
            KEY_PLAYER_ONE_NAME,
            GameSettings.DEFAULT_PLAYER_ONE_NAME
        )?.ifBlank { GameSettings.DEFAULT_PLAYER_ONE_NAME } ?: GameSettings.DEFAULT_PLAYER_ONE_NAME

        val playerTwoName = sharedPreferences.getString(
            KEY_PLAYER_TWO_NAME,
            GameSettings.DEFAULT_PLAYER_TWO_NAME
        )?.ifBlank { GameSettings.DEFAULT_PLAYER_TWO_NAME } ?: GameSettings.DEFAULT_PLAYER_TWO_NAME

        val savedModeName = sharedPreferences.getString(
            KEY_PLAY_LAYOUT_MODE,
            PlayLayoutMode.FACE_TO_FACE.name
        )
        val playLayoutMode = PlayLayoutMode.entries.firstOrNull { mode ->
            mode.name == savedModeName
        } ?: PlayLayoutMode.FACE_TO_FACE

        return GameSettings(
            roundTimerSeconds = timerSeconds,
            nonFlyingDismissSeconds = nonFlyingDismissSeconds,
            secondPlayerWaitSeconds = secondPlayerWaitSeconds,
            winningScore = winningScore,
            soundAndHapticsEnabled = soundEnabled,
            playerOneName = playerOneName,
            playerTwoName = playerTwoName,
            playLayoutMode = playLayoutMode
        )
    }

    private fun cancelAllRoundJobs() {
        countdownTimerJob?.cancel()
        countdownTimerJob = null
        feedbackTransitionJob?.cancel()
        feedbackTransitionJob = null
    }

    fun formatReactionSeconds(durationMs: Long): String {
        return String.format(Locale.US, "%.2fs", durationMs.toDouble() / 1000.0)
    }

    private fun formatOneDecimalSeconds(durationMs: Long): String {
        return String.format(Locale.US, "%.1fs", durationMs.toDouble() / 1000.0)
    }

    override fun onCleared() {
        super.onCleared()
        cancelAllRoundJobs()
        soundManager.release()
    }
}
