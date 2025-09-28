package com.nizek.footballroster.features.home.presentation.view

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.BottomSheetScaffoldState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SheetState
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetScaffoldState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nizek.footballroster.R
import com.nizek.footballroster.features.home.domain.model.PlayerEntity
import com.nizek.footballroster.features.home.presentation.intent.HomeEvents
import com.nizek.footballroster.features.home.presentation.view.materials.Header
import com.nizek.footballroster.features.home.presentation.view.materials.PlayersList
import com.nizek.footballroster.features.home.presentation.viewmodel.HomeViewModel
import com.nizek.footballroster.features.playerprofile.presentation.view.PlayerProfileScreen
import com.nizek.footballroster.features.ui.share.BottomPaddingValue
import com.nizek.footballroster.features.ui.share.SharedMaterials.TopBar
import com.nizek.footballroster.features.ui.share.Theme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

object HomeScreen {


    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun Create(modifier: Modifier = Modifier) {

        val context = LocalContext.current
        val viewModel = koinViewModel<HomeViewModel>()

        val homeScreenState by viewModel.homeState.collectAsStateWithLifecycle()

        val typography = Theme.typography
        val color = Theme.colors
        val sheetState = rememberBottomSheetScaffoldState(
            bottomSheetState = SheetState(
                initialValue = SheetValue.Hidden,
                skipHiddenState = false, // allows hide()
                density = Density(0f),
                skipPartiallyExpanded = false
            )
        )
        val scope = rememberCoroutineScope()

        Scaffold(
            topBar = {
                TopBar(
                    start = {

                        Text(
                            modifier = Modifier.testTag("tagOfTitle"),
                            textAlign = TextAlign.Center,
                            text = "FootBall Roster",
                            color = color.textWhite
                        )

                    },
                    end = {

                    }
                ) {

                }
            },
            containerColor = Color.White,
            modifier = Modifier.background(Color.White)
        ) { innerPadding ->

            CompositionLocalProvider(BottomPaddingValue provides innerPadding.calculateBottomPadding()) {

                Column(modifier = Modifier
                    .fillMaxSize()
                    .background(color.backgroundLight)
                    .padding(top = innerPadding.calculateTopPadding())
                ){
                    Header.Create(
                        onSortSelected = {
                            viewModel.onEvent(HomeEvents.OnSortClick(it))
                            sheetState.collapseBottomSheet(scope)
                        },
                        onCategorySelected = {
                            //TODO : THIS WILL DO NOTHING YET
                            sheetState.collapseBottomSheet(scope)
                        }
                    )


                    BottomSheetScaffold(
                        modifier = Modifier.testTag("bottomSheet"),
                        scaffoldState = sheetState,
                        sheetPeekHeight = 0.dp,
                        sheetDragHandle = null,
                        sheetShape = RoundedCornerShape(0.dp),
                        sheetContent = {
                            homeScreenState.selectedPlayer?.let{ player ->
                                PlayerProfileScreen.Create(playerEntity = player,isFollowed = homeScreenState.isFollowed){
                                    viewModel.onEvent(HomeEvents.OnFollowToggle(player))
                                }
                            }
                        }
                    ) { innerPadding ->
                        PlayersList.Create(
                            uiState = homeScreenState.listUiState,
                            listOfPlayer = homeScreenState.playersData ?: emptyList(),
                            onClickOnItem = {
                                viewModel.onEvent(HomeEvents.OnItemClick(it))
                                sheetState.expandBottomSheet(scope)
                            },
                            onLoadMore = {

                                viewModel.onEvent(HomeEvents.OnLoadMore)
                            }
                        )
                    }





                }


            }


        }




    }

    @OptIn(ExperimentalMaterial3Api::class)
    fun BottomSheetScaffoldState.collapseBottomSheet(scope: CoroutineScope){
        scope.launch {
            bottomSheetState.hide()
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    fun BottomSheetScaffoldState.expandBottomSheet(scope: CoroutineScope){
        scope.launch {
            bottomSheetState.expand()
        }
    }
}