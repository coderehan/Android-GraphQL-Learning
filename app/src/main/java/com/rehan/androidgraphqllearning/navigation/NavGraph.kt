package com.rehan.androidgraphqllearning.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.rehan.androidgraphqllearning.presentation.continentlist.ContinentListScreen
import com.rehan.androidgraphqllearning.presentation.countrylist.CountryListScreen
import java.net.URLDecoder
import java.net.URLEncoder

sealed class Screen(val route: String) {
    data object ContinentList : Screen("continent_list")
    data object CountryList : Screen("country_list/{continentCode}/{continentName}") {
        fun createRoute(continentCode: String, continentName: String): String {
            val encodedName = URLEncoder.encode(continentName, "UTF-8")
            return "country_list/$continentCode/$encodedName"
        }
    }
}

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.ContinentList.route
    ) {
        composable(Screen.ContinentList.route) {
            ContinentListScreen(
                onContinentClick = { code, name ->
                    navController.navigate(Screen.CountryList.createRoute(code, name))
                }
            )
        }

        composable(
            route = Screen.CountryList.route,
            arguments = listOf(
                navArgument("continentCode") { type = NavType.StringType },
                navArgument("continentName") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val encodedName = backStackEntry.arguments?.getString("continentName") ?: ""
            val continentName = URLDecoder.decode(encodedName, "UTF-8")

            CountryListScreen(
                continentName = continentName,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}