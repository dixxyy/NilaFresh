package com.example.nilafresh

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.example.nilafresh.ui.navigation.NilaFreshNavGraph
import com.example.nilafresh.ui.theme.NilaFreshTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            NilaFreshTheme {
                NilaFreshApp()
            }
        }
    }
}

@Composable
fun NilaFreshApp() {
    val navController = rememberNavController()

    NilaFreshNavGraph(
        navController = navController
    )
}