package com.vistebien.myapplication

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // ⚠️ REEMPLAZA "192.168.1.XX" con la Dirección IPv4 que te salió en el paso anterior
    private const val BASE_URL = "http://192.168.1.XX:8080/"

    val instance: ProductoApi by lazy {
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        retrofit.create(ProductoApi::class.java)
    }
}
