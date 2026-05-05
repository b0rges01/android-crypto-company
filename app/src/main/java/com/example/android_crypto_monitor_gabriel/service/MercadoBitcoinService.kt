package com.example.android_crypto_monitor_gabriel.service

import com.example.android_crypto_monitor_gabriel.model.TickerResponse
import retrofit2.Response
import retrofit2.http.GET

interface MercadoBitcoinService {

    @GET("api/BTC/ticker/")
    suspend fun getTicker(): Response<TickerResponse>
}