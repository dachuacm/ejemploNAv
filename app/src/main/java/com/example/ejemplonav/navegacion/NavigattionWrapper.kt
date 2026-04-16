package com.example.ejemplonav.navegacion

import VistaCamara
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.ejemplonav.ui.VistaDetalles
import com.example.ejemplonav.ui.VistaHome
import com.example.ejemplonav.ui.VistaLogin
import com.example.ejemplonav.ui.VistaOtro
import com.example.ejemplonav.ui.model.AlbumViewModel
import kotlin.reflect.typeOf

@Composable
fun NavigationWrapper() {
    val navController = rememberNavController()
   NavHost(navController = navController, startDestination = Login) {
        composable<Login> {
            VistaLogin {
                navController.navigate(Home) }
        }

        composable<Home> {
            VistaHome { name -> navController.navigate(Detail(name = name)) }
        }

        composable<Detail> { backStackEntry ->
            val detail: Detail = backStackEntry.toRoute()
            VistaDetalles(name = detail.name,
                navigateBack = {
                    navController.popBackStack(Login,false)
                    //navController.navigateUp()
                    //navController.navigateUp()
                    },
                navigateToSettings = {navController.navigate(Otro)})
        }

        composable<Otro>{
                backStackEntry ->
            val settings:Otro = backStackEntry.toRoute()
            VistaOtro({navController.navigate(Home) },
                {navController.navigate(Camara)})
        }

       composable<Camara>{
           VistaCamara{ navController.navigate(Home)}

           }
       }
    }
