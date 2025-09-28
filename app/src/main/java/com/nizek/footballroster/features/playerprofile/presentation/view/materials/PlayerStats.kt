package com.nizek.footballroster.features.playerprofile.presentation.view.materials

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nizek.footballroster.features.ui.share.Theme

internal object PlayerStats {



    @Composable
    fun Create(modifier: Modifier = Modifier,stats: Map<String, String>) {

        val typography = Theme.typography
        val color = Theme.colors

        Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 15.dp)) {

            Text(text = "PLAYER STATS", style = typography.h1, fontSize = 16.sp, color = color.textWhite, modifier = Modifier.padding())

            LazyVerticalGrid(
                columns = GridCells.Fixed(2), // 2 columns (so grid flows vertically)
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(top = 15.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                stats.forEach { key,value ->
                    item {
                        StatsItem(title = key, value = value, modifier = if(key == "Club") Modifier.weight(1f) else Modifier)
                    }
                }
            }

        }



    }

    @Composable
    private fun StatsItem(modifier: Modifier = Modifier,title:String,value:String) {
        val typography = Theme.typography
        val color = Theme.colors

        Card(
            modifier = Modifier
                .wrapContentSize(),
            shape = RoundedCornerShape(10.dp),
            colors = CardDefaults.cardColors(containerColor = color.backgroundLight),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        ) {
            Row(modifier = Modifier.fillMaxWidth().padding(vertical = 15.dp, horizontal = 10.dp)){
                Text(text = "$title :", style = typography.h1, color = color.textPrimary, modifier = Modifier.weight(1f))
                BasicText(
                    text = value, style = TextStyle.Default.copy(color = color.textSecondary), maxLines = 1, overflow = TextOverflow.Ellipsis, autoSize = TextAutoSize.StepBased(minFontSize = 10.sp, maxFontSize = 14.sp), modifier = modifier
                )
            }
        }
    }
}