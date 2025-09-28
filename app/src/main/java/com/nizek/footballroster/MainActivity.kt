package com.nizek.footballroster

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import com.nizek.footballroster.features.home.presentation.view.HomeScreen
import com.nizek.footballroster.features.ui.share.StatusBarHeight
import com.nizek.footballroster.features.ui.share.Theme
import com.nizek.footballroster.features.ui.theme.FootBallRosterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(android.graphics.Color.WHITE,android.graphics.Color.WHITE,),
            navigationBarStyle = SystemBarStyle.auto(android.graphics.Color.WHITE, android.graphics.Color.WHITE)
        )



        setContent {

            val typography = Theme.typography
            val color = Theme.colors

            val systemUiController = rememberSystemUiController()
            val darkIcons = false // ⬅️ false means use *light* icons (white)

            SideEffect {
                systemUiController.setStatusBarColor(
                    color = color.textWhite, // your background color
                    darkIcons = darkIcons
                )
            }

            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {

                FootBallRosterTheme {

                    Scaffold(modifier = Modifier.fillMaxSize()) { _ ->



                        // Get the height of status bar in dp
                        val statusBarHeight = WindowInsets.statusBars
                            .asPaddingValues()
                            .calculateTopPadding()

                        CompositionLocalProvider(StatusBarHeight provides statusBarHeight) {
                            Column {

//                            Box(
//                                modifier = Modifier
//                                    .fillMaxWidth()
//                                    .height(statusBarHeight) // Exact height of status bar
//                                    .background(color.backgroundDark) // Set your color here
//                            )

                                HomeScreen.Create()
                            }
                        }

                    }

                }
            }

        }

    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    FootBallRosterTheme {
        Greeting("Android")
    }
}