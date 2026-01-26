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
import dev.giussepr.finlog.feature_category.presentation.category_create.presentation.CategoryCreateRoot
import dev.giussepr.finlog.feature_category.presentation.category_list.CategoryListScreen
import dev.giussepr.finlog.core.presentation.components.FinlogDefaultTopBar
import dev.giussepr.finlog.core.presentation.components.FinlogBottomBar
import dev.giussepr.finlog.core.presentation.components.FinlogNavTopBar
import dev.giussepr.finlog.feature_credit_cards.CreditCardsScreen
import dev.giussepr.finlog.feature_home.presentation.HomeScreen
import dev.giussepr.finlog.feature_transactions.TransactionsScreen
import finlog.composeapp.generated.resources.Res
import finlog.composeapp.generated.resources.create_category
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavigationRoot() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route?.toRoute()

    val navTopBarTitle = when (currentRoute) {
        is Route.CategoryCreate -> Res.string.create_category
        else -> null
    }

    Scaffold(
        topBar = {
            when (currentRoute) {
                Route.Home, Route.Transactions, Route.CreditCards, Route.CategoryList -> FinlogDefaultTopBar()
                else -> FinlogNavTopBar(
                    title = if (navTopBarTitle != null) stringResource(navTopBarTitle) else "",
                    onNavigateBack = {
                        navController.popBackStack()
                    }
                )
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
                CategoryCreateRoot(
                )
            }
        }
    }
}
