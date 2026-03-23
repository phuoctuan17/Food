package com.example.lotteriaui.data.local

import com.example.lotteriaui.data.model.HistoryOrder
import com.example.lotteriaui.data.model.NewsItem
import com.example.lotteriaui.data.model.NotificationItem
import com.example.lotteriaui.data.model.PromoItem

object FakeData {
    val promos = listOf(
        PromoItem(
            title = "Tiện Lợi 53K",
            descLines = listOf("01 Gà rán", "01 Khoai tây chiên", "01 Pepsi (S)"),
            price = "53.000 đ",
            oldPrice = "64.000 đ",
            imageUrl = "https://images.unsplash.com/photo-1562967916-eb82221dfb92?q=80&w=1200&auto=format&fit=crop"
        ),
        PromoItem(
            title = "Combo Zero-Mix",
            descLines = listOf("01 Burger Zero-Meat", "01 Pepsi Zero (M)", "Burger từ đậu nành, rau củ"),
            price = "49.000 đ",
            oldPrice = "53.000 đ",
            imageUrl = "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?q=80&w=1200&auto=format&fit=crop",
            isNew = true,
            badge = "100% RAU CỦ"
        )
    )

    val news = listOf(
        NewsItem(
            title = "LOTTERIA LÒ ĐÚC COMEBACK - GIAO DIỆN GRAND OPENING",
            date = "11.02.2026",
            imageUrl = "https://images.unsplash.com/photo-1513104890138-7c749659a591?q=80&w=1200&auto=format&fit=crop"
        ),
        NewsItem(
            title = "CHECK-IN NGAY - NĂNG LƯỢNG LOTTERIA TRỞ LẠI",
            date = "07.02.2026",
            imageUrl = "https://images.unsplash.com/photo-1521302200778-33500795e128?q=80&w=1200&auto=format&fit=crop"
        )
    )

    val orders = listOf(
        HistoryOrder("DH-10234", "12/02/2026 - 12:20", "153.000 đ", "Đã giao"),
        HistoryOrder("DH-10210", "11/02/2026 - 18:45", "89.000 đ", "Hoàn tất"),
        HistoryOrder("DH-10187", "09/02/2026 - 08:30", "204.000 đ", "Đã huỷ")
    )

    val notifications = listOf(
        NotificationItem("Ưu đãi mới hôm nay", "Giảm đến 30% cho combo gà từ 10h đến 14h.", "10 phút trước", true),
        NotificationItem("Đơn hàng DH-10234 đang giao", "Tài xế đang đến, vui lòng giữ điện thoại liên lạc.", "1 giờ trước", true),
        NotificationItem("Tài khoản của bạn đã nhận coupon", "Bạn vừa nhận coupon miễn phí Pepsi cho đơn từ 99K.", "Hôm qua", false)
    )

    val categories = listOf("Combo", "Burger", "Gà rán", "Khoai", "Nước uống")

    val orderItems = listOf(
        PromoItem(
            "Combo Gà Giòn",
            listOf("1 gà rán", "1 khoai vừa", "1 Pepsi"),
            "69.000 đ",
            "79.000 đ",
            "https://images.unsplash.com/photo-1562967916-eb82221dfb92?q=80&w=1200&auto=format&fit=crop"
        ),
        PromoItem(
            "Burger Bò Phô Mai",
            listOf("Bánh mì mè", "Bò nướng", "Phô mai tan chảy"),
            "45.000 đ",
            "55.000 đ",
            "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?q=80&w=1200&auto=format&fit=crop"
        ),
        PromoItem(
            "Khoai Tây Lắc",
            listOf("Khoai giòn", "Gia vị đặc biệt"),
            "29.000 đ",
            "35.000 đ",
            "https://images.unsplash.com/photo-1576107232684-1279f390859f?q=80&w=1200&auto=format&fit=crop"
        )
    )
}
