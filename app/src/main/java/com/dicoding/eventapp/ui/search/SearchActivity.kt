package com.dicoding.eventapp.ui.search

import android.os.Bundle
import android.view.Menu
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.dicoding.eventapp.R
import com.dicoding.eventapp.core.UiState
import com.dicoding.eventapp.databinding.ActivitySearchBinding
import com.dicoding.eventapp.ui.list.EventAdapter
import com.dicoding.eventapp.ui.list.EventClickListener

class SearchActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySearchBinding
    private lateinit var viewModel: SearchViewModel

    private lateinit var adapter: EventAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySearchBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        adapter = EventAdapter(EventClickListener(this))
        binding.rvResults.layoutManager = LinearLayoutManager(this)
        binding.rvResults.adapter = adapter

        viewModel = ViewModelProvider(this, SearchViewModelFactory(this))[SearchViewModel::class.java]

        binding.errorLayout.btnRetry.setOnClickListener {
            viewModel.retryLast()
        }

        viewModel.state.observe(this) { state ->
            when (state) {
                is UiState.Loading -> showLoading(true)
                is UiState.Success -> {
                    showLoading(false)
                    showError(false, null)
                    adapter.submitList(state.data)
                }
                is UiState.Error -> {
                    showLoading(false)
                    showError(true, state.message)
                }
                else -> Unit
            }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_search, menu)
        val searchItem = menu.findItem(R.id.action_search)
        val searchView = searchItem.actionView as SearchView
        searchView.queryHint = getString(R.string.search_hint)
        searchView.isIconified = false
        searchView.requestFocus()

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                val q = query.orEmpty().trim()
                if (q.isNotEmpty()) viewModel.search(q)
                return true
            }
            override fun onQueryTextChange(newText: String?): Boolean = false
        })

        return true
    }

    private fun showLoading(isLoading: Boolean) {
        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
    }

    private fun showError(isError: Boolean, msg: String?) {
        binding.errorLayout.root.visibility = if (isError) View.VISIBLE else View.GONE
        binding.errorLayout.tvError.text = msg ?: getString(R.string.error_generic)
    }
}
