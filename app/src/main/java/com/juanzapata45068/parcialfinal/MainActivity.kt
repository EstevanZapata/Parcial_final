package com.juanzapata45068.parcialfinal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.juanzapata45068.parcialfinal.ui.screens.MainScreen
import com.juanzapata45068.parcialfinal.ui.theme.ParcialFinalTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ParcialFinalTheme {
                MainScreen()
            }
        }
    }
}
