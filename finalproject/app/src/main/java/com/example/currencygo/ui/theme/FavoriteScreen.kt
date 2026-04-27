package com.example.currencygo.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.currencygo.data.FavoritePair

// shows the favorites pair
// uses room database to store them
@Composable
fun FavoritesScreen(
    favorites: List<FavoritePair>,
    onFavoriteClick: (FavoritePair) -> Unit,
    onDeleteClick: (FavoritePair) -> Unit
) {
    // green color for accents
    val accentGreen = Color(0xFF2E7D32)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Favorites",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = if (favorites.isEmpty()) "Your saved currency pairs" else "${favorites.size} saved pairs",
            fontSize = 14.sp,
            color = accentGreen,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // if no favorites show this message
        if (favorites.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = accentGreen.copy(alpha = 0.1f)
                    )
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(32.dp)
                    ) {
                        // star icon instead of emoji
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            modifier = Modifier.size(64.dp),
                            tint = accentGreen
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "No favorites yet!",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Save currency pairs from the converter for quick access",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        } else {
            // show list of favorites
            LazyColumn {
                items(favorites) { favorite ->
                    FavoriteItem(
                        favorite = favorite,
                        onClick = { onFavoriteClick(favorite) },
                        onDeleteClick = { onDeleteClick(favorite) }
                    )
                }
            }
        }
    }
}

// one row in the favorites list
// shows the currency pair and a delete button
@Composable
fun FavoriteItem(
    favorite: FavoritePair,
    onClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    // green color for accents
    val accentGreen = Color(0xFF2E7D32)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // small star icon on the left
            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = null,
                tint = accentGreen,
                modifier = Modifier
                    .size(24.dp)
                    .padding(end = 8.dp)
            )

            // shows like usd to eur
            Text(
                text = "${favorite.fromCurrency} → ${favorite.toCurrency}",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.weight(1f)
            )

            // delete button on the right
            IconButton(onClick = onDeleteClick) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete favorite",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}