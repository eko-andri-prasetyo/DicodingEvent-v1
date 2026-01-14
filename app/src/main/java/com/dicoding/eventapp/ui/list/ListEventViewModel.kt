package com.dicoding.eventapp.ui.list

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dicoding.eventapp.core.UiState
import com.dicoding.eventapp.data.model.ListEventsItem
import com.dicoding.eventapp.data.repository.EventRepository
import kotlinx.coroutines.launch

class ListEventViewModel(
    private val repo: EventRepository,
    private val type: ListType
) : ViewModel() {

    private val _state = MutableLiveData<UiState<List<ListEventsItem>>>(UiState.Idle)
    val state: LiveData<UiState<List<ListEventsItem>>> = _state

    fun ensureLoaded() {
        if (_state.value is UiState.Success) return
        load(force = false)
    }

    fun forceRefresh() {
        load(force = true)
    }

    private fun load(force: Boolean) {
        if (!force && _state.value is UiState.Success) return
        _state.value = UiState.Loading
        viewModelScope.launch {
            val result = when (type) {
                ListType.UPCOMING -> repo.getUpcomingEvents()
                ListType.FINISHED -> repo.getFinishedEvents()
            }
            _state.value = result.fold(
                onSuccess = { UiState.Success(it.listEvents) },
                onFailure = { UiState.Error(it.message ?: "Gagal memuat data. Cek koneksi internet.") }
            )
        }
    }
}
