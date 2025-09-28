package com.nizek.footballroster

import com.nizek.footballroster.core.network.DataHolder
import com.nizek.footballroster.features.home.data.remote.model.SortType
import com.nizek.footballroster.features.home.domain.model.PlayerEntity
import com.nizek.footballroster.features.home.domain.model.TeamEntity
import com.nizek.footballroster.features.home.domain.usecase.GetPlayerIsFollowedUseCase
import com.nizek.footballroster.features.home.domain.usecase.GetPlayersListSortedUseCase
import com.nizek.footballroster.features.home.domain.usecase.GetPlayersListUseCase
import com.nizek.footballroster.features.home.domain.usecase.SetPlayerFollowUseCase
import com.nizek.footballroster.features.home.domain.usecase.SetPlayerUnFollowUseCase
import com.nizek.footballroster.features.home.presentation.intent.HomeEvents
import com.nizek.footballroster.features.home.presentation.viewmodel.HomeViewModel
import io.mockk.coEvery
import io.mockk.mockk
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import net.bytebuddy.matcher.ElementMatchers.any
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.koin.core.context.GlobalContext.startKoin
import org.koin.core.context.GlobalContext.stopKoin
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import org.koin.test.KoinTest
import org.koin.test.KoinTestRule
import org.koin.test.inject
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull



class MainViewModelTests : KoinTest {

    private val testDispatcher = StandardTestDispatcher()


    @get:Rule
    val koinTestRule = KoinTestRule.create {
        // Replace your real module with mocked ones
        modules(
            module {
                single { mockk<GetPlayersListUseCase>() }
                single { mockk<GetPlayerIsFollowedUseCase>() }
                single { mockk<SetPlayerFollowUseCase>() }
                single { mockk<SetPlayerUnFollowUseCase>() }
                single { mockk<GetPlayersListSortedUseCase>() }
                viewModel {
                    HomeViewModel(
                        get(), get(), get(), get(), get()
                    )
                }
            }
        )
    }

    private val getPlayersListSortedUseCase: GetPlayersListSortedUseCase by inject()
    private val viewModel: HomeViewModel by inject()



    @Test
    fun `test view model state list size`() = runTest {

        println("Start test...")

        assertNull(viewModel.homeState.value.playersData?.size)


    }

    @Test
    fun `when OnShow event, state should set showSheet true`() = runTest {
        // when
        testDispatcher.scheduler.advanceUntilIdle() // Let coroutines run
        viewModel.onEvent(HomeEvents.OnShow)

        val state = viewModel.homeState.value
        testDispatcher.scheduler.advanceUntilIdle() // Let coroutines run
        println("This is the state of showSheet : ${state.showSheet}")
        assert(state.showSheet)
    }

    @Test
    fun `when OnItemClick, state should set selectedPlayer`() = runTest {
        // given
//        viewModel.fetchDataWithPaginationAndSort(viewModel.state.value.paginationEntity.currentSort,1,20)
        coEvery {
            getPlayersListSortedUseCase.invoke(any(), any(), any())
        } returns DataHolder.Success(
            listOf(
                PlayerEntity(
                    name = "Messi",
                    totalGoal = 30,
                    imageUrl = "https://test.image",
                    team = TeamEntity("PSG", 1)
                )
            ),
            null
        )

//        viewModel.fetchDataWithPaginationAndSort(viewModel.state.value.paginationEntity.currentSort,1,20)
        // let init{} run

        // when
        val player = viewModel.homeState.value.playersData?.first()
        advanceUntilIdle()
        viewModel.onEvent(HomeEvents.OnItemClick(player!!))
        advanceUntilIdle()

        // then
        assertEquals(player, viewModel.homeState.value.selectedPlayer)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun `when OnItemClick event, state should set selectedPlayer`() = runTest {
        // when
        testDispatcher.scheduler.advanceUntilIdle() // Let coroutines run
        viewModel.onEvent(HomeEvents.OnSortClick(SortType.NONE))
//        viewModel.fetchDataWithPaginationAndSort(viewModel.state.value.paginationEntity.currentSort,1,20)
        testDispatcher.scheduler.advanceUntilIdle() // Let coroutines run
        testDispatcher.scheduler.advanceTimeBy(2000)
//        val player = viewModel.state.value.playersData?.first()
        val player = PlayerEntity("Messi", TeamEntity("PSG",1), "image",17)
        println("The player data is invalid | $player")

        player?.let{
            testDispatcher.scheduler.advanceUntilIdle() // Let coroutines run
            viewModel.onEvent(HomeEvents.OnItemClick(it))

            // then
            testDispatcher.scheduler.advanceUntilIdle() // Let coroutines run
            val state = viewModel.homeState.value
            println("This is the state of showSheet : ${state.showSheet}")
            assertEquals(player, state.selectedPlayer)
        } ?: run {
            assert(false){
                println("The player data is invalid")
            }
        }


    }

//    @Test
//    fun `when OnFollowToggle and player is not followed, should call follow usecase`() = runTest {
//        val player = PlayerEntity("Messi", TeamEntity("PSG",1), "image",17)
//        coEvery { getPlayerIsFollowedUseCase(player.name) } returns false
//
//        // when
//        viewModel.onEvent(HomeEvents.OnFollowToggle(player))
//
//        // then
//        coVerify { setPlayerFollowUseCase(player.name) }
//    }

    @Test
    fun `when OnSortClick, should reset pagination and fetch sorted list`() = runTest {
        // given
        val player = PlayerEntity("Messi", TeamEntity("PSG",1), "image",17)
//        viewModel.fetchDataWithPaginationAndSort(SortType.NONE,1,10)
        // when
        testDispatcher.scheduler.advanceUntilIdle() // Let coroutines run
        viewModel.onEvent(HomeEvents.OnSortClick(SortType.GOALS))
        testDispatcher.scheduler.advanceUntilIdle() // Let coroutines run
        val state = viewModel.homeState.value

        println("Start test... ${state.playersData}")
        // then
        assert(state.playersData?.map { it.name }?.contains(player.name) == true)
        assertEquals(SortType.GOALS, state.paginationEntity.currentSort)
    }



    @Test
    fun `on item reached from data base`() = runTest {

        println("Start test...")

        println("The first list size : ${viewModel.homeState.value.playersData?.size}")

        viewModel.onEvent(HomeEvents.OnSortClick(SortType.RANK))

        testDispatcher.scheduler.advanceUntilIdle() // Let coroutines run

        println("The first list size : ${viewModel.homeState.value.playersData?.size}")

//        viewModel.onEvent(HomeEvents.OnAddItemClick(mockModel))
//
//        testDispatcher.scheduler.advanceUntilIdle() // Let coroutines run
//
//        println(viewModel.homeState.value.selectedCargo?.id.toString() +  " | " +viewModel.homeState.value.selectedCargo?.isSelected)
//
//        assertEquals(4,viewModel.homeState.value.selectedCargo?.id)
//        assertEquals(true,viewModel.homeState.value.selectedCargo?.isSelected)

    }


}