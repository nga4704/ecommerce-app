package com.shoppy.shopkart

import android.os.Build.VERSION
import android.os.Build.VERSION_CODES
import androidx.compose.ui.graphics.Color


object ShopKartUtils{

    //Colors
    val offWhite = Color(0xFFF5F5F5)
    val white = Color(0xFFFFFFFF)
    val blue = Color(0xFF5588FF)
    val darkBlue = Color(0xFF1C0927)
    const val black = 0xFF000000
    val pink = Color(0xFFE0738B)
    val pinkMedium = Color(0xFFf6a7b7)
    val pinkSlightly = Color(0xFFFBC9D4)
    val pinkLight = Color(0xFFfdf0f6)
    val gray = Color(0xFFb4b4b4)

    //Add your Google Web Client Id from firebase
    const val webClientId = ""

    //FCM constants //Not used
    const val API_KEY = ""
    const val SERVER_KEY = ""
    const val BASE_URL = "https://fcm.googleapis.com/"
    const val CONTENT_TYPE = "application/json"
    val TOPIC = if (VERSION.SDK_INT >= VERSION_CODES.S) "Delivery Status" else "/topics/Delivery Status"
    const val RZP_API_KEY = ""
}
