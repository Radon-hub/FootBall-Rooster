package com.nizek.footballroster.features.playerprofile.presentation.view.materials

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.toColorInt
import com.nizek.footballroster.features.home.domain.model.PlayerEntity
import com.nizek.footballroster.features.ui.share.HorizontalLine
import com.nizek.footballroster.features.ui.share.SharedMaterials
import com.nizek.footballroster.features.ui.share.Theme

internal object PlayerInformation {

    @Composable
    fun Create(modifier: Modifier = Modifier,model: PlayerEntity,isFollowed:Boolean,onFollowToggle: () -> Unit = {}) {
        val typography = Theme.typography
        val color = Theme.colors

        Box(
            modifier = modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(color.backgroundDarkHard,color.backgroundDarkHard) // gradient colors
                    )
                ),
            contentAlignment = Alignment.Center
        ) {

            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(vertical = 35.dp)
            ) {

                Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth().drawBehind {
                        // White "shadow" in the middle
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(Color.White.copy(alpha = 0.05f), Color.Transparent),
                                center = Offset(size.width / 2, size.height / 2),
                                radius = size.minDimension / 2
                            ),
                            radius = size.minDimension / 2,
                            center = Offset(size.width / 2, size.height / 2)
                        )
                    }
                ) {

                    SharedMaterials.CircularImage(
                        modifier = Modifier.padding(bottom = 25.dp),
                        url = model.imageUrl,
                        size = 180.dp,
                        border = true
                    )

                    Text(text = model.name, style = typography.h1, color = color.textWhite, fontSize = 22.sp, modifier = Modifier.padding(bottom = 10.dp))

                    Text(text = model.team.name, style = typography.h2, color = Color.LightGray, fontSize = 18.sp, modifier = Modifier)

                    FollowButton.Create(modifier = Modifier.padding(top = 15.dp),isFollowed = isFollowed){
                        onFollowToggle()
                    }

                    HorizontalLine(modifier = Modifier.padding(horizontal = 15.dp, vertical = 10.dp),color = Color("#404e70".toColorInt()))

                }



                PlayerStats.Create(stats = mapOf(
                    Pair("Goals",model.totalGoal.toString()),
                    Pair("Position","Midfielder"),
                    Pair("Club", model.team.name),
                    Pair("Rank",model.team.rank.toString())
                ))
            }


        }
    }


}