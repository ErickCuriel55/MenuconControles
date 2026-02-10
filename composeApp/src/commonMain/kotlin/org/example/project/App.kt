
package org.example.project

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val AzulClaro = Color(0xFF64B5F6)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App() {

    var nombre by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var mensajeAlerta by remember { mutableStateOf("") }

    val usuariosSimulados = listOf("Juan Pérez", "María García", "Carlos López")

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = AzulClaro
        )
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Registro de Usuario") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = AzulClaro,
                        titleContentColor = Color.White
                    )
                )
            }
        ) { paddingValues ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                // FORMULARIO
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("Datos del usuario", style = MaterialTheme.typography.titleMedium)

                        TextField(
                            value = nombre,
                            onValueChange = { nombre = it },
                            label = { Text("Nombre") },
                            modifier = Modifier.fillMaxWidth()
                        )

                        TextField(
                            value = correo,
                            onValueChange = { correo = it },
                            label = { Text("Correo electrónico") },
                            modifier = Modifier.fillMaxWidth()
                        )

                        Button(
                            onClick = { mensajeAlerta = "Guardado exitosamente" },
                            modifier = Modifier.align(Alignment.End)
                        ) {
                            Text("Guardar")
                        }
                    }
                }

                // MENSAJE
                if (mensajeAlerta.isNotEmpty()) {
                    Text(
                        text = mensajeAlerta,
                        color = AzulClaro,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }

                Divider()

                Text("Usuarios Registrados", style = MaterialTheme.typography.titleMedium)

                // LISTA
                LazyColumn {
                    items(usuariosSimulados) { usuario ->
                        UserItemAzul(usuario) { mensaje ->
                            mensajeAlerta = mensaje
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun UserItemAzul(nombreUsuario: String, onAction: (String) -> Unit) {

    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(nombreUsuario)

            Box {
                Button(onClick = { expanded = true }) {
                    Text("Opciones")
                }

                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Editar") },
                        onClick = {
                            expanded = false
                            onAction("Se pulsó Editar")
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Eliminar") },
                        onClick = {
                            expanded = false
                            onAction("Se pulsó Eliminar")
                        }
                    )
                }
            }
        }
    }
}
