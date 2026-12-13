package com.example

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.NumberFormat
import java.util.Locale

@Composable
fun MeScreen(viewModel: CoinLiveViewModel) {
    val formatter = NumberFormat.getNumberInstance(Locale("en", "IN"))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF030B19))
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Top Banner / Header Card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = androidx.compose.ui.graphics.Brush.linearGradient(
                        listOf(Color(0xFF142B48), Color(0xFF071426))
                    ),
                    shape = RoundedCornerShape(18.dp)
                )
                .border(2.dp, Color(0xFFFFD700), RoundedCornerShape(18.dp))
                .padding(16.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFFF35E5)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Person, contentDescription = "Profile", tint = Color.White, modifier = Modifier.size(45.dp))
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Super Admin", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Spacer(modifier = Modifier.width(6.dp))
                            Box(
                                modifier = Modifier
                                    .background(Color(0xFF20FF55), RoundedCornerShape(10.dp))
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text("✓ Verified (${viewModel.userGender})", color = Color.Black, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("ID: 0786 • Mobile: +91 ${viewModel.mobileNumber}", color = Color(0xFFFFD700), fontSize = 12.sp)
                    }

                    Button(
                        onClick = { viewModel.navigateTo(Screen.VIP_MEMBERSHIP) },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFD700)),
                        shape = RoundedCornerShape(20.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text("Get SVIP", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    StatItem("Friends", "${viewModel.friendsCount}")
                    StatItem("Following", "${viewModel.followingCount}")
                    StatItem("Followers", "${viewModel.followersCount}")
                    StatItem("Visitor", "${viewModel.visitorsCount}")
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ID Verification & Host Joining Banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = androidx.compose.ui.graphics.Brush.linearGradient(
                        listOf(Color(0xFF003C18), Color(0xFF001B10))
                    ),
                    shape = RoundedCornerShape(14.dp)
                )
                .border(2.dp, Color(0xFF20FF55), RoundedCornerShape(14.dp))
                .clickable {
                    val newGender = if (viewModel.userGender == "Female") "Male" else "Female"
                    viewModel.verifyIdentity(newGender)
                }
                .padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("✓ Male / Female ID Verified", color = Color(0xFF20FF55), fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    Text("Tap to switch / verify identity (${viewModel.userGender})", color = Color.White, fontSize = 12.sp)
                }
                Icon(Icons.Default.Verified, contentDescription = "Verified", tint = Color(0xFF20FF55), modifier = Modifier.size(28.dp))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Agency & Coin Seller Portal Tiles
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            AgencyCard(
                "Agency Center",
                Icons.Default.BusinessCenter,
                Color(0xFF00CFFF),
                Modifier.weight(1f)
            ) { viewModel.showDialog("Agency Center 🏢\n• Host Joining Active\n• Daily Commission & Salary Payouts") }

            AgencyCard(
                "Coin Seller",
                Icons.Default.LocalAtm,
                Color(0xFFFFD700),
                Modifier.weight(1f)
            ) { viewModel.showDialog("Coin Seller Portal 🪙\n• Reseller Dashboard\n• Bulk Coin Purchase & Transfer") }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            AgencyCard(
                "Video Host Join",
                Icons.Default.Videocam,
                Color(0xFFFF35E5),
                Modifier.weight(1f)
            ) { viewModel.showDialog("Video Calling Host Joining 📹\n• Earn beans & coins per video call\n• Verified Female / Male hosts required") }

            AgencyCard(
                "Chat Growth",
                Icons.Default.Chat,
                Color(0xFF20FF55),
                Modifier.weight(1f)
            ) { viewModel.showDialog("Chat Room Growth Analytics") }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Coins & Beans Balance Card
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .background(Color(0xFF101F38), RoundedCornerShape(14.dp))
                    .border(1.dp, Color(0xFFFFD700), RoundedCornerShape(14.dp))
                    .clickable { viewModel.navigateTo(Screen.RECHARGE) }
                    .padding(14.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Coins", color = Color.Gray, fontSize = 13.sp)
                        Text("Recharge >", color = Color(0xFFFFD700), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("🪙", fontSize = 18.sp)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(formatter.format(viewModel.balance), color = Color(0xFFFFD700), fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .background(Color(0xFF101F38), RoundedCornerShape(14.dp))
                    .border(1.dp, Color(0xFF20FF55), RoundedCornerShape(14.dp))
                    .clickable { viewModel.showDialog("Cash Out Beans") }
                    .padding(14.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Beans", color = Color.Gray, fontSize = 13.sp)
                        Text("Cash out >", color = Color(0xFF20FF55), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("🫘", fontSize = 18.sp)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(formatter.format(viewModel.beans), color = Color(0xFF20FF55), fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Bottom Menu Items
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF101F38), RoundedCornerShape(14.dp))
                .border(1.dp, Color(0xFF456789), RoundedCornerShape(14.dp))
                .padding(8.dp)
        ) {
            MenuItemRow("Account (+91 ${viewModel.mobileNumber})", Icons.Default.AccountBox) { viewModel.showDialog("Account Settings") }
            HorizontalDivider(color = Color.DarkGray, thickness = 0.5.dp)
            MenuItemRow("Settings", Icons.Default.Settings) { viewModel.showDialog("App Settings") }
            HorizontalDivider(color = Color.DarkGray, thickness = 0.5.dp)
            MenuItemRow("Follow Us", Icons.Default.Favorite) { viewModel.showDialog("Follow us on Social Media") }
            HorizontalDivider(color = Color.DarkGray, thickness = 0.5.dp)
            MenuItemRow("Help & Support", Icons.Default.Help) { viewModel.showDialog("24/7 Support") }
            HorizontalDivider(color = Color.DarkGray, thickness = 0.5.dp)
            MenuItemRow("Logout", Icons.Default.Logout, Color(0xFFE51B23)) { viewModel.logout() }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun StatItem(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        Text(label, color = Color.Gray, fontSize = 12.sp)
    }
}

@Composable
fun AgencyCard(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Row(
        modifier = modifier
            .background(Color(0xFF101F38), RoundedCornerShape(12.dp))
            .border(1.dp, color.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = title, tint = color, modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.width(10.dp))
        Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
    }
}

@Composable
fun MenuItemRow(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, tintColor: Color = Color.White, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = title, tint = tintColor, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(12.dp))
            Text(title, color = tintColor, fontSize = 14.sp, fontWeight = FontWeight.Medium)
        }
        Icon(Icons.Default.ChevronRight, contentDescription = "Go", tint = Color.Gray, modifier = Modifier.size(18.dp))
    }
}
