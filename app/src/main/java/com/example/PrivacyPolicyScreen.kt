package com.example

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Block
import androidx.compose.material.icons.rounded.ChildCare
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.Policy
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Update
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material.icons.rounded.Vibration
import androidx.compose.material.icons.rounded.WifiOff
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.DeepIndigoInk
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.MarigoldAmberContainer
import com.example.ui.theme.MarigoldAmberSecondary
import com.example.ui.theme.OnMarigoldAmberContainer
import com.example.ui.theme.OnPeacockTealContainer
import com.example.ui.theme.PeacockTealContainer
import com.example.ui.theme.PeacockTealPrimary

// Navigation route constant for the offline Privacy Policy screen
const val ROUTE_PRIVACY_POLICY = "privacy_policy"

/**
 * 100% offline Privacy Policy screen clearly explaining Chidiya Udd's zero-collection
 * privacy practices, single normal permission (VIBRATE), local-only storage, and user
 * data controls.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrivacyPolicyScreen(
    onNavigateBack: () -> Unit
) {
    BackHandler {
        onNavigateBack()
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = stringResource(id = R.string.privacy_policy_title),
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
                            .testTag("privacy_policy_back_button")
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
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 600.dp)
                    .testTag("privacy_policy_list"),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Hero Privacy Promise Card
                item(key = "privacy_hero") {
                    PrivacyHeroCard(
                        appVersion = BuildConfig.VERSION_NAME
                    )
                }

                // Quick-Glance Summary Strip
                item(key = "privacy_highlights") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        PrivacyHighlightChip(
                            modifier = Modifier.weight(1f),
                            icon = Icons.Rounded.WifiOff,
                            label = "No Internet",
                            tint = PeacockTealPrimary,
                            containerColor = PeacockTealContainer,
                            contentColor = OnPeacockTealContainer
                        )
                        PrivacyHighlightChip(
                            modifier = Modifier.weight(1f),
                            icon = Icons.Rounded.Block,
                            label = "No Ads or\nTrackers",
                            tint = MarigoldAmberSecondary,
                            containerColor = MarigoldAmberContainer,
                            contentColor = OnMarigoldAmberContainer
                        )
                        PrivacyHighlightChip(
                            modifier = Modifier.weight(1f),
                            icon = Icons.Rounded.PhoneAndroid,
                            label = "On-Device\nOnly",
                            tint = PeacockTealPrimary,
                            containerColor = PeacockTealContainer,
                            contentColor = OnPeacockTealContainer
                        )
                    }
                }

                // 1. Data Collection
                item(key = "section_collection") {
                    PolicySectionCard(
                        icon = Icons.Rounded.Shield,
                        iconTint = PeacockTealPrimary,
                        iconContainer = PeacockTealContainer,
                        title = "1. No Data Collection",
                        body = "Chidiya Udd is designed as a 100% offline, two-player party game. We do not collect, store on external servers, sell, rent, or share any personal information."
                    ) {
                        PolicyBulletLine("No accounts, logins, emails, or phone numbers required.")
                        PolicyBulletLine("No internet permission requested — the app cannot transmit data online.")
                        PolicyBulletLine("No advertising SDKs, analytics, cookies, or tracking identifiers.")
                    }
                }

                // 2. Permissions
                item(key = "section_permissions") {
                    PolicySectionCard(
                        icon = Icons.Rounded.Vibration,
                        iconTint = MarigoldAmberSecondary,
                        iconContainer = MarigoldAmberContainer,
                        title = "2. Permissions Used",
                        body = "Chidiya Udd requests only a single normal, install-time Android permission:"
                    ) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = "VIBRATE (android.permission.VIBRATE)",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 11.sp,
                                    color = DeepIndigoInk
                                )
                                Text(
                                    text = "Used solely for optional tactile haptic feedback during player taps, buzzers, and victory celebrations. You can turn this off anytime in Game Settings.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Text(
                            text = "No camera, microphone, location, contacts, storage, or network permissions are requested.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                // 3. On-Device Storage
                item(key = "section_storage") {
                    PolicySectionCard(
                        icon = Icons.Rounded.PhoneAndroid,
                        iconTint = PeacockTealPrimary,
                        iconContainer = PeacockTealContainer,
                        title = "3. Information Stored Locally",
                        body = "All game preferences and progress stay strictly inside the app's private storage on your device:"
                    ) {
                        PolicyBulletLine(
                            "Game Settings: Timer durations, target winning score, audio/haptics preference, seating layout mode, and optional local player display names (stored in Android SharedPreferences)."
                        )
                        PolicyBulletLine(
                            "Match History: Up to your last 10 completed match results, including names, scores, round counts, fastest reaction times, and accuracy percentages."
                        )
                        PolicyBulletLine(
                            "Custom Item Library: Saved locally as user_items_library.json only if you add, edit, or delete items in the Item Library."
                        )
                        PolicyBulletLine(
                            "Device Backups: Standard Android Auto Backup is enabled by default, so your device OS may back up your local app preferences to your personal Google account according to your system backup settings. These backups are never accessible to us."
                        )
                    }
                }

                // 4. User Controls & Deletion
                item(key = "section_controls") {
                    PolicySectionCard(
                        icon = Icons.Rounded.DeleteSweep,
                        iconTint = MarigoldAmberSecondary,
                        iconContainer = MarigoldAmberContainer,
                        title = "4. Your Controls & Deleting Data",
                        body = "You have full control over all data stored on your device:"
                    ) {
                        PolicyBulletLine("Clear Match History: Open Match History and tap the trash icon to permanently erase all saved matches.")
                        PolicyBulletLine("Reset Item Library: Open Settings → Item Library → Reset 600 to discard all custom edits and restore the original 600 bundled items.")
                        PolicyBulletLine("Disable Haptics & Audio: Toggle off Sound Effects & Haptics anytime in Game Settings.")
                        PolicyBulletLine("Full Removal: Uninstalling Chidiya Udd or clearing its app storage in Android Settings removes all local data.")
                    }
                }

                // 5. Third-Party Services & Children's Privacy
                item(key = "section_children") {
                    PolicySectionCard(
                        icon = Icons.Rounded.ChildCare,
                        iconTint = PeacockTealPrimary,
                        iconContainer = PeacockTealContainer,
                        title = "5. Third Parties & Children's Privacy",
                        body = "Chidiya Udd contains no third-party advertising networks, social media SDKs, external links that track you, or in-app purchases. Because the app never collects or sends personal information, it is safe for families and players of all ages and does not knowingly collect personal data from children."
                    )
                }

                // 6. Updates & Contact
                item(key = "section_updates") {
                    PolicySectionCard(
                        icon = Icons.Rounded.Update,
                        iconTint = MarigoldAmberSecondary,
                        iconContainer = MarigoldAmberContainer,
                        title = "6. Policy Updates & Contact",
                        body = "If a future version of Chidiya Udd adds features that change how data is handled, this Privacy Policy will be updated inside the app and reflected on the app's store listing before any changes take effect."
                    ) {
                        Text(
                            text = "For privacy questions or feedback, contact us at support@tinytechapps.com.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                // Footer attribution
                item(key = "privacy_footer") {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Policy,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "Chidiya Udd • Effective December 2026",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(
                            text = "Version ${BuildConfig.VERSION_NAME}",
                            style = MaterialTheme.typography.labelSmall,
                            fontFamily = JetBrainsMonoFontFamily,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                item(key = "bottom_spacer") {
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    }
}

@Composable
private fun PrivacyHeroCard(
    appVersion: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("privacy_policy_hero_card"),
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.5.dp, PeacockTealPrimary.copy(alpha = 0.25f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            PeacockTealContainer,
                            Color(0xFFFFF8EC)
                        )
                    )
                )
                .padding(20.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = PeacockTealPrimary,
                    modifier = Modifier.size(60.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.VerifiedUser,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }

                Text(
                    text = "Your Privacy Stays on Your Phone",
                    style = MaterialTheme.typography.headlineMedium,
                    fontSize = 22.sp,
                    color = DeepIndigoInk,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "Chidiya Udd works completely offline with zero data collection, zero ads, and no internet connection required.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = OnPeacockTealContainer,
                    textAlign = TextAlign.Center
                )

                Surface(
                    shape = CircleShape,
                    color = Color.White.copy(alpha = 0.85f),
                    border = BorderStroke(1.dp, PeacockTealPrimary.copy(alpha = 0.2f))
                ) {
                    Text(
                        text = "Last updated: Dec 2026  •  v$appVersion",
                        style = MaterialTheme.typography.labelMedium,
                        fontFamily = JetBrainsMonoFontFamily,
                        color = DeepIndigoInk,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun PrivacyHighlightChip(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    label: String,
    tint: Color,
    containerColor: Color,
    contentColor: Color
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = containerColor,
        border = BorderStroke(1.dp, tint.copy(alpha = 0.2f))
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = tint,
                modifier = Modifier.size(22.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = contentColor,
                textAlign = TextAlign.Center,
                lineHeight = 14.sp,
                minLines = 2
            )
        }
    }
}

@Composable
private fun PolicySectionCard(
    icon: ImageVector,
    iconTint: Color,
    iconContainer: Color,
    title: String,
    body: String,
    extraContent: (@Composable () -> Unit)? = null
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = iconContainer,
                    modifier = Modifier.size(38.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = iconTint,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = DeepIndigoInk,
                    modifier = Modifier.weight(1f)
                )
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))

            Text(
                text = body,
                style = MaterialTheme.typography.bodyMedium,
                color = DeepIndigoInk.copy(alpha = 0.88f),
                lineHeight = 20.sp
            )

            if (extraContent != null) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    extraContent()
                }
            }
        }
    }
}

@Composable
private fun PolicyBulletLine(text: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier
                .padding(top = 7.dp)
                .size(6.dp)
                .background(PeacockTealPrimary, CircleShape)
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            lineHeight = 20.sp,
            modifier = Modifier.weight(1f)
        )
    }
}
