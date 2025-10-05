package com.example.weathernow.data.network

import com.example.weathernow.data.model.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Query

interface WeatherApiService {

    @Headers(
        "X-RapidAPI-Host: community-open-weather-map.p.rapidapi.com",
        "X-RapidAPI-Key: YOUR_API_KEY_HERE"
    )
    @GET("weather")
    suspend fun getCurrentWeather(
        @Query("q") city: String,
        @Query("units") units: String = "metric"
    ): WeatherResponse
}
