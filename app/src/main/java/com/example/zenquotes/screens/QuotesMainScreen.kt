package com.example.zenquotes.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material.icons.rounded.BookmarkAdd
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.zenquotes.model.Quotes
import com.example.zenquotes.viewmodel.QuotesViewModel

// Define some custom "Zen" colors locally for this screen
private val ZenDark = Color(0xFF2C3E50)
private val ZenCream = Color(0xFFFDFBF7)
private val ZenAccent = Color(0xFFE67E22)
private val ZenGreen = Color(0xFF27AE60)

@Composable
fun QuoteScreen(
    viewModel: QuotesViewModel = viewModel()
) {
    val currentQuote by viewModel.currentQuote.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val savedQuotes by viewModel.savedQuotes.collectAsState(initial = emptyList())

    // A subtle background gradient
    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(Color(0xFFECE9E6), Color(0xFFFFFFFF))
    )

    Scaffold(
        containerColor = Color.Transparent,
        modifier = Modifier.background(backgroundBrush)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // 1. Header
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "DAILY ZEN",
                style = MaterialTheme.typography.labelMedium.copy(
                    letterSpacing = 2.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Gray
                )
            )
            Spacer(modifier = Modifier.height(20.dp))

            // 2. The Hero Quote Card
            HeroQuoteCard(
                quote = currentQuote,
                isLoading = isLoading,
                modifier = Modifier.weight(0.55f) // Takes up upper half
            )

            Spacer(modifier = Modifier.height(24.dp))

            // 3. Action Buttons (Pill shaped)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ActionButton(
                    text = "New Wisdom",
                    icon = Icons.Rounded.Refresh,
                    color = ZenDark,
                    modifier = Modifier.weight(1f),
                    onClick = { viewModel.loadRandomQuote() }
                )

                ActionButton(
                    text = "Save",
                    icon = Icons.Rounded.BookmarkAdd,
                    color = ZenAccent, // Orange/Pink accent
                    modifier = Modifier.weight(1f),
                    onClick = {
                        currentQuote?.let { viewModel.saveQuote(it) }
                    }
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // 4. Saved Collection Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Your Collection",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Serif
                    )
                )
                Spacer(modifier = Modifier.weight(1f))
                Badge(containerColor = ZenDark) {
                    Text(
                        text = "${savedQuotes.size}",
                        color = Color.White,
                        modifier = Modifier.padding(4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 5. Saved List
            LazyColumn(
                modifier = Modifier
                    .weight(0.45f) // Takes remaining space
                    .fillMaxWidth(),
                contentPadding = PaddingValues(bottom = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(savedQuotes) { quote ->
                    SavedQuoteItem(quote = quote, onDelete = { viewModel.deleteQuote(quote) })
                }
            }
        }
    }
}

@Composable
fun HeroQuoteCard(
    quote: Quotes?,
    isLoading: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(32.dp),
        colors = CardDefaults.cardColors(containerColor = ZenCream),
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            // Background Decorative Icon
            Icon(
                imageVector = Icons.Default.FormatQuote,
                contentDescription = null,
                tint = Color.Black.copy(alpha = 0.05f),
                modifier = Modifier
                    .size(120.dp)
                    .align(Alignment.TopStart)
            )

            if (isLoading) {
                CircularProgressIndicator(
                    color = ZenDark,
                    strokeWidth = 3.dp,
                    modifier = Modifier.size(48.dp)
                )
            } else {
                // Animated transition for text
                AnimatedContent(
                    targetState = quote,
                    transitionSpec = {
                        fadeIn(animationSpec = tween(600)) + scaleIn() togetherWith
                                fadeOut(animationSpec = tween(300))
                    }, label = "QuoteAnimation"
                ) { targetQuote ->
                    if (targetQuote != null) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = targetQuote.quote,
                                style = MaterialTheme.typography.headlineSmall.copy(
                                    fontFamily = FontFamily.Serif, // Serif looks more "Book-like"
                                    fontStyle = FontStyle.Italic,
                                    lineHeight = 32.sp
                                ),
                                textAlign = TextAlign.Center,
                                color = ZenDark
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "— ${targetQuote.author}",
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 1.sp
                                ),
                                color = Color.Gray
                            )
                        }
                    } else {
                        Text("Tap 'New Wisdom' to begin.", style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        }
    }
}

@Composable
fun ActionButton(
    text: String,
    icon: ImageVector,
    color: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier.fillMaxHeight(),
        colors = ButtonDefaults.buttonColors(containerColor = color),
        shape = RoundedCornerShape(16.dp),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp, pressedElevation = 1.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(imageVector = icon, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = text, style = MaterialTheme.typography.labelLarge)
        }
    }
}

@Composable
fun SavedQuoteItem(quote: Quotes, onDelete: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        shadowElevation = 2.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = quote.quote,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontFamily = FontFamily.Serif,
                        color = ZenDark
                    ),
                    maxLines = 2
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = quote.author,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Gray
                )
            }

            IconButton(onClick = onDelete) {
                Icon(
                    Icons.Default.Delete,
                    contentDescription = "Delete",
                    tint = Color(0xFFFF6B6B) // Soft Red
                )
            }
        }
    }
}