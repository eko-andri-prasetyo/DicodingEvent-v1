package com.dicoding.eventapp.ui.list

import android.content.Context
import android.content.Intent
import com.dicoding.eventapp.ui.detail.DetailActivity

class EventClickListener(private val context: Context) {
    fun onClick(id: Int) {
        val intent = Intent(context, DetailActivity::class.java).apply {
            putExtra(DetailActivity.EXTRA_EVENT_ID, id)
        }
        context.startActivity(intent)
    }
}
