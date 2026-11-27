package pe.tratohecho.app.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import pe.tratohecho.app.ui.screens.*

object AppSession {
    var role by mutableStateOf("freelancer")
}

@Composable
fun TratoHechoNavHost(nav: NavHostController) {
    NavHost(navController = nav, startDestination = "welcome") {
        composable("welcome") {
            WelcomeScreen(
                onFreelancer = {
                    AppSession.role = "freelancer"
                    nav.navigate("login/freelancer")
                },
                onEntrepreneur = {
                    AppSession.role = "entrepreneur"
                    nav.navigate("login/entrepreneur")
                }
            )
        }
        composable("login/{role}") { entry ->
            val role = entry.arguments?.getString("role") ?: "freelancer"
            LoginScreen(role, { nav.popBackStack() }) {
                nav.navigate(if (role == "entrepreneur") "entrepreneur_home" else "freelancer_home") {
                    popUpTo("welcome") { inclusive = true }
                }
            }
        }
        composable("freelancer_home") { FreelancerHomeScreen(nav) }
        composable("entrepreneur_home") { EntrepreneurHomeScreen(nav) }
        composable("projects") { ProjectsScreen(AppSession.role) }
        composable("discover") { DiscoverScreen() }
        composable("messages") { MessagesScreen() }
        composable("accompaniment") { AccompanimentScreen() }
        composable("profile") {
            ProfileScreen(AppSession.role) {
                nav.navigate("welcome") {
                    popUpTo(nav.graph.id) { inclusive = true }
                    launchSingleTop = true
                }
            }
        }
        composable("create_project") { CreateProjectScreen({ nav.popBackStack() }, { nav.navigate("projects") }) }
    }
}
