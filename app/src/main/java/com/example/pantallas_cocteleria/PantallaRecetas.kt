package com.example.pantallas_cocteleria

import android.app.Activity
import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.IntentCompat

@Composable
fun TarjetaCoctel(coctel : Coctel, alPulsar : () -> Unit,
                  modifier: Modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp)) {
    Card (onClick = alPulsar,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
        modifier = modifier) {

        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = coctel.nombre.uppercase(), fontFamily = FontFamily.SansSerif, fontSize = 18.sp, color = MaterialTheme.colorScheme.onPrimary,
                maxLines = 1, overflow = TextOverflow.Ellipsis)

            if (coctel.etiqueta.isNotBlank()) {
                Spacer (modifier = Modifier.height(8.dp))

                Text (text = coctel.etiqueta, fontFamily = FontFamily.SansSerif, fontSize = 14.sp, color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.clip(RoundedCornerShape(4.dp))
                        .background(MaterialTheme.colorScheme.background).padding(horizontal = 6.dp, vertical = 2.dp))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaCocteles() {
    val context = LocalContext.current
    val cocteles = remember { CartaCocteles.cocteles.toMutableStateList() }
    var verEnCuadricula by rememberSaveable { mutableStateOf(false) }
    var menuAbierto by remember { mutableStateOf(false) }

    val abrirDetalle: (Coctel) -> Unit = { coctel ->
        context.startActivity(Intent(context, DetalleActivity::class.java).putExtra(EXTRA_COCTEL, coctel))
    }

    val lanzadorNuevaReceta = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { resultado ->
        if (resultado.resultCode == Activity.RESULT_OK) {
            val nuevo = resultado.data?.let { IntentCompat.getParcelableExtra(it, EXTRA_COCTEL, Coctel::class.java) }
            if (nuevo != null) cocteles.add(nuevo)
        }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = { Text(text = "RECETAS", fontFamily = FontFamily.SansSerif) },
                actions = {
                    Box {
                        IconButton(onClick = { menuAbierto = true }) {
                            Icon(painter = painterResource(id = R.drawable.ic_more_vert), contentDescription = "Menú")
                        }
                        DropdownMenu(expanded = menuAbierto, onDismissRequest = { menuAbierto = false }) {
                            DropdownMenuItem(
                                text = { Text(if (verEnCuadricula) "Ver como lista" else "Ver como cuadrícula") },
                                onClick = {
                                    verEnCuadricula = !verEnCuadricula
                                    menuAbierto = false
                                }
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.onBackground,
                    actionIconContentColor = MaterialTheme.colorScheme.primary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { lanzadorNuevaReceta.launch(Intent(context, NuevaRecetaActivity::class.java)) },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(painter = painterResource(id = R.drawable.ic_add), contentDescription = "Nueva receta")
            }
        }
    ) { innerpadding ->
        if (verEnCuadricula) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                modifier = Modifier.padding(innerpadding)
            ) {
                items(cocteles) { coctel ->
                    TarjetaCoctel(coctel = coctel, alPulsar = { abrirDetalle(coctel) },
                        modifier = Modifier.fillMaxWidth().padding(4.dp))
                }
            }
        } else {
            LazyColumn(modifier = Modifier.padding(innerpadding)) {
                items(cocteles) { coctel ->
                    TarjetaCoctel(coctel = coctel, alPulsar = { abrirDetalle(coctel) })
                }
            }
        }
    }
}
