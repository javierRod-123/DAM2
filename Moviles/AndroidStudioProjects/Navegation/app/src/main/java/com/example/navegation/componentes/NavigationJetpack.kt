package com.example.navegation.componentes

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.navegation.componentes.screens.LoginScreen

@Composable
fun NavigationWrapper(modifier: Modifier = Modifier) {
    val navController: NavHostController = rememberNavController()
    NavHost(navController = navController, startDestination = Login) {
        composable<Login> {
            LoginScreen(navigateToDetail = { navController.navigate(Home) })
        }
        composable<Home> {
            HomeScreen(navigateBack = { navController.popBackStack() })
            navigateToDetail = { id -> navController.navigate(Detail(id)) }
        }

        composable<Detail> { navBackStackEntry ->
            val detail = navBackStackEntry.toRoute<Detail>()
            DetailScreen(id = detail.id)
        }

    }
}
