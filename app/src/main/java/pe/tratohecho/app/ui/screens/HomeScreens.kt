package pe.tratohecho.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import pe.tratohecho.app.ui.components.*
import pe.tratohecho.app.ui.theme.*

@Composable
fun FreelancerHomeScreen(nav: NavHostController) {
    LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp), contentPadding = PaddingValues(top = 20.dp, bottom = 28.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
        item { ScreenHeader("Freelancer", "Hola, Valentina 👋", "Tenemos oportunidades para ti.") { IconButton({}) { Icon(Icons.Outlined.NotificationsNone, "Notificaciones") } } }
        item { SearchField(placeholder = "Buscar proyectos") }
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(listOf("Todos", "Diseño", "Marketing", "Redacción", "Desarrollo")) { Tag(it, it == "Todos") }
            }
        }
        item { Text("Proyectos para tus habilidades", style = MaterialTheme.typography.titleLarge) }
        item { ProjectCard("Diseño de logo para cafetería", "Diseño gráfico", "Ana María · ★ 4.6", "S/ 100") }
        item { ProjectCard("Página web para librería", "Desarrollo", "Pablo Guzmán · ★ 4.8", "S/ 420") }
        item { ProjectCard("Contenido para Instagram", "Marketing", "Camila Soto · ★ 4.9", "S/ 180") }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Ink), shape = RoundedCornerShape(22.dp)) {
                Column(Modifier.padding(20.dp)) {
                    Text("Impulsa tu perfil", color = Color.White, style = MaterialTheme.typography.titleLarge)
                    Text("Completa tu portafolio y recibe más propuestas.", color = Color.White.copy(.75f))
                    TextButton({ nav.navigate("profile") }) { Text("Ver mi perfil", color = Color(0xFFC4B5FD)) }
                }
            }
        }
    }
}

@Composable
fun EntrepreneurHomeScreen(nav: NavHostController) {
    LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp), contentPadding = PaddingValues(top = 20.dp, bottom = 28.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
        item { ScreenHeader("Emprendedor", "Hola, Ana María 👋", "Tu negocio está en buenas manos.") { IconButton({}) { Icon(Icons.Outlined.NotificationsNone, "Notificaciones") } } }
        item {
            Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.Transparent)) {
                Column(Modifier.fillMaxWidth().background(Brush.linearGradient(listOf(Primary, Secondary))).padding(22.dp)) {
                    Text("Convierte tu idea en realidad", color = Color.White, style = MaterialTheme.typography.titleLarge)
                    Text("Publica un proyecto y recibe propuestas de talento verificado.", color = Color.White.copy(.8f))
                    Spacer(Modifier.height(16.dp))
                    Button({ nav.navigate("create_project") }, colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Primary)) { Text("Crear proyecto") }
                }
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard("3", "Proyectos activos", Icons.Outlined.WorkOutline, Modifier.weight(1f))
                StatCard("5", "Freelancers", Icons.Outlined.Groups, Modifier.weight(1f))
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard("2", "Finalizados", Icons.Outlined.TaskAlt, Modifier.weight(1f))
                StatCard("S/ 200", "Pagos pendientes", Icons.Outlined.Payments, Modifier.weight(1f))
            }
        }
        item { Text("Actividad reciente", style = MaterialTheme.typography.titleLarge) }
        item { ProjectCard("Diseño de logo para cafetería", "Diseño", "Valentina Torres", "S/ 100") }
        item { ProjectCard("Redes sociales — febrero", "Marketing", "Andrés Paredes", "S/ 180", "Revisión") }
    }
}
