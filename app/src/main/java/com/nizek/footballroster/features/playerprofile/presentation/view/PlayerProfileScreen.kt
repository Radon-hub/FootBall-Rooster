package com.nizek.footballroster.features.playerprofile.presentation.view

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nizek.footballroster.features.home.domain.model.PlayerEntity
import com.nizek.footballroster.features.home.domain.model.TeamEntity
import com.nizek.footballroster.features.playerprofile.presentation.view.materials.PlayerInformation
import com.nizek.footballroster.features.ui.share.Theme

object PlayerProfileScreen {

    @Composable
    fun Create(modifier: Modifier = Modifier,playerEntity: PlayerEntity,isFollowed:Boolean,onFollowToggle: () -> Unit = {}) {
        PlayerInformation.Create(
            model = playerEntity,
            isFollowed = isFollowed,
            onFollowToggle = onFollowToggle
        )
    }

    
}