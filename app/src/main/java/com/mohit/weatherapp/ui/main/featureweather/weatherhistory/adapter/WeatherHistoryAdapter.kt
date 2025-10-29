import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.mohit.weatherapp.data.model.WeatherResponse
import com.mohit.weatherapp.databinding.ItemWeatherHistoryBinding
import com.mohit.weatherapp.utils.common.Common

/**
 * Adapter for displaying a list of past weather data in a RecyclerView.
 *
 * @param items Mutable list of [WeatherResponse] representing weather history.
 */
class WeatherHistoryAdapter(
    private val items: MutableList<WeatherResponse> // List of weather history items
) : RecyclerView.Adapter<WeatherHistoryAdapter.HistoryViewHolder>() {

    /**
     * Updates the adapter with new weather data.
     *
     * @param newItems The new list of weather responses to display.
     */
    fun updateData(newItems: List<WeatherResponse>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    /**
     * ViewHolder that binds weather history item data to its view.
     */
    inner class HistoryViewHolder(
        private val binding: ItemWeatherHistoryBinding // Binding for item layout
    ) : RecyclerView.ViewHolder(binding.root) {

        /**
         * Binds a single weather item to UI components.
         *
         * @param item The [WeatherResponse] object containing weather details.
         */
        fun bind(item: WeatherResponse) {
            // Bind city name, temperature, and condition text
            binding.tvCity.text = item.name
            binding.tvTemp.text = Common.formatTemperature(item.main.temp)
            binding.tvCondition.text = item.weather.firstOrNull()?.main ?: "N/A"

            // Load weather icon dynamically
            val iconRes = Common.getWeatherIconRes(
                binding.root.context,
                item.weather.firstOrNull()?.main
            )
            Glide.with(binding.root.context)
                .load(iconRes)
                .into(binding.ivWeatherIcon)
        }
    }

    /**
     * Inflates the weather item layout and creates a [HistoryViewHolder].
     *
     * @param parent The parent view group.
     * @param viewType Type of the view (not used here).
     */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryViewHolder {
        val binding = ItemWeatherHistoryBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return HistoryViewHolder(binding)
    }

    /** Returns the total number of weather history items. */
    override fun getItemCount(): Int = items.size

    /**
     * Binds data to each item view at the given position.
     *
     * @param holder The ViewHolder for the item.
     * @param position Position of the item in the list.
     */
    override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
        holder.bind(items[position])
    }
}
