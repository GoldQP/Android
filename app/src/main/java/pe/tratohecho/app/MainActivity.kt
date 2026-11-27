package pe.tratohecho.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import pe.tratohecho.app.ui.TratoHechoNavHost
import pe.tratohecho.app.ui.components.AppBottomBar
import pe.tratohecho.app.ui.theme.Background
import pe.tratohecho.app.ui.theme.TratoHechoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TratoHechoTheme {
                val navController = rememberNavController()
                val entry by navController.currentBackStackEntryAsState()
                val route = entry?.destination?.route.orEmpty()
                val appRoutes = setOf("freelancer_home", "entrepreneur_home", "projects", "discover", "messages", "accompaniment", "profile")
                Scaffold(
                    containerColor = Background,
                    bottomBar = {
                        if (route in appRoutes) AppBottomBar(route, navController)
                    }
                ) { padding ->
                    Box(Modifier.fillMaxSize().background(Background).padding(padding)) {
                        TratoHechoNavHost(navController)
                    }
                }
            }
        }
    }
}
