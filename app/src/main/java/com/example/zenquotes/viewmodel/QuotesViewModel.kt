package com.example.zenquotes.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.zenquotes.model.Quotes
import com.example.zenquotes.repo.QuoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class QuotesViewModel @Inject constructor(
    private val repository: QuoteRepository
): ViewModel() {

    private val _currentQuote = MutableStateFlow<Quotes?>(null)
    val currentQuote = _currentQuote.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    val savedQuotes = repository.getAllQuotes()


    init {
        loadRandomQuote()
    }

    fun loadRandomQuote() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val quote = repository.getRandomQuote()
                _currentQuote.value = quote
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }

        suspend fun saveQuote(quote: Quotes) {
            _currentQuote.value?.let { quote ->
                viewModelScope.launch {
                    repository.insertQuote(quote)
                }

            }

        }

        suspend fun deleteQuote(quote: Quotes) {
            viewModelScope.launch {
                repository.deleteQuote(quote)
            }
        }
    }
}