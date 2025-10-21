package com.example.actividad_6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.MaterialTheme
import com.example.actividad_6.DayListScreen
import com.example.actividad_6.ui.theme.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppTheme(darkTheme = isSystemInDarkTheme(), dynamicColor = false) {
                Surface(color = MaterialTheme.colorScheme.background) {
                     DayListScreen()
                } 
            }
        }
    }
}
