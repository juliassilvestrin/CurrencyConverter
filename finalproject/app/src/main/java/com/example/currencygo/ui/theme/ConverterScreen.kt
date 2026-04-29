package com.example.currencygo.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

//this is the main converter screen where users convert between currencies
//basically the home screen of the app
@OptIn(ExperimentalMaterial3Api::class)
@Composable //data and callbacks recieved (mainact)
fun ConverterScreen(
    currencies: List<com.example.currencygo.data.Currency>,
    fromCurrency: String,
    toCurrency: String,
    amount: String,
    result: Double,
    onFromCurrencyChange: (String) -> Unit,
    onToCurrencyChange: (String) -> Unit,
    onAmountChange: (String) -> Unit,
    onSwapCurrencies: () -> Unit,
    onAddToFavorites: () -> Unit
) {
    // these control whether the dropdowns are open or closed
    // took me a while to figure out how to do dropdowns in compose lol
    var fromExpanded by remember { mutableStateOf(false) }
    var toExpanded by remember { mutableStateOf(false) }

    //green color
    val accentGreen = Color(0xFF2E7D32)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        //title at the top
        Text(
            text = "Currency Converter",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        //subtitle
        Text(
            text = "Fast and easy conversions",
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        //wrap everything in a card so it looks better
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                //this is where the user types in how much money they want to convert
                OutlinedTextField(
                    value = amount,
                    onValueChange = onAmountChange,
                    label = { Text("Amount") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))

                //dropdown for picking which currency to convert from
                ExposedDropdownMenuBox(
                    expanded = fromExpanded,
                    onExpandedChange = { fromExpanded = it }
                ) {
                    OutlinedTextField(
                        value = fromCurrency,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("From") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = fromExpanded) },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = fromExpanded,
                        onDismissRequest = { fromExpanded = false }
                    ) {
                        //loop through all currencies and show them in the dropdown
                        currencies.forEach { currency ->
                            DropdownMenuItem(
                                text = { Text("${currency.code} - ${currency.name}") },
                                onClick = {
                                    onFromCurrencyChange(currency.code)
                                    fromExpanded = false
                                }
                            )
                        }
                    }
                }

                //swap button so people can switch the order of the currency
                Button(
                    onClick = onSwapCurrencies,
                    modifier = Modifier.padding(vertical = 8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = accentGreen
                    )
                ) {
                    Text("Swap")
                }

                //dropdown for picking which currency to convert TO
                ExposedDropdownMenuBox(
                    expanded = toExpanded,
                    onExpandedChange = { toExpanded = it }
                ) {
                    OutlinedTextField(
                        value = toCurrency,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("To") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = toExpanded) },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = toExpanded,
                        onDismissRequest = { toExpanded = false }
                    ) {
                        currencies.forEach { currency ->
                            DropdownMenuItem(
                                text = { Text("${currency.code} - ${currency.name}") },
                                onClick = {
                                    onToCurrencyChange(currency.code)
                                    toExpanded = false
                                }
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        //this card shows the conversion result
        //i used primaryContainer color to make it stand out
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = accentGreen.copy(alpha = 0.1f)
            )
        ) {
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Result",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                //format to 2 decimal places so it looks nice
                Text(
                    text = String.format("%.2f %s", result, toCurrency),
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = accentGreen
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        //button to save this currency pair to favorites
        //uses room database to store it
        Button(
            onClick = onAddToFavorites,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = accentGreen
            )
        ) {
            Icon(
                imageVector = Icons.Default.Favorite,
                contentDescription = null,
                modifier = Modifier.padding(end = 8.dp)
            )
            Text("Add to Favorites")
        }

        Spacer(modifier = Modifier.height(8.dp))

        //shows when rates were last updated
        Text(
            text = "Rates updated today",
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}