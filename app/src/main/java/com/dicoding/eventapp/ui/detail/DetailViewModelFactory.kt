package com.dicoding.eventapp.ui.detail

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.dicoding.eventapp.data.api.ApiConfig
import com.dicoding.eventapp.data.repository.EventRepository

class DetailViewModelFactory(context: Context) : ViewModelProvider.Factory {

    private val appContext = context.applicationContext

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DetailViewModel::class.java)) {
            val api = ApiConfig.getApiService()
            val repo = EventRepository(api)
            @Suppress("UNCHECKED_CAST")
            return DetailViewModel(repo) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
