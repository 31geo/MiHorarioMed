package com.tantalean.mihorariomed

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.tantalean.mihorariomed.navigation.AppNavigation
import com.tantalean.mihorariomed.ui.theme.MiHorarioMedTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MiHorarioMedTheme {
                AppNavigation()
            }
        }
    }
}