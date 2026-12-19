package com.example

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.HelpOutline
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Policy
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.ScreenRotation
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.StayCurrentLandscape
import androidx.compose.material.icons.rounded.StayCurrentPortrait
import androidx.compose.material.icons.rounded.Storage
import androidx.compose.material.icons.rounded.SwapVert
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material.icons.rounded.TrackChanges
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.CenterDividerAccent
import com.example.ui.theme.CenterDividerBackground
import com.example.ui.theme.DeepIndigoInk
import com.example.ui.theme.FeedbackNeutralSlate
import com.example.ui.theme.FeedbackSuccessGreen
import com.example.ui.theme.FeedbackWrongRed
import com.example.ui.theme.FestiveGoldTertiary
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.MarigoldAmberContainer
import com.example.ui.theme.MarigoldAmberSecondary
import com.example.ui.theme.OnMarigoldAmberContainer
import com.example.ui.theme.OnPeacockTealContainer
import com.example.ui.theme.PeacockTealContainer
import com.example.ui.theme.PeacockTealPrimary
import com.example.ui.theme.PlayerOneAccent
import com.example.ui.theme.PlayerOneTrack
import com.example.ui.theme.PlayerOneZoneBottom
import com.example.ui.theme.PlayerOneZoneTop
import com.example.ui.theme.PlayerTwoAccent
import com.example.ui.theme.PlayerTwoTrack
import com.example.ui.theme.PlayerTwoZoneBottom
import com.example.ui.theme.PlayerTwoZoneTop
import kotlin.math.roundToInt

// Unique Navigation Route Constants
const val ROUTE_HOME = "home"
const val ROUTE_GAME = "game"
const val ROUTE_SETTINGS = "settings"
const val ROUTE_VICTORY = "victory"

// =================================================================================================
// 1. HOME SCREEN
// =================================================================================================

/**
 * Festive landing screen for Chidiya Udd with hero artwork, seating mode selector
 * (Face-to-Face vs. Side-by-Side), "Start Game", "How to Play" dialog, and "Settings".
 */
@Composable
fun HomeScreen(
    uiState: GameUiState,
    onSelectLayoutMode: (PlayLayoutMode) -> Unit,
    onStartGame: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenMatchHistory: () -> Unit,
    onOpenPrivacyPolicy: () -> Unit
) {
    var showHowToPlayDialog by remember { mutableStateOf(false) }
    val isSideBySide = uiState.settings.playLayoutMode == PlayLayoutMode.SIDE_BY_SIDE

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier.widthIn(max = 560.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Offline Tabletop Pill Badge
                Surface(
                    shape = CircleShape,
                    color = PeacockTealContainer,
                    border = BorderStroke(1.dp, PeacockTealPrimary.copy(alpha = 0.25f))
                ) {
                    Text(
                        text = stringResource(id = R.string.home_badge_offline),
                        style = MaterialTheme.typography.labelLarge,
                        color = OnPeacockTealContainer,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Festive Hero Banner Illustration
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(184.dp),
                    shape = RoundedCornerShape(28.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_home_hero),
                        contentDescription = stringResource(id = R.string.cd_home_hero),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Main Title & Subtitle
                Text(
                    text = stringResource(id = R.string.app_name),
                    style = MaterialTheme.typography.displayLarge,
                    color = DeepIndigoInk,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = stringResource(id = R.string.home_subtitle),
                    style = MaterialTheme.typography.titleMedium,
                    color = MarigoldAmberSecondary,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(18.dp))

                // Match Setup Preview Card (Seating Mode + Players + Target + Timer)
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        SeatingModeSelectorRow(
                            selectedMode = uiState.settings.playLayoutMode,
                            onModeSelected = onSelectLayoutMode
                        )

                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            PlayerPreviewChip(
                                modifier = Modifier.weight(1f),
                                label = if (isSideBySide) "RIGHT SIDE" else "BOTTOM ZONE",
                                playerName = uiState.settings.playerOneName,
                                containerColor = PeacockTealContainer,
                                contentColor = OnPeacockTealContainer
                            )
                            PlayerPreviewChip(
                                modifier = Modifier.weight(1f),
                                label = if (isSideBySide) "LEFT SIDE" else "TOP ZONE (180°)",
                                playerName = uiState.settings.playerTwoName,
                                containerColor = MarigoldAmberContainer,
                                contentColor = OnMarigoldAmberContainer
                            )
                        }

                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            QuickConfigStat(
                                icon = Icons.Rounded.Timer,
                                label = "Round Timer",
                                value = "${uiState.settings.roundTimerSeconds}s"
                            )
                            QuickConfigStat(
                                icon = Icons.Rounded.EmojiEvents,
                                label = "Winning Score",
                                value = "${uiState.settings.winningScore} pts"
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Primary CTA: Start Game
                Button(
                    onClick = onStartGame,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 58.dp)
                        .testTag("start_game_button"),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PeacockTealPrimary,
                        contentColor = Color.White
                    ),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(26.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = stringResource(id = R.string.action_start_game),
                        style = MaterialTheme.typography.titleLarge
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Secondary Actions Row: How to Play & Settings
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    FilledTonalButton(
                        onClick = { showHowToPlayDialog = true },
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 54.dp)
                            .testTag("how_to_play_button"),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = MarigoldAmberContainer,
                            contentColor = OnMarigoldAmberContainer
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.HelpOutline,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(id = R.string.action_how_to_play),
                            style = MaterialTheme.typography.labelLarge
                        )
                    }

                    OutlinedButton(
                        onClick = onOpenSettings,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 54.dp)
                            .testTag("settings_button"),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.5.dp, PeacockTealPrimary)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Settings,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(id = R.string.action_settings),
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Last 10 Match History Action Button
                OutlinedButton(
                    onClick = onOpenMatchHistory,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 52.dp)
                        .testTag("match_history_button"),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.History,
                        contentDescription = null,
                        tint = DeepIndigoInk,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (uiState.matchHistory.isEmpty()) {
                            stringResource(id = R.string.action_match_history)
                        } else {
                            "${stringResource(id = R.string.action_match_history)} (${uiState.matchHistory.size})"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        color = DeepIndigoInk
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                // Subtle Privacy Policy Link for direct access from Home
                TextButton(
                    onClick = onOpenPrivacyPolicy,
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("home_privacy_policy_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Policy,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = stringResource(id = R.string.action_privacy_policy),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }

    if (showHowToPlayDialog) {
        HowToPlayDialog(onDismiss = { showHowToPlayDialog = false })
    }
}

@Composable
private fun PlayerPreviewChip(
    modifier: Modifier = Modifier,
    label: String,
    playerName: String,
    containerColor: Color,
    contentColor: Color
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = containerColor
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                fontSize = 10.sp,
                color = contentColor.copy(alpha = 0.75f)
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = playerName,
                style = MaterialTheme.typography.titleMedium,
                color = contentColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun QuickConfigStat(
    icon: ImageVector,
    label: String,
    value: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = PeacockTealPrimary,
            modifier = Modifier.size(20.dp)
        )
        Column {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                color = DeepIndigoInk
            )
        }
    }
}

@Composable
private fun HowToPlayDialog(
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        shape = RoundedCornerShape(24.dp),
        containerColor = MaterialTheme.colorScheme.surface,
        icon = {
            Icon(
                imageVector = Icons.Rounded.TouchApp,
                contentDescription = null,
                tint = PeacockTealPrimary,
                modifier = Modifier.size(32.dp)
            )
        },
        title = {
            Text(
                text = stringResource(id = R.string.how_to_play_title),
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center
            )
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                RuleStepItem(
                    number = "1",
                    title = "Pick Your Seating Mode",
                    description = "Play Face-to-Face across opposite ends of the phone (top rotated 180°), OR choose Side-by-Side and turn the phone sideways so two players sitting next to each other see a horizontal landscape layout."
                )
                RuleStepItem(
                    number = "2",
                    title = "Both Players Can Respond",
                    description = "Both players see the same item simultaneously. Even after one player taps, the other player still gets time to respond before the round resolves."
                )
                RuleStepItem(
                    number = "3",
                    title = "Mega Fast & Decimal-Second Scoring",
                    description = "On flying items: ≤0.1s = 20 pts, ≤0.2s = 18 pts, ≤0.3s = 15 pts (MEGA FAST!). After 0.3s, points drop smoothly by 0.1 per tenth of a second (e.g., 1.0s = 10, 1.8s = 9.2, 2.2s = 8.8) down to 1 pt."
                )
                RuleStepItem(
                    number = "4",
                    title = "Hold Steady on Non-Flyers",
                    description = "Do NOT tap if the item cannot fly! If only your opponent taps, you earn +10 pts. If both tap, nobody scores. Non-flying items auto-dismiss automatically (default 3s, configurable in Settings)."
                )
                RuleStepItem(
                    number = "5",
                    title = "Race to the Target Score",
                    description = "First player to reach or exceed the Winning Score (default 100 pts) wins! If both cross on the same round, the higher score wins."
                )
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                modifier = Modifier.testTag("how_to_play_got_it_button"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(text = "Got It!")
            }
        }
    )
}

@Composable
private fun RuleStepItem(
    number: String,
    title: String,
    description: String
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Surface(
            modifier = Modifier.size(26.dp),
            shape = CircleShape,
            color = PeacockTealPrimary
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = number,
                    style = MaterialTheme.typography.labelMedium,
                    color = Color.White
                )
            }
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = DeepIndigoInk
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

// =================================================================================================
// 2. SPLIT-SCREEN GAMEPLAY SCREEN
// =================================================================================================

/**
 * Core 50/50 split-screen gameplay arena supporting both seating modes:
 * - [PlayLayoutMode.FACE_TO_FACE]: Top half (Player 2) rotated 180°, Bottom half (Player 1) 0°.
 * - [PlayLayoutMode.SIDE_BY_SIDE]: Screen stays split 50/50 while BOTH halves' UI & vector icons
 *   rotate 90° clockwise into a horizontal/landscape layout for two side-by-side players.
 */
@Composable
fun GameScreen(
    uiState: GameUiState,
    onPlayerTap: (PlayerId) -> Unit,
    onToggleLayoutMode: () -> Unit,
    onPauseGame: () -> Unit,
    onResumeGame: () -> Unit,
    onRestartMatch: () -> Unit,
    onOpenSettingsFromPause: () -> Unit,
    onExitToHome: () -> Unit,
    onNavigateToVictory: () -> Unit
) {
    val hapticFeedback = LocalHapticFeedback.current
    val isSideBySide = uiState.settings.playLayoutMode == PlayLayoutMode.SIDE_BY_SIDE

    // Automatically transition to Victory screen as soon as a winner is crowned
    LaunchedEffect(uiState.phase) {
        if (uiState.phase == GamePhase.VICTORY) {
            onNavigateToVictory()
        }
    }

    // Intercept system Back press during gameplay to cleanly pause rather than discard the match
    BackHandler(enabled = true) {
        if (uiState.phase == GamePhase.PAUSED) {
            onResumeGame()
        } else {
            onPauseGame()
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            // ============================================================================
            // FIRST HALF: PLAYER 2 (TOP IN FACE-TO-FACE / LEFT IN SIDE-BY-SIDE LANDSCAPE)
            // ============================================================================
            val isPlayerTwoTapEnabled =
                uiState.phase == GamePhase.ACTIVE_ROUND && uiState.playerTwoTappedTimeMs == null

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(
                        if (isSideBySide) {
                            Brush.horizontalGradient(
                                colors = listOf(PlayerTwoZoneBottom, PlayerTwoZoneTop)
                            )
                        } else {
                            Brush.verticalGradient(
                                colors = listOf(PlayerTwoZoneBottom, PlayerTwoZoneTop)
                            )
                        }
                    )
                    .clickable(
                        enabled = isPlayerTwoTapEnabled,
                        onClickLabel = "Tap if item can fly",
                        onClick = {
                            if (uiState.settings.soundAndHapticsEnabled) {
                                hapticFeedback.performHapticFeedback(HapticFeedbackType.LongPress)
                            }
                            onPlayerTap(PlayerId.PLAYER_TWO)
                        }
                    )
                    // Protect physical top status bar/camera notch BEFORE rotating content
                    .statusBarsPadding()
                    .testTag("player_two_zone")
            ) {
                OrientedZoneContainer(
                    rotationDegrees = if (isSideBySide) 90f else 180f
                ) {
                    PlayerPlayZone(
                        modifier = Modifier.fillMaxSize(),
                        playerName = uiState.settings.playerTwoName,
                        playerScore = uiState.playerTwoScore,
                        targetScore = uiState.settings.winningScore,
                        currentItem = uiState.currentItem,
                        timerProgress = uiState.timerProgress,
                        remainingSecondsDisplay = uiState.remainingSecondsDisplay,
                        accentColor = PlayerTwoAccent,
                        progressTrackColor = PlayerTwoTrack,
                        tappedTimeDisplay = uiState.playerTwoTappedDisplay,
                        feedback = uiState.playerTwoFeedback
                    )
                }
            }

            // ============================================================================
            // CENTER DIVIDER BAR: ROTATE ICON + ROUND COUNTER + PAUSE / SETTINGS BUTTON
            // ============================================================================
            CenterDividerBar(
                roundNumber = uiState.currentRoundNumber,
                isSideBySide = isSideBySide,
                onToggleLayoutMode = onToggleLayoutMode,
                onPauseClicked = onPauseGame
            )

            // ============================================================================
            // SECOND HALF: PLAYER 1 (BOTTOM IN FACE-TO-FACE / RIGHT IN SIDE-BY-SIDE LANDSCAPE)
            // ============================================================================
            val isPlayerOneTapEnabled =
                uiState.phase == GamePhase.ACTIVE_ROUND && uiState.playerOneTappedTimeMs == null

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(
                        if (isSideBySide) {
                            Brush.horizontalGradient(
                                colors = listOf(PlayerOneZoneBottom, PlayerOneZoneTop)
                            )
                        } else {
                            Brush.verticalGradient(
                                colors = listOf(PlayerOneZoneTop, PlayerOneZoneBottom)
                            )
                        }
                    )
                    .clickable(
                        enabled = isPlayerOneTapEnabled,
                        onClickLabel = "Tap if item can fly",
                        onClick = {
                            if (uiState.settings.soundAndHapticsEnabled) {
                                hapticFeedback.performHapticFeedback(HapticFeedbackType.LongPress)
                            }
                            onPlayerTap(PlayerId.PLAYER_ONE)
                        }
                    )
                    // Protect physical bottom navigation bar/gesture pill
                    .navigationBarsPadding()
                    .testTag("player_one_zone")
            ) {
                OrientedZoneContainer(
                    rotationDegrees = if (isSideBySide) 90f else 0f
                ) {
                    PlayerPlayZone(
                        modifier = Modifier.fillMaxSize(),
                        playerName = uiState.settings.playerOneName,
                        playerScore = uiState.playerOneScore,
                        targetScore = uiState.settings.winningScore,
                        currentItem = uiState.currentItem,
                        timerProgress = uiState.timerProgress,
                        remainingSecondsDisplay = uiState.remainingSecondsDisplay,
                        accentColor = PlayerOneAccent,
                        progressTrackColor = PlayerOneTrack,
                        tappedTimeDisplay = uiState.playerOneTappedDisplay,
                        feedback = uiState.playerOneFeedback
                    )
                }
            }
        }

        // Pause / Options Modal Overlay
        if (uiState.phase == GamePhase.PAUSED) {
            PauseMatchDialog(
                playerOneName = uiState.settings.playerOneName,
                playerOneScore = uiState.playerOneScore,
                playerTwoName = uiState.settings.playerTwoName,
                playerTwoScore = uiState.playerTwoScore,
                onResume = onResumeGame,
                onOpenSettings = onOpenSettingsFromPause,
                onRestartMatch = onRestartMatch,
                onExitToHome = onExitToHome
            )
        }
    }
}

/**
 * Correctly swaps layout width and height when rotating a player half by 90° clockwise
 * for Side-by-Side horizontal/landscape play, ensuring crisp edge-to-edge layout without clipping.
 */
@Composable
private fun OrientedZoneContainer(
    rotationDegrees: Float,
    content: @Composable () -> Unit
) {
    if (rotationDegrees == 90f || rotationDegrees == -90f || rotationDegrees == 270f) {
        BoxWithConstraints(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .requiredSize(width = maxHeight, height = maxWidth)
                    .graphicsLayer { rotationZ = rotationDegrees }
            ) {
                content()
            }
        }
    } else {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer { rotationZ = rotationDegrees }
        ) {
            content()
        }
    }
}

/**
 * Renders an individual player's zone including score header, smooth countdown bar,
 * large native vector icon + item name card, and the 1.5-second inter-round feedback overlay.
 */
@Composable
private fun PlayerPlayZone(
    modifier: Modifier = Modifier,
    playerName: String,
    playerScore: Double,
    targetScore: Int,
    currentItem: GameItem?,
    timerProgress: Float,
    remainingSecondsDisplay: String,
    accentColor: Color,
    progressTrackColor: Color,
    tappedTimeDisplay: String?,
    feedback: PlayerFeedback?
) {
    Box(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Top Row inside player's view: Smooth Countdown Bar + Monospace Remaining Seconds
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = playerName,
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.Black.copy(alpha = 0.28f),
                        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.7f))
                    ) {
                        Text(
                            text = stringResource(
                                id = R.string.score_progress,
                                GameViewModel.formatScore(playerScore),
                                targetScore
                            ),
                            style = MaterialTheme.typography.titleMedium,
                            fontFamily = JetBrainsMonoFontFamily,
                            color = accentColor,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                        )
                    }
                }

                // Smooth LinearProgressIndicator animating at full Round Timer speed
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    LinearProgressIndicator(
                        progress = { timerProgress.coerceIn(0f, 1f) },
                        modifier = Modifier
                            .weight(1f)
                            .height(10.dp)
                            .clip(CircleShape),
                        color = accentColor,
                        trackColor = progressTrackColor,
                        strokeCap = StrokeCap.Round
                    )
                    Text(
                        text = remainingSecondsDisplay,
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White.copy(alpha = 0.92f)
                    )
                }
            }

            // Centerpiece Active Item Display: Crisp Vector Icon + Large Legible Name
            if (currentItem != null) {
                val categoryTint = GameVectorIcons.getCategoryAccentColor(currentItem.category)
                val iconVector = GameVectorIcons.getIconForType(currentItem.iconType)

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 420.dp),
                    shape = RoundedCornerShape(26.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.96f)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        // Subtle category-tinted circular badge containing the large custom vector icon
                        Box(
                            modifier = Modifier
                                .size(84.dp)
                                .clip(CircleShape)
                                .background(categoryTint.copy(alpha = 0.14f))
                                .border(
                                    width = 2.dp,
                                    color = categoryTint.copy(alpha = 0.35f),
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = iconVector,
                                contentDescription = currentItem.name,
                                tint = categoryTint,
                                modifier = Modifier.size(54.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = currentItem.name,
                            style = MaterialTheme.typography.headlineMedium,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Bold,
                            color = DeepIndigoInk,
                            textAlign = TextAlign.Center,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            // Bottom Action Prompt Strip (switches to neutral LOCKED IN badge once tapped so opponent isn't spoiled)
            val hasLockedIn = tappedTimeDisplay != null
            Surface(
                shape = CircleShape,
                color = if (hasLockedIn) accentColor else Color.Black.copy(alpha = 0.22f)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = if (hasLockedIn) Icons.Rounded.CheckCircle else Icons.Rounded.TouchApp,
                        contentDescription = null,
                        tint = if (hasLockedIn) DeepIndigoInk else accentColor,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = if (hasLockedIn) {
                            "LOCKED IN! $tappedTimeDisplay • Waiting..."
                        } else {
                            stringResource(id = R.string.tap_hint_fly)
                        },
                        style = MaterialTheme.typography.labelLarge,
                        fontSize = 13.sp,
                        color = if (hasLockedIn) DeepIndigoInk else Color.White
                    )
                }
            }
        }

        // 1.5-Second Animated Feedback Overlay with Mega Fast / Green / Red / Neutral Flash
        AnimatedVisibility(
            visible = feedback != null,
            enter = fadeIn() + scaleIn(
                initialScale = 0.92f,
                animationSpec = spring(stiffness = Spring.StiffnessMedium)
            ),
            exit = fadeOut()
        ) {
            if (feedback != null) {
                RoundFeedbackOverlay(feedback = feedback)
            }
        }
    }
}

@Composable
private fun RoundFeedbackOverlay(
    feedback: PlayerFeedback
) {
    val flashBackgroundColor = when (feedback.tone) {
        FeedbackTone.MEGA_FAST -> FeedbackSuccessGreen.copy(alpha = 0.96f)
        FeedbackTone.SUCCESS -> FeedbackSuccessGreen.copy(alpha = 0.92f)
        FeedbackTone.WRONG -> FeedbackWrongRed.copy(alpha = 0.93f)
        FeedbackTone.NEUTRAL -> FeedbackNeutralSlate.copy(alpha = 0.90f)
    }

    val statusIcon = when (feedback.tone) {
        FeedbackTone.MEGA_FAST -> Icons.Rounded.Bolt
        FeedbackTone.SUCCESS -> Icons.Rounded.CheckCircle
        FeedbackTone.WRONG -> Icons.Rounded.Cancel
        FeedbackTone.NEUTRAL -> Icons.Rounded.Timer
    }

    val iconTint = if (feedback.tone == FeedbackTone.MEGA_FAST) {
        FestiveGoldTertiary
    } else {
        Color.White
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(flashBackgroundColor)
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = statusIcon,
                contentDescription = feedback.headline,
                tint = iconTint,
                modifier = Modifier.size(if (feedback.tone == FeedbackTone.MEGA_FAST) 64.dp else 56.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = feedback.headline,
                style = MaterialTheme.typography.headlineMedium,
                color = if (feedback.tone == FeedbackTone.MEGA_FAST) FestiveGoldTertiary else Color.White,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = feedback.subtext,
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White.copy(alpha = 0.94f),
                textAlign = TextAlign.Center
            )
        }
    }
}

/**
 * Thin high-contrast center strip separating both player halves,
 * displaying the live Round Counter and a 48dp+ Pause/Settings control.
 * Automatically rotates its controls 90° clockwise when in Side-by-Side landscape mode.
 */
@Composable
private fun CenterDividerBar(
    roundNumber: Int,
    isSideBySide: Boolean,
    onToggleLayoutMode: () -> Unit,
    onPauseClicked: () -> Unit
) {
    val itemRotation = if (isSideBySide) 90f else 0f

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(if (isSideBySide) 60.dp else 56.dp),
        color = CenterDividerBackground,
        shadowElevation = 6.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Left (or Bottom in Side-by-Side): Portrait / Landscape live rotation icon button
            IconButton(
                onClick = onToggleLayoutMode,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .graphicsLayer { rotationZ = itemRotation }
                    .testTag("mid_screen_rotate_button")
            ) {
                Icon(
                    imageVector = if (isSideBySide) {
                        Icons.Rounded.StayCurrentPortrait
                    } else {
                        Icons.Rounded.StayCurrentLandscape
                    },
                    contentDescription = if (isSideBySide) {
                        stringResource(id = R.string.cd_switch_portrait_mode)
                    } else {
                        stringResource(id = R.string.cd_switch_landscape_mode)
                    },
                    tint = CenterDividerAccent,
                    modifier = Modifier.size(25.dp)
                )
            }

            // Center: Crisp Round Counter Badge (compact vertical stack when rotated 90° so it never clips)
            Surface(
                shape = if (isSideBySide) RoundedCornerShape(12.dp) else CircleShape,
                color = CenterDividerAccent.copy(alpha = 0.18f),
                border = BorderStroke(1.dp, CenterDividerAccent),
                modifier = Modifier.graphicsLayer { rotationZ = itemRotation }
            ) {
                if (isSideBySide) {
                    Column(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "RND",
                            style = MaterialTheme.typography.labelMedium,
                            fontSize = 9.sp,
                            color = CenterDividerAccent.copy(alpha = 0.85f)
                        )
                        Text(
                            text = "$roundNumber",
                            style = MaterialTheme.typography.labelLarge,
                            fontFamily = JetBrainsMonoFontFamily,
                            color = CenterDividerAccent
                        )
                    }
                } else {
                    Text(
                        text = stringResource(id = R.string.round_label, roundNumber),
                        style = MaterialTheme.typography.labelLarge,
                        fontFamily = JetBrainsMonoFontFamily,
                        color = CenterDividerAccent,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                    )
                }
            }

            // Right (or Top in Side-by-Side): Pause & Settings IconButton (guaranteed 48dp touch target)
            IconButton(
                onClick = onPauseClicked,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .graphicsLayer { rotationZ = itemRotation }
                    .testTag("pause_settings_button")
            ) {
                Icon(
                    imageVector = Icons.Rounded.Pause,
                    contentDescription = stringResource(id = R.string.cd_pause_button),
                    tint = Color.White,
                    modifier = Modifier.size(26.dp)
                )
            }
        }
    }
}

@Composable
private fun PauseMatchDialog(
    playerOneName: String,
    playerOneScore: Double,
    playerTwoName: String,
    playerTwoScore: Double,
    onResume: () -> Unit,
    onOpenSettings: () -> Unit,
    onRestartMatch: () -> Unit,
    onExitToHome: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onResume,
        shape = RoundedCornerShape(24.dp),
        containerColor = MaterialTheme.colorScheme.surface,
        title = {
            Text(
                text = stringResource(id = R.string.pause_title),
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Current Scoreboard Summary
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ScoreMiniPill(
                        modifier = Modifier.weight(1f),
                        name = playerOneName,
                        score = playerOneScore,
                        containerColor = PeacockTealContainer,
                        contentColor = OnPeacockTealContainer
                    )
                    ScoreMiniPill(
                        modifier = Modifier.weight(1f),
                        name = playerTwoName,
                        score = playerTwoScore,
                        containerColor = MarigoldAmberContainer,
                        contentColor = OnMarigoldAmberContainer
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Button(
                    onClick = onResume,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 50.dp)
                        .testTag("resume_game_button"),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = stringResource(id = R.string.action_resume))
                }

                FilledTonalButton(
                    onClick = onOpenSettings,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag("pause_open_settings_button"),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(Icons.Rounded.Settings, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = stringResource(id = R.string.action_settings))
                }

                OutlinedButton(
                    onClick = onRestartMatch,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag("restart_match_button"),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(Icons.Rounded.Refresh, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = stringResource(id = R.string.action_restart_match))
                }

                TextButton(
                    onClick = onExitToHome,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag("exit_to_home_button")
                ) {
                    Icon(Icons.Rounded.Home, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = stringResource(id = R.string.action_exit_match))
                }
            }
        },
        confirmButton = {}
    )
}

@Composable
private fun ScoreMiniPill(
    modifier: Modifier = Modifier,
    name: String,
    score: Double,
    containerColor: Color,
    contentColor: Color
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = containerColor
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = name,
                style = MaterialTheme.typography.bodyMedium,
                color = contentColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = "${GameViewModel.formatScore(score)} pts",
                style = MaterialTheme.typography.titleLarge,
                fontFamily = JetBrainsMonoFontFamily,
                color = contentColor
            )
        }
    }
}

// =================================================================================================
// 3. SETTINGS SCREEN
// =================================================================================================

/**
 * Offline Settings screen saved directly to SharedPreferences:
 * - Seating Layout Mode (Face-to-Face vs. Side-by-Side landscape)
 * - Round Timer slider (3..30 seconds, default 10)
 * - Winning Score slider (30..500 points, default 100)
 * - Sound Effects & Haptic Vibration toggle
 * - Player 1 & Player 2 custom names
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    uiState: GameUiState,
    onSaveSettings: (
        roundTimerSeconds: Int,
        nonFlyingDismissSeconds: Int,
        secondPlayerWaitSeconds: Int,
        winningScore: Int,
        soundAndHapticsEnabled: Boolean,
        playerOneName: String,
        playerTwoName: String,
        playLayoutMode: PlayLayoutMode
    ) -> Unit,
    onOpenItemLibrary: () -> Unit,
    onOpenPrivacyPolicy: () -> Unit,
    onNavigateBack: () -> Unit
) {
    val currentSettings = uiState.settings

    var timerSliderValue by remember(currentSettings.roundTimerSeconds) {
        mutableFloatStateOf(currentSettings.roundTimerSeconds.toFloat())
    }
    var nonFlyingDismissSliderValue by remember(currentSettings.nonFlyingDismissSeconds) {
        mutableFloatStateOf(currentSettings.nonFlyingDismissSeconds.toFloat())
    }
    var secondPlayerWaitSliderValue by remember(currentSettings.secondPlayerWaitSeconds) {
        mutableFloatStateOf(currentSettings.secondPlayerWaitSeconds.toFloat())
    }
    var winningScoreSliderValue by remember(currentSettings.winningScore) {
        mutableFloatStateOf(currentSettings.winningScore.toFloat())
    }
    var soundAndHapticsEnabled by remember(currentSettings.soundAndHapticsEnabled) {
        mutableStateOf(currentSettings.soundAndHapticsEnabled)
    }
    var playerOneNameText by remember(currentSettings.playerOneName) {
        mutableStateOf(currentSettings.playerOneName)
    }
    var playerTwoNameText by remember(currentSettings.playerTwoName) {
        mutableStateOf(currentSettings.playerTwoName)
    }
    var selectedLayoutMode by remember(currentSettings.playLayoutMode) {
        mutableStateOf(currentSettings.playLayoutMode)
    }

    val saveCurrentSettings = {
        onSaveSettings(
            timerSliderValue.roundToInt(),
            nonFlyingDismissSliderValue.roundToInt(),
            secondPlayerWaitSliderValue.roundToInt(),
            (winningScoreSliderValue / 10f).roundToInt() * 10,
            soundAndHapticsEnabled,
            playerOneNameText,
            playerTwoNameText,
            selectedLayoutMode
        )
    }

    val saveAndNavigateBack = {
        saveCurrentSettings()
        onNavigateBack()
    }

    BackHandler {
        saveAndNavigateBack()
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = stringResource(id = R.string.settings_title),
                        style = MaterialTheme.typography.headlineMedium
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = saveAndNavigateBack,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("settings_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = stringResource(id = R.string.cd_back_button)
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier.widthIn(max = 560.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Round Timer Card
                SettingsSectionCard(title = "Gameplay Rules") {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Round Timer",
                                style = MaterialTheme.typography.titleMedium,
                                color = DeepIndigoInk
                            )
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = PeacockTealContainer
                            ) {
                                Text(
                                    text = "${timerSliderValue.roundToInt()} sec",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontFamily = JetBrainsMonoFontFamily,
                                    color = OnPeacockTealContainer,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                        Text(
                            text = "Maximum time allowed for a flying item before the round ends.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Slider(
                            value = timerSliderValue,
                            onValueChange = { timerSliderValue = it },
                            valueRange = GameSettings.MIN_ROUND_TIMER_SECONDS.toFloat()..GameSettings.MAX_ROUND_TIMER_SECONDS.toFloat(),
                            steps = GameSettings.MAX_ROUND_TIMER_SECONDS - GameSettings.MIN_ROUND_TIMER_SECONDS - 1,
                            colors = SliderDefaults.colors(
                                thumbColor = PeacockTealPrimary,
                                activeTrackColor = PeacockTealPrimary
                            ),
                            modifier = Modifier.testTag("round_timer_slider")
                        )
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))

                    // Non-Flying Auto-Dismiss Timer (Default 3s)
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Non-Flying Auto-Dismiss",
                                style = MaterialTheme.typography.titleMedium,
                                color = DeepIndigoInk
                            )
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = PeacockTealContainer
                            ) {
                                Text(
                                    text = "${nonFlyingDismissSliderValue.roundToInt()} sec",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontFamily = JetBrainsMonoFontFamily,
                                    color = OnPeacockTealContainer,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                        Text(
                            text = "How quickly a non-flying object auto-skips if neither player taps (default 3s).",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Slider(
                            value = nonFlyingDismissSliderValue,
                            onValueChange = { nonFlyingDismissSliderValue = it },
                            valueRange = GameSettings.MIN_NON_FLYING_DISMISS_SECONDS.toFloat()..GameSettings.MAX_NON_FLYING_DISMISS_SECONDS.toFloat(),
                            steps = GameSettings.MAX_NON_FLYING_DISMISS_SECONDS - GameSettings.MIN_NON_FLYING_DISMISS_SECONDS - 1,
                            colors = SliderDefaults.colors(
                                thumbColor = PeacockTealPrimary,
                                activeTrackColor = PeacockTealPrimary
                            ),
                            modifier = Modifier.testTag("non_flying_dismiss_slider")
                        )
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))

                    // Second Player Response Wait Window (Default 3s)
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Wait for Second Player",
                                style = MaterialTheme.typography.titleMedium,
                                color = DeepIndigoInk
                            )
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MarigoldAmberContainer
                            ) {
                                Text(
                                    text = "${secondPlayerWaitSliderValue.roundToInt()} sec",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontFamily = JetBrainsMonoFontFamily,
                                    color = OnMarigoldAmberContainer,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                        Text(
                            text = "How long to wait for the second player after the first player taps (default 3s).",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Slider(
                            value = secondPlayerWaitSliderValue,
                            onValueChange = { secondPlayerWaitSliderValue = it },
                            valueRange = GameSettings.MIN_SECOND_PLAYER_WAIT_SECONDS.toFloat()..GameSettings.MAX_SECOND_PLAYER_WAIT_SECONDS.toFloat(),
                            steps = GameSettings.MAX_SECOND_PLAYER_WAIT_SECONDS - GameSettings.MIN_SECOND_PLAYER_WAIT_SECONDS - 1,
                            colors = SliderDefaults.colors(
                                thumbColor = MarigoldAmberSecondary,
                                activeTrackColor = MarigoldAmberSecondary
                            ),
                            modifier = Modifier.testTag("second_player_wait_slider")
                        )
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))

                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        val snappedWinningScore = ((winningScoreSliderValue / 10f).roundToInt() * 10)
                            .coerceIn(GameSettings.MIN_WINNING_SCORE, GameSettings.MAX_WINNING_SCORE)

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Target Winning Score",
                                style = MaterialTheme.typography.titleMedium,
                                color = DeepIndigoInk
                            )
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MarigoldAmberContainer
                            ) {
                                Text(
                                    text = "$snappedWinningScore pts",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontFamily = JetBrainsMonoFontFamily,
                                    color = OnMarigoldAmberContainer,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                        Text(
                            text = "First player to reach or pass this score wins the match.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Slider(
                            value = winningScoreSliderValue,
                            onValueChange = { winningScoreSliderValue = it },
                            valueRange = GameSettings.MIN_WINNING_SCORE.toFloat()..GameSettings.MAX_WINNING_SCORE.toFloat(),
                            steps = ((GameSettings.MAX_WINNING_SCORE - GameSettings.MIN_WINNING_SCORE) / 10) - 1,
                            colors = SliderDefaults.colors(
                                thumbColor = MarigoldAmberSecondary,
                                activeTrackColor = MarigoldAmberSecondary
                            ),
                            modifier = Modifier.testTag("winning_score_slider")
                        )
                    }
                }

                // Sound & Haptics Card
                SettingsSectionCard(title = "Audio & Tactile Feedback") {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Sound Effects & Haptics",
                                style = MaterialTheme.typography.titleMedium,
                                color = DeepIndigoInk
                            )
                            Text(
                                text = "Tone cues and vibration on taps, buzzers, and victory.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Switch(
                            checked = soundAndHapticsEnabled,
                            onCheckedChange = { soundAndHapticsEnabled = it },
                            modifier = Modifier.testTag("sound_haptics_switch")
                        )
                    }
                }

                // Seating Mode Card
                SettingsSectionCard(title = "Seating Layout Mode") {
                    Text(
                        text = "Choose how players sit around the phone. Both modes split the screen 50/50.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    SeatingModeSelectorRow(
                        selectedMode = selectedLayoutMode,
                        onModeSelected = { selectedLayoutMode = it }
                    )
                }

                // Player Names Card
                SettingsSectionCard(title = "Player Names") {
                    OutlinedTextField(
                        value = playerOneNameText,
                        onValueChange = { input -> playerOneNameText = input.take(18) },
                        label = { Text("Player 1 Name (Teal Zone)") },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("player_one_name_input")
                    )

                    OutlinedTextField(
                        value = playerTwoNameText,
                        onValueChange = { input -> playerTwoNameText = input.take(18) },
                        label = { Text("Player 2 Name (Amber Zone)") },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("player_two_name_input")
                    )
                }

                // Item Library (DB View) Card
                SettingsSectionCard(title = "Item Library (DB View)") {
                    val totalCount = uiState.libraryItems.size
                    val flyingCount = remember(uiState.libraryItems) {
                        uiState.libraryItems.count { it.canFly }
                    }
                    val nonFlyingCount = totalCount - flyingCount

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Offline Items Database",
                            style = MaterialTheme.typography.titleMedium,
                            color = DeepIndigoInk
                        )
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (uiState.isLibraryModified) {
                                MarigoldAmberContainer
                            } else {
                                PeacockTealContainer
                            }
                        ) {
                            Text(
                                text = "$totalCount items",
                                style = MaterialTheme.typography.labelLarge,
                                fontFamily = JetBrainsMonoFontFamily,
                                color = if (uiState.isLibraryModified) {
                                    OnMarigoldAmberContainer
                                } else {
                                    OnPeacockTealContainer
                                },
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Text(
                        text = "$flyingCount flying • $nonFlyingCount non-flying. Add your own items, edit or delete entries, or reset back to the original 600.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    FilledTonalButton(
                        onClick = {
                            saveCurrentSettings()
                            onOpenItemLibrary()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 52.dp)
                            .testTag("open_item_library_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = PeacockTealContainer,
                            contentColor = OnPeacockTealContainer
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Storage,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(id = R.string.action_open_item_library),
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }

                // Privacy & Legal Card
                SettingsSectionCard(title = "Privacy & Legal") {
                    Text(
                        text = "Chidiya Udd runs 100% offline with zero data collection, no ads, and no tracking. Review permissions and on-device storage details.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    OutlinedButton(
                        onClick = {
                            saveCurrentSettings()
                            onOpenPrivacyPolicy()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 52.dp)
                            .testTag("privacy_policy_button"),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, PeacockTealPrimary)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Policy,
                            contentDescription = null,
                            tint = PeacockTealPrimary,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(id = R.string.action_privacy_policy),
                            style = MaterialTheme.typography.titleMedium,
                            color = PeacockTealPrimary
                        )
                    }
                }

                // Primary Save Button
                Button(
                    onClick = saveAndNavigateBack,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 56.dp)
                        .testTag("save_settings_button"),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = PeacockTealPrimary)
                ) {
                    Text(
                        text = stringResource(id = R.string.action_save_settings),
                        style = MaterialTheme.typography.titleLarge
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun SeatingModeSelectorRow(
    selectedMode: PlayLayoutMode,
    onModeSelected: (PlayLayoutMode) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        SeatingModeOptionCard(
            modifier = Modifier
                .weight(1f)
                .testTag("mode_face_to_face_button"),
            title = "Face-to-Face",
            subtitle = "Opposite ends (180°)",
            icon = Icons.Rounded.SwapVert,
            selected = selectedMode == PlayLayoutMode.FACE_TO_FACE,
            onClick = { onModeSelected(PlayLayoutMode.FACE_TO_FACE) }
        )
        SeatingModeOptionCard(
            modifier = Modifier
                .weight(1f)
                .testTag("mode_side_by_side_button"),
            title = "Side-by-Side",
            subtitle = "Landscape (90°)",
            icon = Icons.Rounded.ScreenRotation,
            selected = selectedMode == PlayLayoutMode.SIDE_BY_SIDE,
            onClick = { onModeSelected(PlayLayoutMode.SIDE_BY_SIDE) }
        )
    }
}

@Composable
private fun SeatingModeOptionCard(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit
) {
    val containerColor = if (selected) PeacockTealPrimary else MaterialTheme.colorScheme.surfaceVariant
    val contentColor = if (selected) Color.White else DeepIndigoInk
    val subtitleColor = if (selected) Color.White.copy(alpha = 0.85f) else MaterialTheme.colorScheme.onSurfaceVariant

    Surface(
        modifier = modifier
            .heightIn(min = 64.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = containerColor,
        border = if (selected) {
            BorderStroke(2.dp, PeacockTealPrimary)
        } else {
            BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
        }
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = contentColor,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontSize = 14.sp,
                color = contentColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                fontSize = 11.sp,
                color = subtitleColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun SettingsSectionCard(
    title: String,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = title.uppercase(),
                style = MaterialTheme.typography.labelMedium,
                color = PeacockTealPrimary
            )
            content()
        }
    }
}

// =================================================================================================
// 4. VICTORY SCREEN
// =================================================================================================

/**
 * Celebratory Victory Screen presenting the match champion, final scores, fastest reaction time,
 * average tap speed, match accuracy percentage, and quick "Play Again" / "Back to Home" actions.
 */
@Composable
fun VictoryScreen(
    uiState: GameUiState,
    formatReactionTime: (Long) -> String,
    onPlayAgain: () -> Unit,
    onBackToHome: () -> Unit
) {
    BackHandler {
        onBackToHome()
    }

    val isPlayerOneWinner = uiState.winner != PlayerId.PLAYER_TWO
    val winnerName = if (isPlayerOneWinner) {
        uiState.settings.playerOneName
    } else {
        uiState.settings.playerTwoName
    }
    val winnerGradient = if (isPlayerOneWinner) {
        listOf(PlayerOneZoneTop, PlayerOneZoneBottom)
    } else {
        listOf(PlayerTwoZoneTop, PlayerTwoZoneBottom)
    }

    val stats = uiState.matchStats
    val fastestText = stats.fastestReactionTimeMs?.let { ms -> formatReactionTime(ms) } ?: "--"
    val averageText = stats.averageTapSpeedMs?.let { ms -> formatReactionTime(ms) } ?: "--"
    val accuracyText = "${stats.accuracyPercentage}%"

    // Gentle celebratory entrance scale for trophy badge
    var trophyVisible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { trophyVisible = true }
    val trophyScale by animateFloatAsState(
        targetValue = if (trophyVisible) 1f else 0.7f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "trophyScale"
    )

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier.widthIn(max = 560.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Champion Hero Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(28.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Brush.linearGradient(winnerGradient))
                            .padding(vertical = 28.dp, horizontal = 20.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Surface(
                                modifier = Modifier
                                    .size(84.dp)
                                    .graphicsLayer {
                                        scaleX = trophyScale
                                        scaleY = trophyScale
                                    },
                                shape = CircleShape,
                                color = FestiveGoldTertiary
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Rounded.EmojiEvents,
                                        contentDescription = stringResource(id = R.string.cd_trophy),
                                        tint = DeepIndigoInk,
                                        modifier = Modifier.size(48.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            Text(
                                text = "CHAMPION!",
                                style = MaterialTheme.typography.labelLarge,
                                fontFamily = JetBrainsMonoFontFamily,
                                color = FestiveGoldTertiary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "$winnerName Wins!",
                                style = MaterialTheme.typography.displayMedium,
                                color = Color.White,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Reached ${uiState.settings.winningScore} points in ${stats.totalRoundsPlayed} rounds",
                                style = MaterialTheme.typography.bodyLarge,
                                color = Color.White.copy(alpha = 0.9f),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // Final Scoreboard Side-by-Side
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    FinalPlayerScoreCard(
                        modifier = Modifier.weight(1f),
                        name = uiState.settings.playerOneName,
                        score = uiState.playerOneScore,
                        correctTaps = stats.playerOneCorrectTaps,
                        wrongTaps = stats.playerOneWrongTaps,
                        isWinner = isPlayerOneWinner,
                        containerColor = PeacockTealContainer,
                        accentColor = PeacockTealPrimary,
                        contentColor = OnPeacockTealContainer
                    )
                    FinalPlayerScoreCard(
                        modifier = Modifier.weight(1f),
                        name = uiState.settings.playerTwoName,
                        score = uiState.playerTwoScore,
                        correctTaps = stats.playerTwoCorrectTaps,
                        wrongTaps = stats.playerTwoWrongTaps,
                        isWinner = !isPlayerOneWinner,
                        containerColor = MarigoldAmberContainer,
                        accentColor = MarigoldAmberSecondary,
                        contentColor = OnMarigoldAmberContainer
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                // Match Analytics Grid: Fastest Reaction, Average Tap Speed, Accuracy %
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(
                            text = "MATCH HIGHLIGHTS",
                            style = MaterialTheme.typography.labelMedium,
                            color = PeacockTealPrimary
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            VictoryMetricTile(
                                modifier = Modifier.weight(1f),
                                icon = Icons.Rounded.Bolt,
                                label = "Fastest Tap",
                                value = fastestText,
                                tint = MarigoldAmberSecondary
                            )
                            VictoryMetricTile(
                                modifier = Modifier.weight(1f),
                                icon = Icons.Rounded.Speed,
                                label = "Avg Speed",
                                value = averageText,
                                tint = PeacockTealPrimary
                            )
                            VictoryMetricTile(
                                modifier = Modifier.weight(1f),
                                icon = Icons.Rounded.TrackChanges,
                                label = "Accuracy",
                                value = accuracyText,
                                tint = FeedbackSuccessGreen
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Play Again & Back to Home Actions
                Button(
                    onClick = onPlayAgain,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 58.dp)
                        .testTag("play_again_button"),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = PeacockTealPrimary),
                    contentPadding = PaddingValues(vertical = 14.dp)
                ) {
                    Icon(Icons.Rounded.Refresh, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = stringResource(id = R.string.action_play_again),
                        style = MaterialTheme.typography.titleLarge
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedButton(
                    onClick = onBackToHome,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 52.dp)
                        .testTag("victory_home_button"),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.5.dp, PeacockTealPrimary)
                ) {
                    Icon(Icons.Rounded.Home, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = stringResource(id = R.string.action_back_home),
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}

@Composable
private fun FinalPlayerScoreCard(
    modifier: Modifier = Modifier,
    name: String,
    score: Double,
    correctTaps: Int,
    wrongTaps: Int,
    isWinner: Boolean,
    containerColor: Color,
    accentColor: Color,
    contentColor: Color
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        color = containerColor,
        border = if (isWinner) BorderStroke(2.5.dp, accentColor) else null
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = name,
                style = MaterialTheme.typography.titleMedium,
                color = contentColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = GameViewModel.formatScore(score),
                style = MaterialTheme.typography.displayMedium,
                fontFamily = JetBrainsMonoFontFamily,
                color = accentColor
            )
            Text(
                text = "points",
                style = MaterialTheme.typography.bodyMedium,
                fontSize = 12.sp,
                color = contentColor.copy(alpha = 0.75f)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "$correctTaps hits • $wrongTaps traps",
                style = MaterialTheme.typography.labelMedium,
                fontSize = 11.sp,
                color = contentColor.copy(alpha = 0.85f)
            )
        }
    }
}

@Composable
private fun VictoryMetricTile(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    label: String,
    value: String,
    tint: Color
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = tint,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                fontFamily = JetBrainsMonoFontFamily,
                color = DeepIndigoInk,
                maxLines = 1
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                maxLines = 1
            )
        }
    }
}
