package com.example.apiapp.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import okhttp3.OkHttpClient



class retrofitBuilder {

    fun build(): Retrofit {

        val client = OkHttpClient.Builder()
            .addInterceptor { chain ->

                val newRequest = chain.request().newBuilder()
                    .addHeader("X-APIKEY", "1036e993-cc52-4683-b0be-9c2132643390")
                    .build()

                chain.proceed(newRequest)
            }
            .build()

        return Retrofit.Builder()
            .baseUrl("https://holodex.net/api/v2/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}
