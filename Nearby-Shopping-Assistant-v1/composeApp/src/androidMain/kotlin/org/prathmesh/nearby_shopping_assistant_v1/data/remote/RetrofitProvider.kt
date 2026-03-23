package org.prathmesh.nearby_shopping_assistant_v1.data.remote

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitProvider {
    private const val BASE_URL = "https://api.geoapify.com/"

    fun geoapifyApi(): GeoapifyApi = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(OkHttpClient.Builder().addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BASIC
        }).build())
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(GeoapifyApi::class.java)
}