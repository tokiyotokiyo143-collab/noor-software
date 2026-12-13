package com.hundredsoftware.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val Bg = Color(0xFF07070A)
val CardBg = Color(0xFF131318)
val Pink = Color(0xFFFF1F8B)
val TextMain = Color(0xFFF2F2F5)
val TextDim = Color(0xFF8A8A94)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { Shell() }
    }
}

@Composable
fun Shell() {
    Column(
        modifier = Modifier.fillMaxSize().background(Bg).padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier.size(38.dp).background(Pink, RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) { Text("AN", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 15.sp) }
            Spacer(Modifier.width(10.dp))
            Column {
                Text("100 Software", color = TextMain, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text("native shell", color = TextDim, fontSize = 11.sp)
            }
        }
        Box(Modifier.fillMaxWidth().background(CardBg, RoundedCornerShape(14.dp)).padding(16.dp)) {
            Column {
                Text("AN-NOOR MOBILE SERVICE POINT", color = TextDim, fontSize = 11.sp)
                Spacer(Modifier.height(8.dp))
                Text("Opening balance", color = TextMain, fontSize = 13.sp)
                Text("Rs 0", color = Pink, fontSize = 26.sp, fontWeight = FontWeight.Bold)
            }
        }
        Box(Modifier.fillMaxWidth().background(CardBg, RoundedCornerShape(14.dp)).padding(16.dp)) {
            Column {
                Text("Build", color = TextDim, fontSize = 11.sp)
                Spacer(Modifier.height(6.dp))
                Text("native-1", color = TextMain, fontSize = 15.sp)
            }
        }
    }
}
