package pe.tratohecho.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Mail
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.Image
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import pe.tratohecho.app.ui.components.AppButton
import pe.tratohecho.app.ui.theme.*
import pe.tratohecho.app.R

@Composable
fun WelcomeScreen(onFreelancer: () -> Unit, onEntrepreneur: () -> Unit) {
    Column(
        Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color.White, SurfaceSoft))).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.weight(.8f))
        Image(
            painter = painterResource(R.drawable.trato_hecho_logo),
            contentDescription = "Logo Trato Hecho",
            modifier = Modifier.size(156.dp),
            contentScale = ContentScale.Fit
        )
        Spacer(Modifier.height(28.dp))
        Text("Trato Hecho", style = MaterialTheme.typography.headlineLarge)
        Text(
            "Emprendedores y freelancers conectados para hacer crecer grandes ideas.",
            Modifier.padding(top = 12.dp), color = Muted, textAlign = TextAlign.Center,
            style = MaterialTheme.typography.bodyLarge
        )
        Spacer(Modifier.weight(1f))
        Text("Elige cómo deseas ingresar", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(16.dp))
        AppButton("Soy freelancer", Modifier.fillMaxWidth(), onClick = onFreelancer)
        Spacer(Modifier.height(12.dp))
        OutlinedButton(onEntrepreneur, Modifier.fillMaxWidth().height(52.dp), shape = RoundedCornerShape(16.dp)) {
            Text("Soy emprendedor")
        }
        Spacer(Modifier.height(18.dp))
        Text("Ya tengo una cuenta · Iniciar sesión", color = Primary, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
fun LoginScreen(role: String, onBack: () -> Unit, onLogin: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val isEntrepreneur = role == "entrepreneur"
    Column(Modifier.fillMaxSize().padding(24.dp)) {
        IconButton(onBack) { Icon(Icons.Outlined.ArrowBack, "Volver") }
        Spacer(Modifier.height(24.dp))
        Text("Bienvenido/a", style = MaterialTheme.typography.headlineLarge)
        Text(
            if (isEntrepreneur) "Encuentra el talento ideal para tu negocio." else "Encuentra proyectos que valoren tu talento.",
            color = Muted, style = MaterialTheme.typography.bodyLarge
        )
        Spacer(Modifier.height(24.dp))
        Surface(color = SurfaceSoft, shape = RoundedCornerShape(50)) {
            Text(if (isEntrepreneur) "Cuenta de emprendedor" else "Cuenta de freelancer", Modifier.padding(14.dp), color = Primary, fontWeight = FontWeight.SemiBold)
        }
        Spacer(Modifier.height(24.dp))
        OutlinedTextField(email, { email = it }, Modifier.fillMaxWidth(), label = { Text("Correo electrónico") }, leadingIcon = { Icon(Icons.Outlined.Mail, null) }, singleLine = true, shape = RoundedCornerShape(16.dp))
        Spacer(Modifier.height(14.dp))
        OutlinedTextField(password, { password = it }, Modifier.fillMaxWidth(), label = { Text("Contraseña") }, leadingIcon = { Icon(Icons.Outlined.Lock, null) }, visualTransformation = PasswordVisualTransformation(), singleLine = true, shape = RoundedCornerShape(16.dp))
        Text("¿Olvidaste tu contraseña?", Modifier.align(Alignment.End).padding(vertical = 14.dp).clickable {}, color = Primary)
        AppButton("Iniciar sesión", Modifier.fillMaxWidth(), onClick = onLogin)
        Spacer(Modifier.height(18.dp))
        Text("¿No tienes una cuenta? Regístrate", Modifier.align(Alignment.CenterHorizontally), color = Primary)
    }
}
