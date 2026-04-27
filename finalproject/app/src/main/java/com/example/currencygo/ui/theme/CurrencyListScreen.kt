package com.example.currencygo.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.currencygo.data.Currency
import com.example.currencygo.data.currencyToCountry

// list of all the currencies
// user can search and click on one to see more details
@Composable
fun CurrencyListScreen(
    currencies: List<Currency>,
    onCurrencyClick: (String) -> Unit
) {
    // for the search bar
    var searchQuery by remember { mutableStateOf("") }

    // green color for accents
    val accentGreen = Color(0xFF2E7D32)

    // filter currencies based on what user types in search
    // checks both code and name so user can search either way
    val filteredCurrencies = currencies.filter {
        it.code.contains(searchQuery, ignoreCase = true) ||
                it.name.contains(searchQuery, ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Currencies",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        // shows how many currencies are available
        Text(
            text = "${currencies.size} currencies available",
            fontSize = 14.sp,
            color = accentGreen,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // search bar to find things faster
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = { Text("Search") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        )

        // using lazycolumn cause theres a lot of currencies
        LazyColumn {
            items(filteredCurrencies) { currency ->
                CurrencyItem(
                    currency = currency,
                    onClick = { onCurrencyClick(currency.code) }
                )
            }
        }
    }
}

// one row in the currency list
// shows flag name and stuff
@Composable
fun CurrencyItem(
    currency: Currency,
    onClick: () -> Unit
) {
    // green color for the rate
    val accentGreen = Color(0xFF2E7D32)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // flag image from flagcdn.com (the other api did not have the flags)
            // coil handles loading it from the internet
            val countryCode = currencyToCountry[currency.code] ?: "us"
            AsyncImage(
                model = "https://flagcdn.com/w80/${countryCode}.png",
                contentDescription = "${currency.name} flag",
                modifier = Modifier.size(40.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            // currency code and name
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = currency.code,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = currency.name,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // exchange rate on the right side
            Text(
                text = String.format("%.4f", currency.rate),
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = accentGreen
            )
        }
    }
}