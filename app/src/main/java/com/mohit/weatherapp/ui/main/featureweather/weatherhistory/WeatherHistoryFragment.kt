package com.mohit.weatherapp.ui.main.featureweather.weatherhistory

import WeatherHistoryAdapter
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.mohit.weatherapp.databinding.FragmentHistoryBinding
import dagger.hilt.android.AndroidEntryPoint

/**
 * Fragment that displays a list of previously fetched weather data.
 * Uses [WeatherHistoryViewModel] to observe and display weather history.
 */
@AndroidEntryPoint
class WeatherHistoryFragment : Fragment() {

    // View binding instance for accessing layout views
    private var _binding: FragmentHistoryBinding? = null

    // Non-null binding accessor
    private val binding get() = _binding!!

    // RecyclerView adapter for displaying weather history
    private lateinit var adapter: WeatherHistoryAdapter

    // ViewModel for managing weather history data
    private val viewModel: WeatherHistoryViewModel by viewModels()

    /**
     * Inflates the fragment layout.
     *
     * @param inflater LayoutInflater used to inflate the view.
     * @param container Optional parent view container.
     * @param savedInstanceState Saved instance state bundle.
     */
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    /**
     * Called after the view is created.
     * Sets up RecyclerView and observes ViewModel data.
     *
     * @param view Root view of the fragment.
     * @param savedInstanceState Previously saved instance state.
     */
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize adapter and RecyclerView
        adapter = WeatherHistoryAdapter(mutableListOf())
        binding.rvWeatherHistory.layoutManager = LinearLayoutManager(requireContext())
        binding.rvWeatherHistory.adapter = adapter

        // Observe weather history LiveData
        viewModel.weatherHistory.observe(viewLifecycleOwner) { list ->
            adapter.updateData(list)
        }

        // Load data only if not already loaded
        if (viewModel.weatherHistory.value.isNullOrEmpty()) {
            viewModel.loadWeatherHistory()
        }
    }

    /** Clears view binding reference to prevent memory leaks. */
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
