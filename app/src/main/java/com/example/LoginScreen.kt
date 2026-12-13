package com.example

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LoginScreen(viewModel: CoinLiveViewModel) {
    var mobileInput by remember { mutableStateOf("") }
    var selectedGender by remember { mutableStateOf("Female") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    listOf(Color(0xFF030B19), Color(0xFF0B1F3D), Color(0xFF030B19))
                )
            )
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF101F38), RoundedCornerShape(20.dp))
                .border(2.dp, Color(0xFF00D9FF), RoundedCornerShape(20.dp))
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("🪙", fontSize = 48.sp)
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                "COIN LIVE VIP",
                color = Color(0xFFFFD700),
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                "मोबाइल नंबर से Login / Register (Male / Female ID Verified)",
                color = Color.White,
                fontSize = 13.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(20.dp))

            // Gender Selection (Male / Female)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = { selectedGender = "Female" },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selectedGender == "Female") Color(0xFFFF35E5) else Color(0xFF071426)
                    ),
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text("👩 Female (लड़की)", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }

                Button(
                    onClick = { selectedGender = "Male" },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selectedGender == "Male") Color(0xFF00CFFF) else Color(0xFF071426)
                    ),
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text("👨 Male (लड़का)", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = mobileInput,
                onValueChange = {
                    if (it.length <= 10 && it.all { char -> char.isDigit() }) {
                        mobileInput = it
                        errorMessage = null
                    }
                },
                label = { Text("Mobile Number (10 Digits)", color = Color.Gray) },
                leadingIcon = { Icon(Icons.Default.Phone, contentDescription = "Phone", tint = Color(0xFFFFD700)) },
                prefix = { Text("+91 ", color = Color.White, fontWeight = FontWeight.Bold) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF00D9FF),
                    unfocusedBorderColor = Color(0xFF456789),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                )
            )

            if (errorMessage != null) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(errorMessage!!, color = Color(0xFFE51B23), fontSize = 13.sp)
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    if (mobileInput.length == 10) {
                        viewModel.loginWithMobile(mobileInput, selectedGender)
                    } else {
                        errorMessage = "कृपया 10 अंकों का वैध मोबाइल नंबर दर्ज करें।"
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF20FF55)),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    "LOGIN / REGISTER (ID VERIFIED ✓)",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }

            Spacer(modifier = Modifier.height(14.dp))
            Text(
                "⚠️ नोट: कोई फ्री वीडियो कॉल नहीं है। Agency, Coin Seller & ID Verified सिस्टम सक्रिय।",
                color = Color.Gray,
                fontSize = 11.sp,
                textAlign = TextAlign.Center,
                lineHeight = 15.sp
            )
        }
    }
}
