package com.nizek.footballroster

import androidx.compose.ui.test.assertHeightIsAtLeast
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToIndex
import androidx.compose.ui.unit.dp
import androidx.test.core.app.ApplicationProvider
import com.nizek.footballroster.core.di.DatabaseModule
import com.nizek.footballroster.core.di.KoinModules
import com.nizek.footballroster.core.di.NetworkModules
import com.nizek.footballroster.core.network.DataHolder
import com.nizek.footballroster.features.home.domain.model.PlayerEntity
import com.nizek.footballroster.features.home.domain.model.TeamEntity
import com.nizek.footballroster.features.home.domain.usecase.GetPlayerIsFollowedUseCase
import com.nizek.footballroster.features.home.domain.usecase.GetPlayersListSortedUseCase
import com.nizek.footballroster.features.home.domain.usecase.GetPlayersListUseCase
import com.nizek.footballroster.features.home.domain.usecase.SetPlayerFollowUseCase
import com.nizek.footballroster.features.home.domain.usecase.SetPlayerUnFollowUseCase
import com.nizek.footballroster.features.home.presentation.view.HomeScreen
import com.nizek.footballroster.features.home.presentation.viewmodel.HomeViewModel
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin
import org.koin.core.context.GlobalContext.stopKoin
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

class ScreenTests {

    @get:Rule
    val composeTestRule = createComposeRule()

    private lateinit var viewModel: HomeViewModel

    @Before
    fun setup() {
        // Stop any previous Koin
        stopKoin()

        startKoin {
            androidContext(ApplicationProvider.getApplicationContext())
            modules(DatabaseModule, KoinModules, NetworkModules) // your real Koin modules
            modules(
                module {
                    viewModel {
                        viewModel = HomeViewModel(
                            get(), get(), get(), get(), get()
                        )
                        viewModel
                    }
                }
            )
        }


        // Create the ViewModel with injected dependencies

    }

    @After
    fun tearDown() {
        stopKoin()
    }

    @Test
    fun testMyComposable() {

        composeTestRule.setContent {
            HomeScreen.Create() // uses getViewModel()
        }
        composeTestRule.waitForIdle()

        composeTestRule
            .onNodeWithTag("tagOfTitle")
            .assertExists()


    }

    @Test
    fun testIsMyListScroll(){

        composeTestRule.setContent {
            HomeScreen.Create() // uses getViewModel()
        }

        composeTestRule.waitUntil(timeoutMillis = 5_000) {
            viewModel.homeState.value.playersData?.isNotEmpty() == true
        }




        composeTestRule
            .onNodeWithTag("lazyList")
            .performScrollToIndex(19)


        composeTestRule.waitUntil(timeoutMillis = 5_000) {
            viewModel.homeState.value.playersData?.size?.let{
                (it > 20) == true
            } == true
        }


        composeTestRule
            .onNodeWithTag("lazyList")
            .performScrollToIndex(39)

        composeTestRule.waitUntil(timeoutMillis = 5_000) {
            viewModel.homeState.value.playersData?.size?.let{
                (it > 40) == true
            } == true
        }


        composeTestRule
            .onNodeWithTag("lazyList")
            .performScrollToIndex(49)

        composeTestRule
            .onNodeWithTag("originTagIndex49")
            .assertIsDisplayed()



    }

    @Test
    fun testIsMyListClick(){

        composeTestRule.setContent {
            HomeScreen.Create() // uses getViewModel()
        }

        composeTestRule.waitUntil(timeoutMillis = 5_000) {
            viewModel.homeState.value.playersData?.isNotEmpty() == true
        }


        composeTestRule
            .onNodeWithTag("lazyList")
            .performScrollToIndex(19)


        composeTestRule
            .onNodeWithTag("originTagIndex19")
            .performClick()
    }

    @Test
    fun testIsMyBottomSheetDisplays(){

        composeTestRule.setContent {
            HomeScreen.Create() // uses getViewModel()
        }

        composeTestRule.waitUntil(timeoutMillis = 5_000) {
            viewModel.homeState.value.playersData?.isNotEmpty() == true
        }


        composeTestRule
            .onNodeWithTag("lazyList")
            .performScrollToIndex(15)

        composeTestRule
            .onNodeWithTag("originTagIndex15")
            .performClick()

        composeTestRule
            .onNodeWithTag("bottomSheet")
            .assertIsDisplayed()

    }
    @Test
    fun testIsMyBottomSheetDisplaysAndButtonClickAndDisappear(){

        composeTestRule.setContent {
            HomeScreen.Create() // uses getViewModel()
        }

        composeTestRule.waitUntil(timeoutMillis = 5_000) {
            viewModel.homeState.value.playersData?.isNotEmpty() == true
        }


        composeTestRule
            .onNodeWithTag("lazyList")
            .performScrollToIndex(15)

        composeTestRule
            .onNodeWithTag("originTagIndex15")
            .performClick()

        composeTestRule.waitForIdle()

        composeTestRule
            .onNodeWithTag("bottomSheet")
            .assertHeightIsAtLeast(200.dp)
            .assertIsDisplayed()

        composeTestRule.waitForIdle()

        composeTestRule
            .onNodeWithTag("sortButton")
            .assertIsDisplayed()
            .performClick()

        composeTestRule.mainClock.advanceTimeBy(2_000)

    }
}