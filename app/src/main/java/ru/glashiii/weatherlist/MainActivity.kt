package ru.glashiii.weatherlist

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import ru.glashiii.weatherlist.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.rootContainer) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(bars.left + 16, bars.top + 16, bars.right + 16, bars.bottom + 16)
            insets
        }

        val cities = listOf(
            CityWeatherItem("Москва", "Облачно, ветер 5 м/с", "−4°C"),
            CityWeatherItem("Санкт-Петербург", "Снег, влажность 88%", "−2°C"),
            CityWeatherItem("Казань", "Ясно, без осадков", "−7°C"),
            CityWeatherItem("Новосибирск", "Морозно", "−18°C"),
            CityWeatherItem("Сочи", "Дождь", "+9°C"),
            CityWeatherItem("Екатеринбург", "Пасмурно", "−11°C"),
            CityWeatherItem("Владивосток", "Солнечно, ветрено", "−6°C"),
            CityWeatherItem("Калининград", "Туман", "+3°C")
        )

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = CityWeatherAdapter(cities)
    }
}
