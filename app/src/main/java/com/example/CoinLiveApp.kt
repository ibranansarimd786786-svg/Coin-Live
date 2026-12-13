package com.example

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun CoinLiveApp(viewModel: CoinLiveViewModel) {
    if (!viewModel.isLoggedIn) {
        LoginScreen(viewModel)
        return
    }

    val currentScreen = viewModel.currentScreen

    Scaffold(
        bottomBar = {
            if (currentScreen in listOf(Screen.PARTY_TAB, Screen.MEET_TAB, Screen.INBOX_TAB, Screen.ME_TAB)) {
                NavigationBar(
                    containerColor = Color(0xFF071426),
                    contentColor = Color(0xFFFFD700)
                ) {
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Home, contentDescription = "Party") },
                        label = { Text("Party", fontSize = 11.sp) },
                        selected = currentScreen == Screen.PARTY_TAB,
                        onClick = { viewModel.navigateTo(Screen.PARTY_TAB) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFFFFD700),
                            unselectedIconColor = Color.Gray,
                            selectedTextColor = Color(0xFFFFD700),
                            unselectedTextColor = Color.Gray,
                            indicatorColor = Color(0xFF142B48)
                        )
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.People, contentDescription = "Meet") },
                        label = { Text("Meet", fontSize = 11.sp) },
                        selected = currentScreen == Screen.MEET_TAB,
                        onClick = { viewModel.navigateTo(Screen.MEET_TAB) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFFFFD700),
                            unselectedIconColor = Color.Gray,
                            selectedTextColor = Color(0xFFFFD700),
                            unselectedTextColor = Color.Gray,
                            indicatorColor = Color(0xFF142B48)
                        )
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Chat, contentDescription = "Inbox") },
                        label = { Text("Inbox", fontSize = 11.sp) },
                        selected = currentScreen == Screen.INBOX_TAB,
                        onClick = { viewModel.navigateTo(Screen.INBOX_TAB) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFFFFD700),
                            unselectedIconColor = Color.Gray,
                            selectedTextColor = Color(0xFFFFD700),
                            unselectedTextColor = Color.Gray,
                            indicatorColor = Color(0xFF142B48)
                        )
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Person, contentDescription = "Me") },
                        label = { Text("Me", fontSize = 11.sp) },
                        selected = currentScreen == Screen.ME_TAB,
                        onClick = { viewModel.navigateTo(Screen.ME_TAB) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFFFFD700),
                            unselectedIconColor = Color.Gray,
                            selectedTextColor = Color(0xFFFFD700),
                            unselectedTextColor = Color.Gray,
                            indicatorColor = Color(0xFF142B48)
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (currentScreen) {
                Screen.LOGIN -> LoginScreen(viewModel)
                Screen.PARTY_TAB -> PartyScreen(viewModel)
                Screen.MEET_TAB -> MeetScreen(viewModel)
                Screen.INBOX_TAB -> InboxScreen(viewModel)
                Screen.ME_TAB -> MeScreen(viewModel)
                Screen.PARTY_ROOM -> PartyRoomScreen(viewModel) { viewModel.navigateTo(Screen.PARTY_TAB) }
                Screen.RECHARGE -> RechargeScreen(viewModel) { viewModel.navigateTo(Screen.PARTY_TAB) }
                Screen.VIDEO_CALL -> VideoCallScreen(viewModel) { viewModel.navigateTo(Screen.MEET_TAB) }
                Screen.AUDIO_CALL -> AudioCallScreen(viewModel) { viewModel.navigateTo(Screen.MEET_TAB) }
                Screen.CHAT_ROOM -> ChatRoomScreen(viewModel) { viewModel.navigateTo(Screen.PARTY_TAB) }
                Screen.HISTORY -> HistoryScreen(viewModel) { viewModel.navigateTo(Screen.ME_TAB) }
                Screen.CALL_HISTORY -> CallHistoryScreen(viewModel) { viewModel.navigateTo(Screen.ME_TAB) }
                Screen.PROFILE -> ProfileScreen(viewModel) { viewModel.navigateTo(Screen.ME_TAB) }
                Screen.LEADERBOARD -> LeaderboardScreen(viewModel) { viewModel.navigateTo(Screen.PARTY_TAB) }
                Screen.REWARDS -> RewardsScreen(viewModel) { viewModel.navigateTo(Screen.PARTY_TAB) }
                Screen.VIP_MEMBERSHIP -> VipMembershipScreen(viewModel) { viewModel.navigateTo(Screen.ME_TAB) }
                Screen.SUPPORT -> PartyScreen(viewModel)
                Screen.FRAME_SHOP -> FrameShopScreen(viewModel) { viewModel.navigateTo(Screen.PARTY_TAB) }
                Screen.SPIN_WHEEL -> SpinWheelScreen(viewModel) { viewModel.navigateTo(Screen.PARTY_TAB) }
                else -> PartyScreen(viewModel)
            }
        }

        if (viewModel.activeDialog != null) {
            AlertDialog(
                onDismissRequest = { viewModel.dismissDialog() },
                title = { Text("🪙 COIN LIVE VIP (ID: 0786)", color = Color(0xFFFFD700)) },
                text = { Text(viewModel.activeDialog!!, color = Color.White) },
                confirmButton = {
                    Button(
                        onClick = {
                            val msg = viewModel.activeDialog
                            viewModel.dismissDialog()
                            if (msg?.contains("Insufficient Coins") == true) {
                                viewModel.navigateTo(Screen.RECHARGE)
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00FF55))
                    ) {
                        Text(if (viewModel.activeDialog?.contains("Insufficient Coins") == true) "RECHARGE NOW" else "OK", color = Color.Black, fontWeight = FontWeight.Bold)
                    }
                },
                containerColor = Color(0xFF101F38)
            )
        }
    }
}
