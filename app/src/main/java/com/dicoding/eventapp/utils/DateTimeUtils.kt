package com.dicoding.eventapp.utils

import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone

object DateTimeUtils {
    private val inputFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale("in", "ID")).apply {
        timeZone = TimeZone.getTimeZone("Asia/Jakarta")
    }
    private val outputFormat = SimpleDateFormat("dd MMM yyyy, HH.mm 'WIB'", Locale("in", "ID")).apply {
        timeZone = TimeZone.getTimeZone("Asia/Jakarta")
    }

    fun formatWib(raw: String?): String {
        if (raw.isNullOrBlank()) return "-"
        return try {
            val date = inputFormat.parse(raw)
            if (date != null) outputFormat.format(date) else raw
        } catch (_: Exception) {
            raw
        }
    }
}
