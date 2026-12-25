package com.soft.roomdatabasedemo1

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.soft.roomdatabasedemo1.ui.EmployeeScreen
import com.soft.roomdatabasedemo1.ui.EmployeeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // White status bar icons, because the header behind them is dark.
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT))
        setContent {
            EmployeeTheme {
                EmployeeScreen()
            }
        }
    }
}
