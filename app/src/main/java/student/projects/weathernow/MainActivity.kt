package com.example.weathernow.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.example.weathernow.data.network.WeatherApiService
import com.example.weathernow.data.repository.WeatherRepository
import kotlinx.coroutines.launch
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : ComponentActivity() {

    private lateinit var viewModel: WeatherViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // Using XML UI

        // OkHttp with logging
        val client = OkHttpClient.Builder()
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            }).build()

        // Retrofit setup
        val retrofit = Retrofit.Builder()
            .baseUrl("https://community-open-weather-map.p.rapidapi.com/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(WeatherApiService::class.java)
        val repository = WeatherRepository(api)
        viewModel = WeatherViewModel(repository)

        // Example fetch for "London"
        lifecycleScope.launch {
            viewModel.fetchWeather("London")
            viewModel.weather.collect { weather ->
                weather?.let {
                    println("Temp: ${it.main.temp}, Condition: ${it.weather[0].description}")
                }
            }
        }
    }
}
