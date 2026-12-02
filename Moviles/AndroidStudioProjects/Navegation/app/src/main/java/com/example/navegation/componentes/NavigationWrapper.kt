package com.example.navegation.componentes

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.navegation.componentes.model.SettingModel
import com.example.navegation.componentes.screens.DetailScreen
import com.example.navegation.componentes.screens.HomeScreen
import com.example.navegation.componentes.screens.LoginScreen
import kotlin.reflect.typeOf

@Composable
fun NavigationWrapper(modifier: Modifier = Modifier) {
    val navController: NavHostController = rememberNavController()
    NavHost(navController = navController, startDestination = Login) {
        composable<Login> {
            LoginScreen(navigateToDetail = { navController.navigate(Home) })
        }
        composable<Home> {
            HomeScreen(
                navigateBack = { navController.popBackStack() },
                navigateToDetail = { id -> navController.navigate(Detail(id)) })
        }

        composable<Detail> { navBackStackEntry ->
            val detail = navBackStackEntry.toRoute<Detail>()
            DetailScreen(
                id = detail.id,
                navigateToSettings = { navController.navigate(Settings(it)) }
            )
        }

    }
}
