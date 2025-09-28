package com.nizek.footballroster.features.ui.theme

import android.graphics.Color.parseColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.core.graphics.toColorInt

//val Purple80 = Color(0xFFD0BCFF)
//val PurpleGrey80 = Color(0xFFCCC2DC)
//val Pink80 = Color(0xFFEFB8C8)
//
//val Purple40 = Color(0xFF6650a4)
//val PurpleGrey40 = Color(0xFF625b71)
//val Pink40 = Color(0xFF7D5260)

data class AppColorScheme(
    val textPrimary: Color,
    val textSecondary: Color,
    val textWhite: Color,
    val primaryMain: Color,
    val backgroundLight: Color,
    val backgroundDarkHard: Color,
    val backgroundDarkMedium: Color,
    val backgroundWhite: Color,
)

fun defaultAppColor() = AppColorScheme(
    textPrimary = Color("#2D303C".toColorInt()),
    textSecondary = Color("#797A79".toColorInt()),
    textWhite = Color("#FFFFFF".toColorInt()),
    primaryMain = Color("#1082ED".toColorInt()),
    backgroundDarkHard = Color("#222A3D".toColorInt()),
    backgroundDarkMedium = Color("#242C3F".toColorInt()),
    backgroundLight = Color("#ECEDED".toColorInt()),
    backgroundWhite = Color("#FFFFFF".toColorInt())
)

val LocalCustomColor = compositionLocalOf { defaultAppColor() }

val MaterialTheme.colors
    @Composable
    @ReadOnlyComposable
    get() = LocalCustomColor.current