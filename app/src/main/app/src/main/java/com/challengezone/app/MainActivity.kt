
package com.challengezone.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ChallengeZoneApp()
        }
    }
}

@Composable
fun ChallengeZoneApp() {
    val background = Color(0xFF070B18)
    val blue = Color(0xFF00C8FF)

    var language by remember { mutableStateOf("AR") }

    CompositionLocalProvider(
        LocalLayoutDirection provides
            if (language == "AR")
                androidx.compose.ui.unit.LayoutDirection.Rtl
            else
                androidx.compose.ui.unit.LayoutDirection.Ltr
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(background, Color(0xFF101B35))
                    )
                )
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(35.dp))

            Text(
                "⚡ CHALLENGE ZONE",
                color = blue,
                fontSize = 27.sp,
                fontWeight = FontWeight.Black
            )

            Text(
                if (language == "AR") "عالم التحديات والمنافسة"
                else "THE WORLD OF CHALLENGES",
                color = Color.White,
                fontSize = 15.sp
            )

            Spacer(Modifier.height(35.dp))

            Button(
                onClick = {
                    language = if (language == "AR") "EN" else "AR"
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF172A4D)
                )
            ) {
                Text(
                    if (language == "AR") "English" else "العربية",
                    color = Color.White
                )
            }

            Spacer(Modifier.height(30.dp))

            Text(
                if (language == "AR") "مرحباً بك أيها البطل! 🏆"
                else "WELCOME, CHAMPION! 🏆",
                color = Color.White,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(25.dp))

            HomeCard(
                "🎯",
                if (language == "AR") "التحديات" else "CHALLENGES",
                blue
            )

            HomeCard(
                "🛒",
                if (language == "AR") "المتجر" else "STORE",
                Color(0xFFB56BFF)
            )

            HomeCard(
                "👤",
                if (language == "AR") "الملف الشخصي" else "PROFILE",
                Color(0xFF00E5A8)
            )

            HomeCard(
                "🏆",
                if (language == "AR") "المتصدرون" else "LEADERBOARD",
                Color(0xFFFFC857)
            )

            Spacer(Modifier.weight(1f))

            Text(
                "POWERED BY CHALLENGE ZONE",
                color = Color.Gray,
                fontSize = 11.sp
            )
        }
    }
}

@Composable
fun HomeCard(
    emoji: String,
    title: String,
    accent: Color
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 7.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF14213D)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(19.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(emoji, fontSize = 27.sp)
            Spacer(Modifier.width(16.dp))
            Text(
                title,
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.weight(1f))
            Text("➜", color = accent, fontSize = 23.sp)
        }
    }
}
