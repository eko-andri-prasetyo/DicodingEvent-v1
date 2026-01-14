package com.dicoding.eventapp.ui.detail

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dicoding.eventapp.core.UiState
import com.dicoding.eventapp.data.model.EventDetail
import com.dicoding.eventapp.data.repository.EventRepository
import kotlinx.coroutines.launch

class DetailViewModel(private val repo: EventRepository) : ViewModel() {

    private val _state = MutableLiveData<UiState<EventDetail>>(UiState.Idle)
    val state: LiveData<UiState<EventDetail>> = _state

    fun load(id: Int, force: Boolean) {
        if (!force && _state.value is UiState.Success) return

        _state.value = UiState.Loading
        viewModelScope.launch {
            val result = repo.getDetailEvent(id)
            _state.value = result.fold(
                onSuccess = { resp ->
                    val event = resp.event
                    if (event == null) UiState.Error("Data detail tidak ditemukan.")
                    else UiState.Success(event)
                },
                onFailure = { UiState.Error(it.message ?: "Gagal memuat detail. Cek koneksi internet.") }
            )
        }
    }
}
