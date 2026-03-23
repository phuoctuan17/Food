package com.example.lotteriaui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.lotteriaui.navigation.LotteriaApp
import com.example.lotteriaui.ui.theme.LotteriaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LotteriaTheme {
                LotteriaApp()
            }
        }
    }
}
