package dev.giussepr.finlog.core.presentation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import dev.giussepr.finlog.category.presentation.category_create.CategoryCreateScreen
import dev.giussepr.finlog.category.presentation.category_list.CategoryListScreen
import dev.giussepr.finlog.core.presentation.components.FinlogDefaultTopBar
import dev.giussepr.finlog.core.presentation.components.FinlogBottomBar
import dev.giussepr.finlog.credit_cards.CreditCardsScreen
import dev.giussepr.finlog.home.presentation.HomeScreen
import dev.giussepr.finlog.transactions.TransactionsScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavigationRoot() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route?.toRoute()

    Scaffold(
        topBar = {
            when (currentRoute) {
                Route.Home, Route.Transactions, Route.CreditCards, Route.CategoryList -> FinlogDefaultTopBar()
                else -> Unit
            }
        },
        bottomBar = {
            when (currentRoute) {
                Route.Home, Route.Transactions, Route.CreditCards, Route.CategoryList -> FinlogBottomBar(
                    navController
                )

                else -> Unit
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Route.Home,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable<Route.Home> {
                HomeScreen()
            }

            composable<Route.Transactions> {
                TransactionsScreen()
            }

            composable<Route.CreditCards> {
                CreditCardsScreen()
            }

            composable<Route.CategoryList> {
                CategoryListScreen(
                    onCreateCategoryClick = {
                        navController.navigate(route = Route.CategoryCreate)
                    }
                )
            }

            composable<Route.CategoryCreate> {
                CategoryCreateScreen()
            }
        }
    }
}
