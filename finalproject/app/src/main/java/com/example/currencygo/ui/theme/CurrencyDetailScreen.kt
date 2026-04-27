package com.example.currencygo.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.currencygo.data.Currency
import com.example.currencygo.data.currencyToCountry

// shows details when you click on it
// just show flags and info
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CurrencyDetailScreen(
    currency: Currency?,
    onBackClick: () -> Unit
) {
    // green color for accents
    val accentGreen = Color(0xFF2E7D32)

    // if currency is null something went wrong
    if (currency == null) {
        Text("Currency not found")
        return
    }

    val countryCode = currencyToCountry[currency.code] ?: "us"

    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        // top bar with back button
        TopAppBar(
            title = { Text(currency.code) },
            navigationIcon = {
                IconButton(onClick = onBackClick) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Go back"
                    )
                }
            }
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // big flag image at the top
            AsyncImage(
                model = "https://flagcdn.com/w160/${countryCode}.png",//again the other api did not have flags
                contentDescription = "${currency.name} flag",
                modifier = Modifier.size(120.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // currency standing out a bit
            Text(
                text = currency.name,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = currency.code,
                fontSize = 20.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(24.dp))

            // card showing the exchange rate info
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = accentGreen.copy(alpha = 0.1f)
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Exchange Rate",
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    // shows how much 1 dollar equals in this currency
                    Text(
                        text = "1 USD = ${String.format("%.4f", currency.rate)} ${currency.code}",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = accentGreen
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // quick conversion examples so user can see common amounts
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Quick Conversions",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    // common amounts people might want to convert
                    QuickConvertRow("1 USD", String.format("%.2f %s", currency.rate, currency.code))
                    QuickConvertRow("10 USD", String.format("%.2f %s", currency.rate * 10, currency.code))
                    QuickConvertRow("100 USD", String.format("%.2f %s", currency.rate * 100, currency.code))
                    QuickConvertRow("1000 USD", String.format("%.2f %s", currency.rate * 1000, currency.code))
                }
            }
        }
    }
}

// helper to show one row in the quick conversions card
@Composable
fun QuickConvertRow(from: String, to: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = from,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = to,
            fontWeight = FontWeight.Medium
        )
    }
}