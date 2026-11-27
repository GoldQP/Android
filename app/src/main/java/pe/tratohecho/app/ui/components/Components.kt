package pe.tratohecho.app.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import pe.tratohecho.app.ui.AppSession
import pe.tratohecho.app.ui.theme.*

@Composable
fun AppBottomBar(current: String, nav: NavHostController) {
    val freelancerItems = listOf(
        Triple("Inicio", Icons.Outlined.Home, if (current == "entrepreneur_home") "entrepreneur_home" else "freelancer_home"),
        Triple("Proyectos", Icons.Outlined.WorkOutline, "projects"),
        Triple("Mensajes", Icons.Outlined.ChatBubbleOutline, "messages"),
        Triple("Acompañar", Icons.Outlined.Groups, "accompaniment"),
        Triple("Perfil", Icons.Outlined.PersonOutline, "profile")
    )
    val entrepreneurItems = listOf(
        Triple("Inicio", Icons.Outlined.Home, "entrepreneur_home"),
        Triple("Proyectos", Icons.Outlined.WorkOutline, "projects"),
        Triple("Talento", Icons.Outlined.Search, "discover"),
        Triple("Mensajes", Icons.Outlined.ChatBubbleOutline, "messages"),
        Triple("Perfil", Icons.Outlined.PersonOutline, "profile")
    )
    val items = if (AppSession.role == "freelancer") freelancerItems else entrepreneurItems
    NavigationBar(containerColor = MaterialTheme.colorScheme.surface, tonalElevation = 8.dp) {
        items.forEach { (label, icon, route) ->
            NavigationBarItem(
                selected = current == route || (label == "Inicio" && current.endsWith("_home")),
                onClick = { nav.navigate(route) { launchSingleTop = true } },
                icon = { Icon(icon, label) },
                label = { Text(label, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                colors = NavigationBarItemDefaults.colors(indicatorColor = SurfaceSoft)
            )
        }
    }
}

@Composable
fun ScreenHeader(eyebrow: String, title: String, subtitle: String? = null, action: (@Composable () -> Unit)? = null) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
        Column(Modifier.weight(1f)) {
            Text(eyebrow.uppercase(), color = Primary, style = MaterialTheme.typography.labelLarge)
            Text(title, style = MaterialTheme.typography.headlineMedium)
            subtitle?.let { Text(it, color = Muted, style = MaterialTheme.typography.bodyMedium) }
        }
        action?.invoke()
    }
}

@Composable
fun SearchField(value: String = "", placeholder: String = "Buscar proyectos", onChange: (String) -> Unit = {}) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        modifier = Modifier.fillMaxWidth(),
        placeholder = { Text(placeholder) },
        leadingIcon = { Icon(Icons.Outlined.Search, null) },
        trailingIcon = { Icon(Icons.Outlined.Tune, null) },
        singleLine = true,
        shape = RoundedCornerShape(18.dp)
    )
}

@Composable
fun AppButton(text: String, modifier: Modifier = Modifier, enabled: Boolean = true, onClick: () -> Unit) {
    Button(onClick, modifier.height(52.dp), enabled, shape = RoundedCornerShape(16.dp)) { Text(text) }
}

@Composable
fun Tag(text: String, highlighted: Boolean = false) {
    Surface(
        color = if (highlighted) SurfaceSoft else MaterialTheme.colorScheme.surface,
        contentColor = if (highlighted) Primary else Ink,
        shape = RoundedCornerShape(50),
        border = BorderStroke(1.dp, if (highlighted) Primary.copy(.18f) else MaterialTheme.colorScheme.outline)
    ) { Text(text, Modifier.padding(horizontal = 12.dp, vertical = 7.dp), style = MaterialTheme.typography.labelLarge) }
}

@Composable
fun StatCard(value: String, label: String, icon: ImageVector, modifier: Modifier = Modifier) {
    Card(modifier, shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
        Column(Modifier.padding(16.dp)) {
            Icon(icon, null, tint = Primary)
            Spacer(Modifier.height(12.dp))
            Text(value, style = MaterialTheme.typography.titleLarge)
            Text(label, color = Muted, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
fun ProjectCard(title: String, category: String, owner: String, price: String, status: String = "En proceso", onClick: () -> Unit = {}) {
    Card(
        Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(color = SurfaceSoft, shape = RoundedCornerShape(14.dp)) {
                    Icon(Icons.Outlined.WorkOutline, null, Modifier.padding(11.dp), tint = Primary)
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(title, style = MaterialTheme.typography.titleMedium)
                    Text(owner, color = Muted, style = MaterialTheme.typography.bodyMedium)
                }
                Text(price, color = Primary, fontWeight = FontWeight.Bold)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Tag(category, true)
                Tag(status)
            }
        }
    }
}
