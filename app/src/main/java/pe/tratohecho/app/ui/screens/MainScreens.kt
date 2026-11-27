package pe.tratohecho.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import pe.tratohecho.app.ui.components.*
import pe.tratohecho.app.ui.theme.*

@Composable
fun ProjectsScreen(role: String) {
    val entrepreneur = role == "entrepreneur"
    LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp), contentPadding = PaddingValues(top = 20.dp, bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item { ScreenHeader("Trabajo", "Mis proyectos", if (entrepreneur) "Gestiona publicaciones, propuestas y pagos." else "Gestiona entregas, avances y pagos.") }
        item { LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) { items(listOf("Activos", "Completados", "Todos")) { Tag(it, it == "Activos") } } }
        if (entrepreneur) {
            item { ProjectCard("Diseño de logo para cafetería", "Diseño", "Valentina Torres · 4 propuestas", "S/ 100", "En proceso") }
            item { ProjectCard("Redes sociales — febrero", "Marketing", "Andrés Paredes · 7 propuestas", "S/ 180", "En revisión") }
            item { ProjectCard("Contenido para Instagram", "Redacción", "Camila Soto · 3 propuestas", "S/ 150", "Publicado") }
        } else {
            item { ProjectCard("Diseño de logo para cafetería", "Diseño", "Ana María ↔ Valentina", "S/ 100", "En proceso") }
            item { ProjectCard("Redacción de contenido", "Redacción", "Camila Soto", "S/ 150", "En proceso") }
            item { ProjectCard("Landing page de temporada", "Desarrollo", "Diego Rojas", "S/ 520", "En revisión") }
        }
    }
}

@Composable
fun DiscoverScreen() {
    var query by remember { mutableStateOf("") }
    val people = listOf(
        Triple("Valentina Torres", "Diseñadora gráfica", "★ 4.9 · 24 reseñas"),
        Triple("Diego Rojas", "Desarrollador web", "★ 4.8 · 18 reseñas"),
        Triple("Lucía Hernández", "Marketing digital", "★ 4.6 · 10 reseñas")
    )
    LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp), contentPadding = PaddingValues(top = 20.dp, bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item { ScreenHeader("Talento", "Explora freelancers", "Profesionales listos para tu próximo proyecto.") }
        item { SearchField(query, "Buscar por habilidad") { query = it } }
        item { LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) { items(listOf("Todos", "Diseño", "Marketing", "Desarrollo")) { Tag(it, it == "Todos") } } }
        items(people.filter { query.isBlank() || it.first.contains(query, true) || it.second.contains(query, true) }) { person ->
            Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp)) {
                Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                    Surface(Modifier.size(52.dp), shape = CircleShape, color = SurfaceSoft) { Icon(Icons.Outlined.Person, null, Modifier.padding(12.dp), tint = Primary) }
                    Spacer(Modifier.width(14.dp))
                    Column(Modifier.weight(1f)) {
                        Text(person.first, style = MaterialTheme.typography.titleMedium)
                        Text(person.second, color = Muted)
                        Text(person.third, color = Primary, style = MaterialTheme.typography.bodyMedium)
                    }
                    IconButton({}) { Icon(Icons.Outlined.BookmarkBorder, "Guardar") }
                }
            }
        }
    }
}

@Composable
fun MessagesScreen() {
    val messages = listOf(
        Triple("Ana María", "¡Listo! Espero novedades.", "10:42"),
        Triple("Carlos Martínez", "Te dejé comentarios en la entrega.", "09:15"),
        Triple("Camila Soto", "Perfecto, comienzo hoy.", "Ayer")
    )
    LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp), contentPadding = PaddingValues(top = 20.dp, bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { ScreenHeader("Conversaciones", "Mensajes", "Mantén todo el trabajo en un solo lugar.") }
        item { SearchField(placeholder = "Buscar conversación") }
        items(messages) { message ->
            Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp)) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Surface(Modifier.size(48.dp), shape = CircleShape, color = SurfaceSoft) { Icon(Icons.Outlined.Person, null, Modifier.padding(11.dp), tint = Primary) }
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(message.first, fontWeight = FontWeight.SemiBold)
                        Text(message.second, color = Muted, maxLines = 1)
                    }
                    Text(message.third, color = Muted, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

@Composable
fun ProfileScreen(role: String, onLogout: () -> Unit) {
    val entrepreneur = role == "entrepreneur"
    LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp), contentPadding = PaddingValues(top = 20.dp, bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(18.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        item { Box(Modifier.fillMaxWidth()) { ScreenHeader("Mi cuenta", "Perfil") { IconButton({}) { Icon(Icons.Outlined.Settings, "Configuración") } } } }
        item { Surface(Modifier.size(92.dp), shape = CircleShape, color = SurfaceSoft) { Icon(Icons.Outlined.Person, null, Modifier.padding(20.dp), tint = Primary) } }
        item {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(if (entrepreneur) "Ana María" else "Valentina Torres", style = MaterialTheme.typography.headlineMedium)
                Text(if (entrepreneur) "Emprendedora · Cafetería La Nuez" else "Diseñadora gráfica · ★ 4.9 (24)", color = Muted)
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (entrepreneur) { Tag("Gastronomía", true); Tag("Negocios"); Tag("Lima") }
                else { Tag("Diseño gráfico", true); Tag("Branding"); Tag("Redacción") }
            }
        }
        item {
            Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp)) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(if (entrepreneur) "Información de la cuenta" else "Sobre mí", style = MaterialTheme.typography.titleLarge)
                    Text(if (entrepreneur) "Emprendimiento local enfocado en café de especialidad y experiencias memorables." else "Diseñadora con 4 años de experiencia creando identidades visuales, contenido para redes y marcas memorables.", color = Muted)
                    HorizontalDivider()
                    if (entrepreneur) {
                        Text("3 proyectos activos")
                        Text("12 proyectos publicados")
                        Text("Método de pago verificado")
                    } else {
                        Text("24 proyectos completados")
                        Text("98% de entregas a tiempo")
                        Text("Miembro desde 2024")
                    }
                }
            }
        }
        item { OutlinedButton({}, Modifier.fillMaxWidth().height(50.dp), shape = RoundedCornerShape(16.dp)) { Icon(Icons.Outlined.Edit, null); Spacer(Modifier.width(8.dp)); Text("Editar perfil") } }
        item {
            OutlinedButton(
                onClick = onLogout,
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error)
            ) {
                Icon(Icons.Outlined.Logout, null)
                Spacer(Modifier.width(8.dp))
                Text("Cerrar sesión")
            }
        }
    }
}

@Composable
fun AccompanimentScreen() {
    val companions = listOf(
        Triple("Carlos Martínez", "Diseñador gráfico", "Activo"),
        Triple("Ximena Gonzales", "Administradora", "Activo")
    )
    LazyColumn(
        Modifier.fillMaxSize().padding(horizontal = 20.dp),
        contentPadding = PaddingValues(top = 20.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item { ScreenHeader("Comunidad", "Acompañamiento", "Apoya a nuevos freelancers y fortalece la comunidad.") }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = SurfaceSoft), shape = RoundedCornerShape(20.dp)) {
                Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.EmojiEvents, null, tint = Primary, modifier = Modifier.size(32.dp))
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text("Tu impacto cuenta", style = MaterialTheme.typography.titleMedium)
                        Text("Ayudando a nuevos talentos ganas reconocimiento y puntos de liderazgo.", color = Muted)
                    }
                }
            }
        }
        items(companions) { companion ->
            Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp)) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(Modifier.size(48.dp), shape = CircleShape, color = SurfaceSoft) {
                            Icon(Icons.Outlined.Person, null, Modifier.padding(11.dp), tint = Primary)
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(companion.first, fontWeight = FontWeight.SemiBold)
                            Text(companion.second, color = Muted)
                        }
                        Tag(companion.third, true)
                    }
                    Text("Proyecto: Identidad visual para pequeño negocio", style = MaterialTheme.typography.bodyMedium)
                    OutlinedButton({}, Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp)) { Text("Ver detalles") }
                }
            }
        }
    }
}

@Composable
fun CreateProjectScreen(onBack: () -> Unit, onPublish: () -> Unit) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var budget by remember { mutableStateOf("") }
    LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp), contentPadding = PaddingValues(top = 12.dp, bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item { Row(verticalAlignment = Alignment.CenterVertically) { IconButton(onBack) { Icon(Icons.Outlined.ArrowBack, "Volver") }; Text("Crear proyecto", style = MaterialTheme.typography.headlineMedium) } }
        item { Text("Cuéntanos qué necesitas", style = MaterialTheme.typography.titleLarge); Text("Una buena descripción te ayudará a recibir mejores propuestas.", color = Muted) }
        item { OutlinedTextField(title, { title = it }, Modifier.fillMaxWidth(), label = { Text("Título del proyecto") }, shape = RoundedCornerShape(16.dp)) }
        item { OutlinedTextField(description, { description = it }, Modifier.fillMaxWidth().height(130.dp), label = { Text("Descripción") }, shape = RoundedCornerShape(16.dp)) }
        item { OutlinedTextField("Diseño gráfico", {}, Modifier.fillMaxWidth(), label = { Text("Categoría") }, readOnly = true, trailingIcon = { Icon(Icons.Outlined.ExpandMore, null) }, shape = RoundedCornerShape(16.dp)) }
        item { OutlinedTextField(budget, { budget = it }, Modifier.fillMaxWidth(), label = { Text("Presupuesto en soles") }, leadingIcon = { Text("S/") }, shape = RoundedCornerShape(16.dp)) }
        item { OutlinedTextField("7 días", {}, Modifier.fillMaxWidth(), label = { Text("Plazo estimado") }, readOnly = true, leadingIcon = { Icon(Icons.Outlined.CalendarToday, null) }, shape = RoundedCornerShape(16.dp)) }
        item { AppButton("Publicar proyecto", Modifier.fillMaxWidth(), enabled = title.isNotBlank() && description.isNotBlank(), onClick = onPublish) }
    }
}
