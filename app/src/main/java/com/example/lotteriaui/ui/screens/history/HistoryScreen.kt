package com.example.lotteriaui.ui.screens.history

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lotteriaui.data.local.FakeData
import com.example.lotteriaui.ui.components.ScreenTitle
import com.example.lotteriaui.ui.theme.GreenBadge
import com.example.lotteriaui.ui.theme.LightPink
import com.example.lotteriaui.ui.theme.MutedText
import com.example.lotteriaui.ui.theme.PrimaryRed
import com.example.lotteriaui.ui.theme.SoftBg

@Composable
fun HistoryScreen(innerPadding: PaddingValues) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .background(SoftBg)
    ) {
        ScreenTitle("Lịch sử đơn hàng")

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(FakeData.orders) { order ->
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = androidx.compose.ui.graphics.Color.White)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(order.code, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(order.time, color = MutedText, fontSize = 14.sp)
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(order.total, color = PrimaryRed, fontWeight = FontWeight.ExtraBold, fontSize = 20.sp)
                            StatusChip(order.status)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StatusChip(status: String) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(999.dp))
            .background(
                when (status) {
                    "Đã giao", "Hoàn tất" -> androidx.compose.ui.graphics.Color(0xFFE6F7EC)
                    "Đã huỷ" -> androidx.compose.ui.graphics.Color(0xFFFFE8E8)
                    else -> LightPink
                }
            )
            .padding(horizontal = 12.dp, vertical = 7.dp)
    ) {
        Text(
            text = status,
            color = when (status) {
                "Đã giao", "Hoàn tất" -> GreenBadge
                "Đã huỷ" -> androidx.compose.ui.graphics.Color(0xFFD64545)
                else -> PrimaryRed
            },
            fontWeight = FontWeight.Bold,
            fontSize = 13.sp
        )
    }
}
