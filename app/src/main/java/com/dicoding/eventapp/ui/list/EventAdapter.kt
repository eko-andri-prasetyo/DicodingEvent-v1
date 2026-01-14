package com.dicoding.eventapp.ui.list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.dicoding.eventapp.R
import com.dicoding.eventapp.utils.DateTimeUtils
import com.dicoding.eventapp.data.model.ListEventsItem
import com.dicoding.eventapp.databinding.ItemEventBinding

class EventAdapter(
    private val clickListener: EventClickListener
) : ListAdapter<ListEventsItem, EventAdapter.EventViewHolder>(DIFF_CALLBACK) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EventViewHolder {
        val binding = ItemEventBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return EventViewHolder(binding)
    }

    override fun onBindViewHolder(holder: EventViewHolder, position: Int) {
        holder.bind(getItem(position), clickListener)
    }

    class EventViewHolder(private val binding: ItemEventBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: ListEventsItem, clickListener: EventClickListener) {
            binding.tvTitle.text = item.name ?: "-"
            binding.tvSubtitle.text = DateTimeUtils.formatWib(item.beginTime)
            val imgUrl = item.mediaCover ?: item.imageLogo
            binding.ivCover.load(imgUrl) {
                crossfade(true)
                placeholder(R.drawable.ic_image_placeholder)
                error(R.drawable.ic_image_placeholder)
            }
            binding.root.setOnClickListener {
                val id = item.id ?: return@setOnClickListener
                clickListener.onClick(id)
            }
        }
    }

    companion object {
        val DIFF_CALLBACK = object : DiffUtil.ItemCallback<ListEventsItem>() {
            override fun areItemsTheSame(oldItem: ListEventsItem, newItem: ListEventsItem): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: ListEventsItem, newItem: ListEventsItem): Boolean {
                return oldItem == newItem
            }
        }
    }
}
