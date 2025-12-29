package com.example.zenquotes.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.zenquotes.model.Quotes
import com.example.zenquotes.viewmodel.QuotesViewModel

@Composable
fun QuoteScreen(
    viewModel: QuotesViewModel = viewModel()
) {
    val currentQuote by viewModel.currentQuote.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val savedQuotes by viewModel.savedQuotes.collectAsState(initial = emptyList())

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        Text("Zen Quotes 🧘", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth().height(200.dp),
            elevation = CardDefaults.cardElevation(8.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Box(modifier = Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.Center) {
                if (isLoading) {
                    CircularProgressIndicator(color = Color.White)
                } else {
                    currentQuote?.let { quote ->
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "\"${quote.quote}\"",
                                style = MaterialTheme.typography.titleLarge,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "- ${quote.author}",
                                style = MaterialTheme.typography.bodyMedium,
                                fontStyle = FontStyle.Italic
                            )
                        }
                    } ?: Text("Tap Refresh to get a quote!")
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))


        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            Button(onClick = { viewModel.loadRandomQuote() }) {
                Icon(Icons.Default.Refresh, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("New Quote")
            }


            Button(
                onClick = { viewModel.saveQuote(currentQuote!!) },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE91E63)) // Pink color
            ) {
                Icon(Icons.Default.Favorite, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Save")
            }
        }

        Divider(modifier = Modifier.padding(vertical = 24.dp))

        Text("My Collection 📚", style = MaterialTheme.typography.titleMedium)

        // --- 3. SAVED LIST (Room Data) 💾 ---
        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            items(savedQuotes) { quote ->
                SavedQuoteItem(quote = quote, onDelete = { viewModel.deleteQuote(quote) })
            }
        }
    }
}

@Composable
fun SavedQuoteItem(quote: Quotes, onDelete: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = quote.quote, style = MaterialTheme.typography.bodyLarge)
                Text(text = "- ${quote.author}", style = MaterialTheme.typography.labelSmall)
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Delete")
            }
        }
    }
}