package com.dicoding.eventapp.ui.detail

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri
import androidx.core.text.HtmlCompat
import androidx.lifecycle.ViewModelProvider
import coil.load
import com.dicoding.eventapp.R
import com.dicoding.eventapp.core.UiState
import com.dicoding.eventapp.databinding.ActivityDetailBinding
import com.dicoding.eventapp.utils.DateTimeUtils

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private lateinit var viewModel: DetailViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        val id = intent.getIntExtra(EXTRA_EVENT_ID, -1)
        if (id == -1) {
            finish()
            return
        }

        viewModel = ViewModelProvider(this, DetailViewModelFactory(this))[DetailViewModel::class.java]

        binding.errorLayout.btnRetry.setOnClickListener { viewModel.load(id, force = true) }

        viewModel.state.observe(this) { state ->
            when (state) {
                is UiState.Loading -> showLoading(true)
                is UiState.Success -> {
                    showLoading(false)
                    showError(false, null)

                    val e = state.data
                    val cover = e.mediaCover ?: e.imageLogo
                    binding.ivCover.load(cover) {
                        placeholder(R.drawable.ic_image_placeholder)
                        error(R.drawable.ic_image_placeholder)
                    }

                    binding.tvName.text = e.name ?: "-"
                    binding.tvOwner.text = getString(R.string.owner_format, e.ownerName ?: "-")
                    binding.tvBeginTime.text = getString(
                        R.string.begin_time_format,
                        DateTimeUtils.formatWib(e.beginTime)
                    )

                    val quota = e.quota ?: 0
                    val registrants = e.registrants ?: 0
                    val remaining = (quota - registrants).coerceAtLeast(0)
                    binding.tvQuota.text = getString(R.string.remaining_quota_format, remaining)

                    // Hilangkan tag <img> agar tidak muncul kotak placeholder "nyasar"
                    val sanitizedDescription = e.description.orEmpty()
                        .replace(Regex("<img[^>]*>"), "")
                        .trim()

                    binding.tvDescription.text = HtmlCompat.fromHtml(
                        sanitizedDescription,
                        HtmlCompat.FROM_HTML_MODE_LEGACY
                    )

                    binding.btnOpenLink.setOnClickListener {
                        val link = e.link ?: return@setOnClickListener
                        startActivity(Intent(Intent.ACTION_VIEW, link.toUri()))
                    }
                }

                is UiState.Error -> {
                    showLoading(false)
                    showError(true, state.message)
                }

                else -> Unit
            }
        }

        viewModel.load(id, force = false)
    }

    private fun showLoading(isLoading: Boolean) {
        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
    }

    private fun showError(isError: Boolean, msg: String?) {
        binding.errorLayout.root.visibility = if (isError) View.VISIBLE else View.GONE
        binding.errorLayout.tvError.text = msg ?: getString(R.string.error_generic)
    }

    companion object {
        const val EXTRA_EVENT_ID = "extra_event_id"
    }
}
