package com.dicoding.eventapp.core

import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone

object DateTimeUtils {

    /**
     * Input contoh dari API: "2026-01-15 19:00:00"
     * Output: "15 Jan 2026, 19.00 WIB"
     *
     * Catatan:
     * - API Dicoding Events umumnya sudah WIB.
     * - Kalau parsing gagal, fungsi mengembalikan string aslinya.
     */
    fun formatWib(raw: String?): String {
        val value = raw?.trim().orEmpty()
        if (value.isEmpty()) return ""

        val input = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale("in", "ID"))
        input.timeZone = TimeZone.getTimeZone("Asia/Jakarta")

        val output = SimpleDateFormat("dd MMM yyyy, HH.mm 'WIB'", Locale("in", "ID"))
        output.timeZone = TimeZone.getTimeZone("Asia/Jakarta")

        return try {
            val date = input.parse(value) ?: return value
            output.format(date)
        } catch (_: ParseException) {
            value
        } catch (_: Exception) {
            value
        }
    }
}
