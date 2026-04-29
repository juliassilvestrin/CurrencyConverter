package com.example.currencygo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.*
import com.example.currencygo.data.AppDatabase
import com.example.currencygo.data.CurrencyApiService
import com.example.currencygo.data.CurrencyRepository
import com.example.currencygo.ui.*
import com.example.currencygo.ui.theme.CurrencyGoTheme

//everything gets connected here
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //services c
        val apiService = CurrencyApiService()
        val database = AppDatabase.getDatabase(this)
        val repository = CurrencyRepository(apiService, database.favoritePairDao())
        //pas repo to the app
        setContent {
            CurrencyGoTheme {
                CurrencyGoApp(repository)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CurrencyGoApp(repository: CurrencyRepository) {
    //use the factrory to create the viewmodel with the repository
    val viewModel: CurrencyViewModel = viewModel(
        factory = ViewModelCreate(repository)
    )

    //navigation controller
    val navController = rememberNavController()

    //collect all the state from viewmodel
    val currencies by viewModel.currencies.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val fromCurrency by viewModel.fromCurrency.collectAsState()
    val toCurrency by viewModel.toCurrency.collectAsState()
    val amount by viewModel.amount.collectAsState()
    val result by viewModel.result.collectAsState()
    val favorites by viewModel.favorites.collectAsState()

    //nav items
    //route icon label
    val navItems = listOf(
        Triple(Routes.CONVERTER, Icons.Default.Home, "Convert"),
        Triple(Routes.CURRENCY_LIST, Icons.Default.List, "Currencies"),
        Triple(Routes.FAVORITES, Icons.Default.Favorite, "Favorites"),
        Triple(Routes.SETTINGS, Icons.Default.Settings, "Settings")
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                navItems.forEach { (route, icon, label) ->
                    NavigationBarItem(
                        icon = { Icon(icon, contentDescription = label) },
                        label = { Text(label) },
                        selected = currentDestination?.hierarchy?.any { it.route == route } == true,
                        onClick = {
                            navController.navigate(route) {
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.CONVERTER, //show converter screen when open app
            modifier = Modifier.padding(innerPadding) //so nothing goes under the nav
        ) {
            //converter screen
            composable(Routes.CONVERTER) {
                //show loading or error or the actual screen
                if (isLoading) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = androidx.compose.ui.Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                } else if (error != null) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = androidx.compose.ui.Alignment.Center
                    ) {
                        Text("Error: $error")
                    }
                } else { //pass al data
                    ConverterScreen(
                        currencies = currencies,
                        fromCurrency = fromCurrency,
                        toCurrency = toCurrency,
                        amount = amount,
                        result = result,
                        onFromCurrencyChange = { viewModel.setFromCurrency(it) },
                        onToCurrencyChange = { viewModel.setToCurrency(it) },
                        onAmountChange = { viewModel.setAmount(it) },
                        onSwapCurrencies = { viewModel.swapCurrencies() },
                        onAddToFavorites = { viewModel.addToFavorites() }
                    )
                }
            }

            //get data and callbacks(viewmodel) tio updated data when suer

            //currency list screen
            composable(Routes.CURRENCY_LIST) {
                CurrencyListScreen(
                    currencies = currencies,
                    onCurrencyClick = { code ->
                        navController.navigate("currency_detail/$code")
                    }
                )
            }

            //currency detail screen
            composable(Routes.CURRENCY_DETAIL) { backStackEntry ->
                val code = backStackEntry.arguments?.getString("code") ?: ""
                val currency = currencies.find { it.code == code }
                CurrencyDetailScreen(
                    currency = currency,
                    onBackClick = { navController.popBackStack() }
                )
            }

            //favorites screen
            composable(Routes.FAVORITES) {
                FavoritesScreen(
                    favorites = favorites,
                    onFavoriteClick = { favorite ->
                        //load the favorite pair into converter and go there
                        viewModel.loadFavoritePair(favorite)
                        navController.navigate(Routes.CONVERTER)
                    },
                    onDeleteClick = { favorite ->
                        viewModel.deleteFavorite(favorite)
                    }
                )
            }

            //settings screen
            composable(Routes.SETTINGS) {
                SettingsScreen(
                    currencies = currencies, // for the dropdown
                    defaultCurrency = fromCurrency,
                    onDefaultCurrencyChange = { viewModel.setFromCurrency(it) }
                )
            }
        }
    }
}