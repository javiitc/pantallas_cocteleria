package com.example.pantallas_cocteleria

import android.os.Parcelable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pantallas_cocteleria.ui.theme.Pantallas_cocteleriaTheme
import kotlinx.parcelize.Parcelize

/** Una fila del formulario de ingredientes, tal y como la escribe el usuario (todo texto). */
@Parcelize
data class FilaIngrediente(
    val cantidad: String = "",
    val unidad: String = "",
    val nombre: String = ""
) : Parcelable

const val CANTIDAD_MINIMA = 1
const val CANTIDAD_MAXIMA = 200
const val MAXIMO_ETIQUETAS = 3

fun errorNombre(nombre: String): String? =
    if (nombre.isBlank()) "El nombre es obligatorio" else null

fun separarEtiquetas(etiquetas: String): List<String> =
    etiquetas.split(",").map { it.trim() }

fun errorEtiquetas(etiquetas: String): String? {
    if (etiquetas.isBlank()) return null
    val lista = separarEtiquetas(etiquetas)
    return when {
        lista.any { it.isEmpty() } -> "Hay una etiqueta vacía: revisa las comas"
        lista.size > MAXIMO_ETIQUETAS -> "Máximo $MAXIMO_ETIQUETAS etiquetas separadas por comas"
        else -> null
    }
}

fun errorCantidad(cantidad: String): String? {
    val numero = cantidad.trim().toIntOrNull()
    return if (numero == null || numero !in CANTIDAD_MINIMA..CANTIDAD_MAXIMA)
        "Cantidad entre $CANTIDAD_MINIMA y $CANTIDAD_MAXIMA" else null
}

fun errorNombreIngrediente(nombre: String): String? =
    if (nombre.isBlank()) "Obligatorio" else null

fun errorPaso(paso: String): String? =
    if (paso.isBlank()) "El paso no puede estar vacío" else null

/** Devuelve el cóctel si el formulario es válido, o null si tiene algún error. */
fun construirCoctel(nombre: String, etiquetas: String, filas: List<FilaIngrediente>, pasos: List<String>): Coctel? {
    val hayErrores = errorNombre(nombre) != null ||
            errorEtiquetas(etiquetas) != null ||
            filas.isEmpty() ||
            filas.any { errorCantidad(it.cantidad) != null || errorNombreIngrediente(it.nombre) != null } ||
            pasos.isEmpty() ||
            pasos.any { errorPaso(it) != null }
    if (hayErrores) return null

    return Coctel(
        nombre = nombre.trim(),
        etiqueta = if (etiquetas.isBlank()) "" else separarEtiquetas(etiquetas).joinToString(" · "),
        ingredientes = filas.map {
            IngredientesCoctel(cantidad = it.cantidad.trim().toInt(), nombre = it.nombre.trim(), unidad = it.unidad.trim())
        },
        imagen = null,
        pasos = pasos.map { it.trim() }
    )
}

// Permite que las listas del formulario sobrevivan a un giro de pantalla
private fun <T> saverLista() = listSaver<SnapshotStateList<T>, T>(
    save = { it.toList() },
    restore = { it.toMutableStateList() }
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaNuevaReceta(alGuardar: (Coctel) -> Unit, alVolver: () -> Unit) {
    var nombre by rememberSaveable { mutableStateOf("") }
    var etiquetas by rememberSaveable { mutableStateOf("") }
    val filas = rememberSaveable(saver = saverLista()) { listOf(FilaIngrediente()).toMutableStateList() }
    val pasos = rememberSaveable(saver = saverLista()) { listOf("").toMutableStateList() }
    // Los errores solo se enseñan después de pulsar Guardar la primera vez
    var mostrarErrores by rememberSaveable { mutableStateOf(false) }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = { Text(text = "NUEVA RECETA", fontFamily = FontFamily.SansSerif) },
                navigationIcon = {
                    IconButton(onClick = alVolver) {
                        Icon(painter = painterResource(id = R.drawable.ic_arrow_back), contentDescription = "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.onBackground,
                    navigationIconContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { innerpadding ->
        Column(
            modifier = Modifier.fillMaxSize()
                .padding(innerpadding)
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val errNombre = if (mostrarErrores) errorNombre(nombre) else null
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre") },
                singleLine = true,
                isError = errNombre != null,
                supportingText = { if (errNombre != null) Text(errNombre) },
                modifier = Modifier.fillMaxWidth()
            )

            val errEtiquetas = if (mostrarErrores) errorEtiquetas(etiquetas) else null
            OutlinedTextField(
                value = etiquetas,
                onValueChange = { etiquetas = it },
                label = { Text("Etiquetas") },
                placeholder = { Text("Fresco, Cítrico") },
                singleLine = true,
                isError = errEtiquetas != null,
                supportingText = { Text(errEtiquetas ?: "Separadas por comas, máximo $MAXIMO_ETIQUETAS") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))
            TituloSeccion(texto = "INGREDIENTES")
            if (mostrarErrores && filas.isEmpty()) {
                TextoError("Añade al menos un ingrediente")
            }
            filas.forEachIndexed { indice, fila ->
                FilaIngredienteFormulario(
                    fila = fila,
                    mostrarErrores = mostrarErrores,
                    alCambiar = { filas[indice] = it },
                    alQuitar = { filas.removeAt(indice) }
                )
            }
            OutlinedButton(onClick = { filas.add(FilaIngrediente()) }) {
                Text(text = "+ AÑADIR INGREDIENTE", fontFamily = FontFamily.SansSerif)
            }

            Spacer(modifier = Modifier.height(8.dp))
            TituloSeccion(texto = "PASOS")
            if (mostrarErrores && pasos.isEmpty()) {
                TextoError("Añade al menos un paso")
            }
            pasos.forEachIndexed { indice, paso ->
                val errPaso = if (mostrarErrores) errorPaso(paso) else null
                Row(verticalAlignment = Alignment.Top) {
                    OutlinedTextField(
                        value = paso,
                        onValueChange = { pasos[indice] = it },
                        label = { Text("Paso ${indice + 1}") },
                        isError = errPaso != null,
                        supportingText = { if (errPaso != null) Text(errPaso) },
                        modifier = Modifier.weight(1f)
                    )
                    BotonQuitar(descripcion = "Quitar paso ${indice + 1}", alPulsar = { pasos.removeAt(indice) })
                }
            }
            OutlinedButton(onClick = { pasos.add("") }) {
                Text(text = "+ AÑADIR PASO", fontFamily = FontFamily.SansSerif)
            }

            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    mostrarErrores = true
                    val coctel = construirCoctel(nombre, etiquetas, filas, pasos)
                    if (coctel != null) alGuardar(coctel)
                },
                modifier = Modifier.fillMaxWidth().height(48.dp)
            ) {
                Text(text = "GUARDAR", fontFamily = FontFamily.SansSerif, fontSize = 20.sp)
            }
        }
    }
}

@Composable
fun FilaIngredienteFormulario(
    fila: FilaIngrediente,
    mostrarErrores: Boolean,
    alCambiar: (FilaIngrediente) -> Unit,
    alQuitar: () -> Unit
) {
    val errCantidad = if (mostrarErrores) errorCantidad(fila.cantidad) else null
    val errNombre = if (mostrarErrores) errorNombreIngrediente(fila.nombre) else null

    Card(shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.fillMaxWidth()) {

        Column(modifier = Modifier.padding(start = 12.dp, top = 4.dp, bottom = 4.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                OutlinedTextField(
                    value = fila.cantidad,
                    onValueChange = { alCambiar(fila.copy(cantidad = it)) },
                    label = { Text("Cantidad") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    isError = errCantidad != null,
                    supportingText = { if (errCantidad != null) Text(errCantidad) },
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                OutlinedTextField(
                    value = fila.unidad,
                    onValueChange = { alCambiar(fila.copy(unidad = it)) },
                    label = { Text("Unidad") },
                    placeholder = { Text("ml") },
                    singleLine = true,
                    supportingText = { },
                    modifier = Modifier.weight(1f)
                )
                BotonQuitar(descripcion = "Quitar ingrediente", alPulsar = alQuitar)
            }
            OutlinedTextField(
                value = fila.nombre,
                onValueChange = { alCambiar(fila.copy(nombre = it)) },
                label = { Text("Ingrediente") },
                singleLine = true,
                isError = errNombre != null,
                supportingText = { if (errNombre != null) Text(errNombre) },
                modifier = Modifier.fillMaxWidth().padding(end = 48.dp)
            )
        }
    }
}

@Composable
fun BotonQuitar(descripcion: String, alPulsar: () -> Unit) {
    IconButton(onClick = alPulsar, modifier = Modifier.padding(top = 8.dp)) {
        Icon(painter = painterResource(id = R.drawable.ic_close), contentDescription = descripcion,
            tint = MaterialTheme.colorScheme.primary)
    }
}

@Composable
fun TextoError(texto: String) {
    Text(text = texto, fontFamily = FontFamily.SansSerif, fontSize = 14.sp,
        color = MaterialTheme.colorScheme.error)
}

@Preview(showBackground = true)
@Composable
fun PantallaNuevaRecetaPreview() {
    Pantallas_cocteleriaTheme {
        PantallaNuevaReceta(alGuardar = { }, alVolver = { })
    }
}
