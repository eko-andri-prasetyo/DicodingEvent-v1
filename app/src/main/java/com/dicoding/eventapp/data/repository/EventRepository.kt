package com.dicoding.eventapp.data.repository

import com.dicoding.eventapp.data.api.ApiService
import com.dicoding.eventapp.data.model.DetailEventResponse
import com.dicoding.eventapp.data.model.EventResponse

class EventRepository(private val api: ApiService) {

    suspend fun getUpcomingEvents(): Result<EventResponse> = safeCall { api.getEvents(active = 1) }
    suspend fun getFinishedEvents(): Result<EventResponse> = safeCall { api.getEvents(active = 0) }
    suspend fun searchEvents(keyword: String): Result<EventResponse> = safeCall { api.searchEvents(keyword = keyword) }
    suspend fun getDetailEvent(id: Int): Result<DetailEventResponse> = safeCall { api.getDetailEvent(id) }

    private inline fun <T> safeCall(block: () -> T): Result<T> {
        return try {
            Result.success(block())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
