package com.dicoding.eventapp.data.model

import com.google.gson.annotations.SerializedName

data class EventResponse(
    @SerializedName("error")
    val error: Boolean? = null,

    @SerializedName("message")
    val message: String? = null,

    @SerializedName("listEvents")
    val listEvents: List<ListEventsItem> = listOf()
)

data class ListEventsItem(
    @SerializedName("id")
    val id: Int? = null,

    @SerializedName("name")
    val name: String? = null,

    @SerializedName("summary")
    val summary: String? = null,

    @SerializedName("imageLogo")
    val imageLogo: String? = null,

    @SerializedName("mediaCover")
    val mediaCover: String? = null,

    @SerializedName("ownerName")
    val ownerName: String? = null,

    @SerializedName("beginTime")
    val beginTime: String? = null,

    @SerializedName("quota")
    val quota: Int? = null,

    @SerializedName(value = "registrant", alternate = ["registrants"])
    val registrant: Int? = null,

    @SerializedName("link")
    val link: String? = null
)
