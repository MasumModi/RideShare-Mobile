package org.rideshare.ride.presentation.rides_listing_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.rideshare.core.domain.onError
import org.rideshare.core.domain.onSuccess
import org.rideshare.core.presentation.toUiText
import org.rideshare.ride.data.dto.GetAllRidesRequestDto
import org.rideshare.ride.domain.RideData
import org.rideshare.ride.domain.RideRepository

@OptIn(FlowPreview::class)
class RideListViewModel(
    private val rideRepository: RideRepository
) : ViewModel() {

    private var cachedDriverRides: List<RideData> = emptyList()
    private var cachedPassengerRides: List<RideData> = emptyList()

    private var searchJob: Job? = null

    private val _state = MutableStateFlow(RideListState())
    val state = _state
        .onStart {
            // Always refresh data when the screen starts
            searchJob?.cancel()
            searchJob = searchRides("")
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            _state.value
        )

    fun onAction(action: RideListAction) {
        when (action) {
            is RideListAction.OnSearchQueryChange -> {
                _state.update { it.copy(searchQuery = action.query) }
                observeSearchQuery()
            }

            is RideListAction.OnRideSelected -> {
                TODO()
            }

            is RideListAction.OnTabSelected -> {
                _state.update { it.copy(selectedTabIndex = action.index) }
            }

            is RideListAction.OnRefresh -> {
                refreshRides()
            }
        }
    }

    fun refreshRides() {
        searchJob?.cancel()
        searchJob = searchRides("")
    }

    private fun observeSearchQuery() {
        state
            .map { it.searchQuery }
            .distinctUntilChanged()
            .debounce(500L)
            .onEach { query ->
                when {
                    query.isBlank() && cachedDriverRides.isNotEmpty() -> {
                        _state.update {
                            it.copy(
                                errorMessage = null,
                                driverRides = cachedDriverRides,
                                passengerRides = cachedPassengerRides
                            )
                        }
                    }
                    query.length >= 2 -> {
                        searchJob?.cancel()
                        searchJob = searchRides(query)
                    }
                }
            }
            .launchIn(viewModelScope)
    }

    private fun searchRides(query: String) = viewModelScope.launch {
        _state.update {
            it.copy(
                isLoading = true
            )
        }
        rideRepository
            .getAllRides(
                getAllRidesRequestData = GetAllRidesRequestDto(city = query)
            )
            .onSuccess { searchResults ->
                cachedDriverRides = searchResults.filter { ride ->
                    ride.isDriver
                }
                cachedPassengerRides = searchResults.filter { ride ->
                    !ride.isDriver
                }
                _state.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = null,
                        driverRides = cachedDriverRides,
                        passengerRides = cachedPassengerRides
                    )
                }
            }
            .onError { error ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        driverRides = emptyList(),
                        passengerRides = emptyList(),
                        errorMessage = error.toUiText()
                    )
                }
            }
    }
}