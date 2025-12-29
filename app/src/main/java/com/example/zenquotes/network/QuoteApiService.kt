package com.example.zenquotes.network

import com.example.zenquotes.model.Quotes
import retrofit2.http.GET

interface QuoteApiService {

    @GET("random")
    suspend fun getQuotes(): List<Quotes>
}


