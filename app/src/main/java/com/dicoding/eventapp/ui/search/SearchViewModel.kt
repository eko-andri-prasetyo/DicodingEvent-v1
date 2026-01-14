package com.dicoding.eventapp.ui.search

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dicoding.eventapp.core.UiState
import com.dicoding.eventapp.data.model.ListEventsItem
import com.dicoding.eventapp.data.repository.EventRepository
import kotlinx.coroutines.launch

class SearchViewModel(private val repo: EventRepository) : ViewModel() {

    private val _state = MutableLiveData<UiState<List<ListEventsItem>>>(UiState.Idle)
    val state: LiveData<UiState<List<ListEventsItem>>> = _state

    private var lastQuery: String? = null

    fun search(query: String) {
        lastQuery = query
        _state.value = UiState.Loading
        viewModelScope.launch {
            val result = repo.searchEvents(query)
            _state.value = result.fold(
                onSuccess = { resp ->
                    val data = resp.listEvents
                    if (data.isEmpty()) UiState.Error("Tidak ada event yang cocok dengan kata kunci: $query")
                    else UiState.Success(data)
                },
                onFailure = { UiState.Error(it.message ?: "Gagal melakukan pencarian. Cek koneksi internet.") }
            )
        }
    }

    fun retryLast() {
        val q = lastQuery ?: return
        search(q)
    }
}
