package com.example.zenquotes.repo

import com.example.zenquotes.model.QuoteDao
import com.example.zenquotes.model.Quotes
import com.example.zenquotes.network.QuoteApiService
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

data class QuoteRepository @Inject constructor(
    private val api: QuoteApiService,
    private val dao: QuoteDao
) {
    suspend fun getRandomQuote(): Quotes {
        val response = api.getQuotes()

        if (response.isNotEmpty()) {
            return response.first()
        }
        else {
            throw Exception("No quotes found")
        }
    }

    suspend fun getAllQuotes(): Flow<List<Quotes>> {
        return dao.getAllQuotes()
    }


    suspend fun insertQuote(quote: Quotes) {
        dao.insertQuote(quote)
    }

    suspend fun deleteQuote(quote: Quotes) {
        dao.deleteQuote(quote)
    }
}
