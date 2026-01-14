package com.dicoding.eventapp.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dicoding.eventapp.core.UiState
import com.dicoding.eventapp.data.model.ListEventsItem
import com.dicoding.eventapp.data.repository.EventRepository
import kotlinx.coroutines.launch

class HomeViewModel(private val repo: EventRepository) : ViewModel() {

    private val _upcomingState = MutableLiveData<UiState<List<ListEventsItem>>>(UiState.Idle)
    val upcomingState: LiveData<UiState<List<ListEventsItem>>> = _upcomingState

    private val _finishedState = MutableLiveData<UiState<List<ListEventsItem>>>(UiState.Idle)
    val finishedState: LiveData<UiState<List<ListEventsItem>>> = _finishedState

    fun ensureLoaded() {
        val upcomingLoaded = _upcomingState.value is UiState.Success
        val finishedLoaded = _finishedState.value is UiState.Success
        if (!upcomingLoaded) loadUpcoming()
        if (!finishedLoaded) loadFinished()
    }

    fun forceRefresh() {
        loadUpcoming(force = true)
        loadFinished(force = true)
    }

    private fun loadUpcoming(force: Boolean = false) {
        if (!force && _upcomingState.value is UiState.Success) return
        _upcomingState.value = UiState.Loading
        viewModelScope.launch {
            val result = repo.getUpcomingEvents()
            _upcomingState.value = result.fold(
                onSuccess = { UiState.Success(it.listEvents) },
                onFailure = { UiState.Error(it.message ?: "Gagal memuat data. Cek koneksi internet.") }
            )
        }
    }

    private fun loadFinished(force: Boolean = false) {
        if (!force && _finishedState.value is UiState.Success) return
        _finishedState.value = UiState.Loading
        viewModelScope.launch {
            val result = repo.getFinishedEvents()
            _finishedState.value = result.fold(
                onSuccess = { UiState.Success(it.listEvents) },
                onFailure = { UiState.Error(it.message ?: "Gagal memuat data. Cek koneksi internet.") }
            )
        }
    }
}
