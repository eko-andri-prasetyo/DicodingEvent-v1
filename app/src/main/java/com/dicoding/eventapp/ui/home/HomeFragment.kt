package com.dicoding.eventapp.ui.home

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.dicoding.eventapp.R
import com.dicoding.eventapp.core.UiState
import com.dicoding.eventapp.databinding.FragmentHomeBinding
import com.dicoding.eventapp.ui.list.EventAdapter
import com.dicoding.eventapp.ui.list.EventClickListener

class HomeFragment : Fragment(R.layout.fragment_home) {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by viewModels { HomeViewModelFactory(requireContext()) }

    private lateinit var upcomingAdapter: EventAdapter
    private lateinit var finishedAdapter: EventAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentHomeBinding.bind(view)

        upcomingAdapter = EventAdapter(EventClickListener(requireContext()))
        finishedAdapter = EventAdapter(EventClickListener(requireContext()))

        binding.rvUpcoming.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = upcomingAdapter
        }

        binding.rvFinished.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = finishedAdapter
        }

        binding.swipeRefresh.setOnRefreshListener {
            viewModel.forceRefresh()
        }

        observe()
        viewModel.ensureLoaded()
    }

    private fun observe() {
        viewModel.upcomingState.observe(viewLifecycleOwner) { state ->
            renderUpcoming(state)
        }
        viewModel.finishedState.observe(viewLifecycleOwner) { state ->
            renderFinished(state)
        }
    }

    private fun renderUpcoming(state: UiState<List<com.dicoding.eventapp.data.model.ListEventsItem>>) {
        when (state) {
            is UiState.Loading -> showLoading(true)
            is UiState.Success -> {
                upcomingAdapter.submitList(state.data.take(5))
                showLoading(false)
                showError(false, null)
            }
            is UiState.Error -> {
                showLoading(false)
                showError(true, state.message)
            }
            else -> Unit
        }
    }

    private fun renderFinished(state: UiState<List<com.dicoding.eventapp.data.model.ListEventsItem>>) {
        when (state) {
            is UiState.Loading -> showLoading(true)
            is UiState.Success -> {
                finishedAdapter.submitList(state.data.take(5))
                showLoading(false)
                showError(false, null)
            }
            is UiState.Error -> {
                showLoading(false)
                showError(true, state.message)
            }
            else -> Unit
        }
    }

    private fun showLoading(isLoading: Boolean) {
        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        binding.swipeRefresh.isRefreshing = false
    }

    private fun showError(isError: Boolean, msg: String?) {
        binding.errorLayout.root.visibility = if (isError) View.VISIBLE else View.GONE
        binding.swipeRefresh.visibility = if (isError) View.GONE else View.VISIBLE
        if (isError) binding.swipeRefresh.isRefreshing = false

        binding.errorLayout.tvError.text = msg ?: getString(R.string.error_generic)
        binding.errorLayout.btnRetry.setOnClickListener {
            viewModel.forceRefresh()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}