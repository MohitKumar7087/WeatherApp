package com.mohit.weatherapp.ui.main.featureweather.currentweather

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.mohit.weatherapp.R
import com.mohit.weatherapp.data.model.WeatherResponse
import com.mohit.weatherapp.databinding.FragmentWeatherBinding
import com.mohit.weatherapp.utils.common.Common
import com.mohit.weatherapp.utils.manager.LocationUtils
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

/** Fragment that displays the current weather information using location-based data. */
@AndroidEntryPoint
class CurrentWeatherFragment : Fragment() {

    private var _binding: FragmentWeatherBinding? = null  // View binding reference
    private val binding get() = _binding!!                // Non-nullable binding getter
    private val viewModel: CurrentWeatherViewModel by viewModels()  // Injected ViewModel instance

    /** Handles runtime location permission requests. */
    private val requestPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { permissions ->
            val granted = permissions.all { it.value }
            if (granted) {
                viewModel.initLocation(requireActivity())  // Start fetching location
            } else {
                binding.tvLocation.text = getString(R.string.location_permission_denied)
            }
        }

    /** Inflates the fragment layout using ViewBinding. */
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentWeatherBinding.inflate(inflater, container, false)
        return binding.root
    }

    /** Initializes observers and checks location permissions once the view is created. */
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupObservers()
        checkAndRequestPermissions()

    }

    /** Observes LiveData from ViewModel to update the UI with location and weather data. */
    private fun setupObservers() {
        // Observe location updates
        viewModel.location.observe(viewLifecycleOwner) { (lat, lon) ->
            lifecycleScope.launch {
                val address = LocationUtils.getAddressFromLatLon(requireContext(), lat, lon)
                binding.tvLocation.text = address
                viewModel.fetchWeather(lat, lon)
            }
        }

        // Observe weather data and update UI
        viewModel.weatherData.observe(viewLifecycleOwner) { weather ->
            updateWeatherUI(weather)
        }

        // Observe error messages
        viewModel.error.observe(viewLifecycleOwner) {
            binding.tvLocation.text = it
        }
    }

    /** Updates weather UI elements such as temperature, sunrise/sunset, and icon. */
    private fun updateWeatherUI(weather: WeatherResponse) {
        binding.tvTemperature.text = Common.formatTemperature(weather.main.temp)

        binding.tvSunrise.text =
            getString(R.string.sunrise, Common.formatUnixTimeToLocal(weather.sys.sunrise))
        binding.tvSunset.text =
            getString(R.string.sunset, Common.formatUnixTimeToLocal(weather.sys.sunset))

        val iconRes = Common.getWeatherIconRes(requireContext(), weather.weather.firstOrNull()?.main)
        Glide.with(requireContext()).load(iconRes).into(binding.ivWeatherIcon)
    }

    /** Checks if location permissions are granted; otherwise requests them. */
    private fun checkAndRequestPermissions() {
        val fineGranted = ContextCompat.checkSelfPermission(
            requireContext(),
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        val coarseGranted = ContextCompat.checkSelfPermission(
            requireContext(),
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        if (fineGranted && coarseGranted) {
            viewModel.initLocation(requireActivity())
        } else {
            requestPermissionLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }

    /** Cleans up binding reference to prevent memory leaks. */
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
