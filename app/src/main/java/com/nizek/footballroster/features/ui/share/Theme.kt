package com.nizek.footballroster.features.ui.share

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.nizek.footballroster.features.ui.theme.AppColorScheme
import com.nizek.footballroster.features.ui.theme.SpacingScheme
import com.nizek.footballroster.features.ui.theme.TypeFaceScheme
import com.nizek.footballroster.features.ui.theme.colors
import com.nizek.footballroster.features.ui.theme.customTypography
import com.nizek.footballroster.features.ui.theme.spacing

object Theme{
    val colors: AppColorScheme
        @Composable
        get() = MaterialTheme.colors

    val typography: TypeFaceScheme
        @Composable
        get() = MaterialTheme.customTypography

    val spacing: SpacingScheme
        @Composable
        get() = MaterialTheme.spacing
}