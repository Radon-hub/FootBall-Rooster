package com.nizek.footballroster.features.playerprofile.presentation.view.materials

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nizek.footballroster.features.ui.share.Theme

internal object FollowButton {


    @Composable
    fun Create(modifier: Modifier = Modifier, isFollowed: Boolean, onClick: ()-> Unit) {
        val typography = Theme.typography
        val color = Theme.colors

        val buttonColor by animateColorAsState(
            targetValue = if (!isFollowed) color.primaryMain else color.backgroundDarkHard,
            animationSpec = tween(durationMillis = 300), // optional: customize speed
            label = "bgColor"
        )

        Card(
            modifier = modifier
                .wrapContentSize()
                .padding(15.dp)
                .background(color = Color.Transparent, shape = RoundedCornerShape(10.dp))
                .clickable {
                    onClick()
                },
            shape = RoundedCornerShape(10.dp),
            colors = CardDefaults.cardColors(containerColor = buttonColor),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        ) {
            Box(modifier = Modifier.wrapContentSize(), contentAlignment = Alignment.Center){
                Text(text = if(isFollowed) "UnFollow" else "Follow", style = typography.h1, fontSize = 18.sp, color = color.textWhite, modifier = Modifier.padding(vertical = 14.dp, horizontal = 50.dp))
            }
        }
    }

}