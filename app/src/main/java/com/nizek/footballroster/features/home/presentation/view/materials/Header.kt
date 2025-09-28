package com.nizek.footballroster.features.home.presentation.view.materials

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.nizek.footballroster.features.ui.share.Theme
import com.nizek.footballroster.features.home.data.remote.model.SortType

internal object Header {



    @Composable
    fun Create(modifier: Modifier = Modifier, onSortSelected:(SortType)->Unit, onCategorySelected:(Int)->Unit) {

        var selectedState by remember { mutableIntStateOf(0) }
        val typography = Theme.typography
        val color = Theme.colors


        Row(modifier = modifier.fillMaxWidth().background(color.backgroundDarkHard)){

            Row(modifier = modifier.fillMaxWidth().padding(horizontal = 15.dp), verticalAlignment = Alignment.CenterVertically) {

                Item(isSelected = selectedState == 0, text = "Primer League") {
                    onCategorySelected.invoke(0)
                    selectedState = 0
                }
                Item(isSelected = selectedState == 1, text = "LA Ligand") {
                    onCategorySelected.invoke(1)
                    selectedState = 1
                }
                Item(isSelected = selectedState == 2, text = "Series A") {
                    onCategorySelected.invoke(2)
                    selectedState = 2
                }


                SortIconMenu.Create{
                    onSortSelected.invoke(it)
                }



            }

        }
    }

    @Composable
    private fun Item(modifier: Modifier = Modifier, isSelected: Boolean, text:String, onItemClick:()->Unit) {

        val typography = Theme.typography
        val color = Theme.colors

        val animateColor by animateColorAsState(
            targetValue = if(!isSelected) color.backgroundDarkMedium else color.primaryMain
        )

        Card(
            modifier = modifier
                .wrapContentSize()
                .padding(5.dp)
                .clickable{
                    onItemClick()
                },
            shape = RoundedCornerShape(10.dp),
            colors = CardDefaults.cardColors(containerColor = animateColor),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        ) {
            Box(modifier = Modifier.wrapContentSize(), contentAlignment = Alignment.Center){
                Text(text = text, style = typography.h2, color = color.textWhite, modifier = Modifier.padding(16.dp))
            }
        }
    }



}