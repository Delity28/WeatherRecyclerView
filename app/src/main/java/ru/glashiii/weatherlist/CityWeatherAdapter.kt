package ru.glashiii.weatherlist

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import ru.glashiii.weatherlist.databinding.ItemCityWeatherBinding

data class CityWeatherItem(
    val city: String,
    val status: String,
    val temp: String
)

class CityWeatherAdapter(
    private val items: List<CityWeatherItem>
) : RecyclerView.Adapter<CityWeatherAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemCityWeatherBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCityWeatherBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.binding.cityName.text = item.city
        holder.binding.cityStatus.text = item.status
        holder.binding.cityTemp.text = item.temp
    }

    override fun getItemCount(): Int = items.size
}
