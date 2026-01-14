package com.dicoding.eventapp.ui.list

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.dicoding.eventapp.R
import com.dicoding.eventapp.core.UiState
import com.dicoding.eventapp.databinding.FragmentListBinding

class FinishedFragment : Fragment(R.layout.fragment_list) {

    private var _binding: FragmentListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ListEventViewModel by viewModels { ListEventViewModelFactory(requireContext(), ListType.FINISHED) }

    private lateinit var adapter: EventAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentListBinding.bind(view)

        adapter = EventAdapter(EventClickListener(requireContext()))

        binding.rvEvents.layoutManager = LinearLayoutManager(requireContext())
        binding.rvEvents.adapter = adapter

        binding.swipeRefresh.setOnRefreshListener { viewModel.forceRefresh() }

        binding.errorLayout.btnRetry.setOnClickListener { viewModel.forceRefresh() }

        viewModel.state.observe(viewLifecycleOwner) { state ->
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

        viewModel.ensureLoaded()
    }

    private fun showLoading(isLoading: Boolean) {
        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        binding.swipeRefresh.isRefreshing = false
    }

    private fun showError(isError: Boolean, msg: String?) {
        binding.errorLayout.root.visibility = if (isError) View.VISIBLE else View.GONE
        binding.swipeRefresh.visibility = if (isError) View.GONE else View.VISIBLE
        if (isError) binding.swipeRefresh.isRefreshing = false
        binding.rvEvents.visibility = if (isError) View.GONE else View.VISIBLE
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