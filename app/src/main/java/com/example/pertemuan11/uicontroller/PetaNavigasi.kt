package com.example.pertemuan11.uicontroller

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.pertemuan11.uicontroller.route.DestinasiDetail
import com.example.pertemuan11.uicontroller.route.DestinasiEdit
import com.example.pertemuan11.uicontroller.route.DestinasiEntry
import com.example.pertemuan11.uicontroller.route.DestinasiHome
import com.example.pertemuan11.view.DetailSiswaScreen
import com.example.pertemuan11.view.EditSiswaScreen
import com.example.pertemuan11.view.EntrySiswaScreen
import com.example.pertemuan11.view.HomeScreen

@Composable
fun DataSiswaApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    HostNavigasi(navController = navController, modifier = modifier)
}

@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val kembaliKeHome: () -> Unit = {
        navController.navigate(DestinasiHome.route) {
            popUpTo(DestinasiHome.route) { inclusive = true }
        }
    }

    NavHost(
        navController = navController,
        startDestination = DestinasiHome.route,
        modifier = modifier
    ) {
        composable(DestinasiHome.route) {
            HomeScreen(
                navigateToItemEntry = { navController.navigate(DestinasiEntry.route) },
                navigateToItemUpdate = {
                    navController.navigate("${DestinasiDetail.route}/$it")
                }
            )
        }
        composable(DestinasiEntry.route) {
            EntrySiswaScreen(navigateBack = kembaliKeHome)
        }
        composable(
            DestinasiDetail.routeWithArgs,
            arguments = listOf(navArgument(DestinasiDetail.itemIdArg) {
                composable(
                    DestinasiEdit.routeWithArgs,
                    arguments = listOf(navArgument(DestinasiEdit.itemIdArg) {
                        type = NavType.IntType
                    })
                ) {
                    EditSiswaScreen(
                        navigateBack = kembaliKeHome,
                        onNavigateUp = { navController.navigateUp() }
                    )
                }            })
        ) {
            DetailSiswaScreen(
                navigateToEditItem = {
                    navController.navigate("${DestinasiEdit.route}/$it")
                },
                navigateBack = kembaliKeHome
            )
        }
    }
}