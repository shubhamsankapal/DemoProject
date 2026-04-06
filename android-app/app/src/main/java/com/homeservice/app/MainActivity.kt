package com.homeservice.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.homeservice.app.ui.navigation.HomeServiceNavGraph
import com.homeservice.app.ui.theme.HomeServiceTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HomeServiceTheme {
                HomeServiceNavGraph()
            }
        }
    }
}
