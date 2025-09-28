package com.nizek.footballroster.features.home.presentation.view.materials

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.nizek.footballroster.R
import com.nizek.footballroster.features.home.data.remote.model.SortType
import com.nizek.footballroster.features.ui.share.Theme

internal object SortIconMenu {


    private fun convertStringToSortType(input: String): SortType {
        return when (input) {
            "Rank" -> SortType.RANK
            "Goals" -> SortType.GOALS
            else -> SortType.NONE
        }
    }

    @Composable
    fun Create(modifier: Modifier = Modifier,onItemSelected:(SortType)->Unit) {

        val typography = Theme.typography
        val color = Theme.colors
        var expanded by remember { mutableStateOf(false) }
        var selectedOption by remember { mutableStateOf("None") }
        val options = listOf("Rank", "Goals","None")


        Box(modifier = modifier.fillMaxWidth(), contentAlignment = Alignment.Center){

            Box(modifier = Modifier.testTag("sortButton").wrapContentSize().clickable { expanded = true }.background(color = color.backgroundDarkHard, shape = RoundedCornerShape(8.dp)).padding(8.dp), contentAlignment = Alignment.Center){
                Icon(
                    painter = painterResource(R.drawable.ic_sort),
                    contentDescription = "Sort",
                    modifier = Modifier.size(15.dp),
                    tint = color.textWhite
                )

                // Dropdown menu
                DropdownMenu(
                    expanded = expanded,
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.background(color.textWhite),
                    onDismissRequest = { expanded = false },
                    offset = DpOffset(x = 0.dp, y = 0.dp) // optional: adjust menu position
                ) {

                    Text(text = "Sorted By : $selectedOption", style = typography.h1, modifier = Modifier.padding(vertical = 10.dp, horizontal = 20.dp))


                    options.forEach { option ->
                        DropdownMenuItem(
                            text = {
                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable{
                                    onItemSelected(convertStringToSortType(option))
                                    selectedOption = option
                                    expanded = false
                                }) {
                                    RadioButton(
                                        selected = option == selectedOption,
                                        onClick = {
                                            onItemSelected(convertStringToSortType(option))
                                            selectedOption = option
                                            expanded = false
                                        }
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(text = option)
                                    Spacer(modifier = Modifier.width(15.dp))
                                }
                            },
                            onClick = {
                                onItemSelected(convertStringToSortType(option))
                                selectedOption = option
                                expanded = false
                            }
                        )
                    }
                }
            }


        }

    }


}