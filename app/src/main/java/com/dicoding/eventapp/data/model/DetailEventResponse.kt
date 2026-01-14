package com.dicoding.eventapp.data.model

import com.google.gson.annotations.SerializedName

data class DetailEventResponse(
    @SerializedName("error")
    val error: Boolean? = null,

    @SerializedName("message")
    val message: String? = null,

    @SerializedName("event")
    val event: EventDetail? = null
)

data class EventDetail(
    @SerializedName("id")
    val id: Int? = null,

    @SerializedName("name")
    val name: String? = null,

    @SerializedName("summary")
    val summary: String? = null,

    @SerializedName("description")
    val description: String? = null,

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

    /**
     * Catatan reviewer: field dari API adalah "registrants" (plural).
     * Kita pakai properti registrants supaya jelas.
     */
    @SerializedName(value = "registrants", alternate = ["registrant"])
    val registrants: Int? = null,

    @SerializedName("link")
    val link: String? = null
)
