package com.dicoding.eventapp.ui.list

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.dicoding.eventapp.data.api.ApiConfig
import com.dicoding.eventapp.data.repository.EventRepository

class ListEventViewModelFactory(
    context: Context,
    private val type: ListType
) : ViewModelProvider.Factory {

    private val appContext = context.applicationContext

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ListEventViewModel::class.java)) {
            val api = ApiConfig.getApiService()
            val repo = EventRepository(api)
            @Suppress("UNCHECKED_CAST")
            return ListEventViewModel(repo, type) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
