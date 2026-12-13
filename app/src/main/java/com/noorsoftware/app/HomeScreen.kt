package com.noorsoftware.app

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

private fun money(v: Double): String = "Rs " + String.format(Locale.US, "%,.0f", v)

@Composable
fun HomeScreen() {
    Column(Modifier.fillMaxSize().background(BgApp)) {
        TopBar()
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 14.dp, vertical = 12.dp)
        ) {
            SearchBar()
            Spacer(Modifier.height(14.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatCard("Today's Sales", money(Fixture.todaySales), true, Modifier.weight(1f))
                StatCard("Today's Net Profit", money(Fixture.todayProfit), true, Modifier.weight(1f))
            }
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatCard("Opening balance", money(Fixture.openingBalance), false, Modifier.weight(1f))
                StatCard("Pending", money(Fixture.pendingDues), false, Modifier.weight(1f))
                StatCard("Website Order", Fixture.websiteOrders.toString(), false, Modifier.weight(1f))
            }
            Spacer(Modifier.height(18.dp))
            SectionTitle("Quick actions")
            Spacer(Modifier.height(8.dp))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Fixture.quickActions.chunked(3).forEach { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        row.forEach { label -> ActionChip(label, Modifier.weight(1f)) }
                        repeat(3 - row.size) { Spacer(Modifier.weight(1f)) }
                    }
                }
            }
            Spacer(Modifier.height(18.dp))
            SectionTitle("Shop modules")
            Spacer(Modifier.height(8.dp))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Fixture.modules.chunked(2).forEach { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        row.forEach { label -> ModuleTile(label, Modifier.weight(1f)) }
                        repeat(2 - row.size) { Spacer(Modifier.weight(1f)) }
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun TopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(BgHeader)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .background(Accent, RoundedCornerShape(11.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text("AN", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 15.sp)
        }
        Spacer(Modifier.width(10.dp))
        Text(
            "NOOR Software",
            color = TextPrimary,
            fontWeight = FontWeight.Bold,
            fontSize = 17.sp,
            modifier = Modifier.weight(1f)
        )
        SearchIcon()
        Spacer(Modifier.width(16.dp))
        MenuIcon()
    }
}

@Composable
private fun SearchIcon() {
    Canvas(Modifier.size(19.dp)) {
        val r = size.minDimension * 0.30f
        drawCircle(
            color = TextSecondary,
            radius = r,
            center = Offset(size.width * 0.42f, size.height * 0.42f),
            style = Stroke(width = 2f)
        )
        drawLine(
            color = TextSecondary,
            start = Offset(size.width * 0.63f, size.height * 0.63f),
            end = Offset(size.width * 0.9f, size.height * 0.9f),
            strokeWidth = 2f
        )
    }
}

@Composable
private fun MenuIcon() {
    Canvas(Modifier.size(19.dp)) {
        listOf(0.24f, 0.5f, 0.76f).forEach { y ->
            drawLine(
                color = TextSecondary,
                start = Offset(0f, size.height * y),
                end = Offset(size.width, size.height * y),
                strokeWidth = 2.2f
            )
        }
    }
}

@Composable
private fun SearchBar() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(BgInput, RoundedCornerShape(14.dp))
            .border(1.dp, BorderSubtle, RoundedCornerShape(14.dp))
            .padding(horizontal = 14.dp, vertical = 13.dp)
    ) {
        Text("Search model, bill, customer", color = TextMuted, fontSize = 12.sp)
    }
}

@Composable
private fun StatCard(label: String, value: String, pink: Boolean, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .background(BgCard, CardShape)
            .border(1.dp, BorderSubtle, CardShape)
            .padding(horizontal = 14.dp, vertical = 14.dp)
    ) {
        Text(label, color = TextMuted, fontSize = 10.sp, maxLines = 1)
        Spacer(Modifier.height(7.dp))
        Text(
            value,
            color = if (pink) Accent else TextPrimary,
            fontSize = if (pink) 19.sp else 14.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(text, color = TextSecondary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
}

@Composable
private fun ActionChip(label: String, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .background(BgCard, ChipShape)
            .border(1.dp, BorderSubtle, ChipShape)
            .padding(horizontal = 10.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(16.dp).background(AccentSoft, RoundedCornerShape(5.dp)))
        Spacer(Modifier.width(7.dp))
        Text(label, color = TextPrimary, fontSize = 11.sp, maxLines = 1)
    }
}

@Composable
private fun ModuleTile(label: String, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .background(BgCard, TileShape)
            .border(1.dp, BorderSubtle, TileShape)
            .padding(horizontal = 12.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(22.dp).background(AccentSoft, RoundedCornerShape(7.dp)))
        Spacer(Modifier.width(9.dp))
        Text(label, color = TextPrimary, fontSize = 12.sp, maxLines = 1)
    }
}
