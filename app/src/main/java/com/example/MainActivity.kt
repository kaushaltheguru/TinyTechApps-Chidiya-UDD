package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ui.theme.ChidiyaUddTheme

/**
 * Single-activity entry point for the offline two-player Chidiya Udd Android game.
 *
 * Locked to portrait mode in AndroidManifest.xml and configured with edge-to-edge rendering.
 */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ChidiyaUddTheme {
                ChidiyaUddApp()
            }
        }
    }
}

/**
 * Root Jetpack Compose navigation graph wiring Home, Split-Screen Gameplay, Settings, and Victory
 * to a shared [GameViewModel] instance.
 */
@Composable
fun ChidiyaUddApp(
    gameViewModel: GameViewModel = viewModel()
) {
    val navController = rememberNavController()
    val uiState by gameViewModel.uiState.collectAsStateWithLifecycle()

    NavHost(
        navController = navController,
        startDestination = ROUTE_HOME
    ) {
        composable(route = ROUTE_HOME) {
            HomeScreen(
                uiState = uiState,
                onSelectLayoutMode = { layoutMode ->
                    gameViewModel.updatePlayLayoutMode(layoutMode)
                },
                onStartGame = {
                    gameViewModel.startNewMatch()
                    navController.navigate(ROUTE_GAME) {
                        launchSingleTop = true
                    }
                },
                onOpenSettings = {
                    navController.navigate(ROUTE_SETTINGS) {
                        launchSingleTop = true
                    }
                },
                onOpenMatchHistory = {
                    navController.navigate(ROUTE_MATCH_HISTORY) {
                        launchSingleTop = true
                    }
                },
                onOpenPrivacyPolicy = {
                    navController.navigate(ROUTE_PRIVACY_POLICY) {
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(route = ROUTE_GAME) {
            GameScreen(
                uiState = uiState,
                onPlayerTap = { playerId ->
                    gameViewModel.onPlayerTap(playerId)
                },
                onToggleLayoutMode = {
                    gameViewModel.togglePlayLayoutMode()
                },
                onPauseGame = {
                    gameViewModel.pauseGame()
                },
                onResumeGame = {
                    gameViewModel.resumeGame()
                },
                onRestartMatch = {
                    gameViewModel.startNewMatch()
                },
                onOpenSettingsFromPause = {
                    navController.navigate(ROUTE_SETTINGS) {
                        launchSingleTop = true
                    }
                },
                onExitToHome = {
                    gameViewModel.exitMatchToHome()
                    navController.popBackStack(route = ROUTE_HOME, inclusive = false)
                },
                onNavigateToVictory = {
                    navController.navigate(ROUTE_VICTORY) {
                        popUpTo(ROUTE_GAME) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(route = ROUTE_SETTINGS) {
            SettingsScreen(
                uiState = uiState,
                onSaveSettings = {
                        roundTimerSeconds,
                        nonFlyingDismissSeconds,
                        secondPlayerWaitSeconds,
                        winningScore,
                        soundEnabled,
                        p1Name,
                        p2Name,
                        layoutMode ->
                    gameViewModel.updateSettings(
                        roundTimerSeconds = roundTimerSeconds,
                        nonFlyingDismissSeconds = nonFlyingDismissSeconds,
                        secondPlayerWaitSeconds = secondPlayerWaitSeconds,
                        winningScore = winningScore,
                        soundAndHapticsEnabled = soundEnabled,
                        playerOneName = p1Name,
                        playerTwoName = p2Name,
                        playLayoutMode = layoutMode
                    )
                },
                onOpenItemLibrary = {
                    navController.navigate(ROUTE_ITEM_LIBRARY) {
                        launchSingleTop = true
                    }
                },
                onOpenPrivacyPolicy = {
                    navController.navigate(ROUTE_PRIVACY_POLICY) {
                        launchSingleTop = true
                    }
                },
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(route = ROUTE_PRIVACY_POLICY) {
            PrivacyPolicyScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(route = ROUTE_MATCH_HISTORY) {
            MatchHistoryScreen(
                history = uiState.matchHistory,
                formatReactionTime = { durationMs ->
                    gameViewModel.formatReactionSeconds(durationMs)
                },
                onClearHistory = {
                    gameViewModel.clearMatchHistory()
                },
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(route = ROUTE_ITEM_LIBRARY) {
            ItemLibraryScreen(
                uiState = uiState,
                onAddItem = { name, category, iconType, canFly ->
                    gameViewModel.addLibraryItem(
                        name = name,
                        category = category,
                        iconType = iconType,
                        canFly = canFly
                    )
                },
                onUpdateItem = { id, name, category, iconType, canFly ->
                    gameViewModel.updateLibraryItem(
                        id = id,
                        name = name,
                        category = category,
                        iconType = iconType,
                        canFly = canFly
                    )
                },
                onDeleteItem = { id ->
                    gameViewModel.deleteLibraryItem(id)
                },
                onResetToOriginal = {
                    gameViewModel.resetLibraryToOriginal()
                },
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(route = ROUTE_VICTORY) {
            VictoryScreen(
                uiState = uiState,
                formatReactionTime = { durationMs ->
                    gameViewModel.formatReactionSeconds(durationMs)
                },
                onPlayAgain = {
                    gameViewModel.startNewMatch()
                    navController.navigate(ROUTE_GAME) {
                        popUpTo(ROUTE_VICTORY) { inclusive = true }
                        launchSingleTop = true
                    }
                },
                onBackToHome = {
                    gameViewModel.exitMatchToHome()
                    navController.popBackStack(route = ROUTE_HOME, inclusive = false)
                }
            )
        }
    }
}
