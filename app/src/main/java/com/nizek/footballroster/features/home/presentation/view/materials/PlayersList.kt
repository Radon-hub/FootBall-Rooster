package com.nizek.footballroster.features.home.presentation.view.materials

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nizek.footballroster.R
import com.nizek.footballroster.features.home.domain.model.FakeDataEntity
import com.nizek.footballroster.features.home.domain.model.PlayerEntity
import com.nizek.footballroster.features.playerprofile.presentation.view.PlayerProfileScreen
import com.nizek.footballroster.features.playerprofile.presentation.view.materials.PlayerInformation
import com.nizek.footballroster.features.ui.share.BottomPaddingValue
import com.nizek.footballroster.features.ui.share.SharedMaterials
import com.nizek.footballroster.features.ui.share.Theme
import com.nizek.footballroster.features.ui.share.UIState
import com.nizek.footballroster.features.ui.share.state

internal object PlayersList {

    @Composable
    fun Create(modifier: Modifier = Modifier, uiState: UIState, listOfPlayer:List<PlayerEntity>, onClickOnItem:(PlayerEntity) -> Unit, onLoadMore: () -> Unit = {}) {

        val context = LocalContext.current
        val bottomPadding = BottomPaddingValue.current

        val listState = rememberLazyListState()
        val scope = rememberCoroutineScope()

        LaunchedEffect(listState) {
            snapshotFlow { listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index }
                .collect { lastVisibleIndex ->
                    val totalItems = listState.layoutInfo.totalItemsCount
                    if (lastVisibleIndex != null && lastVisibleIndex >= totalItems - 3) {
                        onLoadMore()
                    }
                }
        }

        LazyColumn(
            state = listState,
            contentPadding = PaddingValues(
                top = 15.dp,
                bottom = bottomPadding
            ),
            modifier = modifier
                .fillMaxSize()
                .testTag("lazyList")
        ) {

            items(listOfPlayer.size) { index ->
                val item = listOfPlayer[index]
                Item(
                    modifier = Modifier
                        .testTag("originTagIndex$index"),
                    model = item,
                    onItemClick = {

                        onClickOnItem(item)
//                        viewModel.onEvent(HomeEvents.OnItemClick(item))
//
//                        scope.launch {
//                            viewModel.onEvent(HomeEvents.OnShowSheet)
//                        }

                    }
                )
            }
            state(state = uiState)


        }




    }


    @Composable
    private fun Item(modifier: Modifier = Modifier,model: PlayerEntity,onItemClick:()->Unit) {

        val typography = Theme.typography
        val color = Theme.colors

        Card(
            modifier = modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp, bottom = 16.dp)
                .clickable{
                    onItemClick()
                },
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        ) {

            Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically){


                SharedMaterials.CircularImage(url = model.imageUrl, size = 60.dp)

                Column(Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp, horizontal = 10.dp)
                    .weight(1f)) {
                    Text(text = model.name, style = typography.h1, color = color.textPrimary, modifier = Modifier.padding(bottom = 10.dp))
                    Text(text = model.team.name, style = typography.h2, color = color.textSecondary, modifier = Modifier)

                }

                Row(verticalAlignment = Alignment.CenterVertically){
                    Icon(
                        painter = painterResource(R.drawable.ic_soccer_ball),
                        contentDescription = "Ball",
                        modifier = Modifier.size(15.dp),
                    )
                    Text(text = "${model.totalGoal} Goals", style = typography.h2, color = color.textSecondary, modifier = Modifier.padding(start = 8.dp, end = 16.dp))
                }

            }





        }

    }


}