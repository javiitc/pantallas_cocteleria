package com.example.pantallas_cocteleria

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pantallas_cocteleria.ui.theme.Pantallas_cocteleriaTheme

@Composable
fun PantallaDetalles(coctel: Coctel, alVolver: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()
        .background(MaterialTheme.colorScheme.background)
        .verticalScroll(rememberScrollState())
        .navigationBarsPadding()) {

        ImagenCoctel(imagen = coctel.imagen, nombre = coctel.nombre, alVolver = alVolver)

        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = coctel.nombre.uppercase(), fontFamily = FontFamily.SansSerif, fontSize = 28.sp,
                color = MaterialTheme.colorScheme.onBackground)

            if (coctel.etiqueta.isNotBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = coctel.etiqueta, fontFamily = FontFamily.SansSerif, fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.clip(RoundedCornerShape(4.dp))
                        .background(MaterialTheme.colorScheme.primary).padding(horizontal = 6.dp, vertical = 2.dp))
            }

            Spacer(modifier = Modifier.height(24.dp))
            TituloSeccion(texto = "INGREDIENTES")
            Card(shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
                modifier = Modifier.fillMaxWidth()) {

                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    coctel.ingredientes.forEach { ingrediente ->
                        Row {
                            Text(text = "${ingrediente.cantidad} ${ingrediente.unidad}", fontFamily = FontFamily.SansSerif,
                                fontSize = 16.sp, color = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.width(96.dp))
                            Text(text = ingrediente.nombre, fontFamily = FontFamily.SansSerif, fontSize = 16.sp,
                                color = MaterialTheme.colorScheme.onPrimary)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            TituloSeccion(texto = "PASOS")
            if (coctel.pasos.isEmpty()) {
                Text(text = "Esta receta todavía no tiene pasos.", fontFamily = FontFamily.SansSerif, fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.onBackground)
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    coctel.pasos.forEachIndexed { indice, paso ->
                        Row {
                            Text(text = "${indice + 1}", fontFamily = FontFamily.SansSerif, fontSize = 14.sp,
                                color = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.clip(RoundedCornerShape(4.dp))
                                    .background(MaterialTheme.colorScheme.primary).padding(horizontal = 8.dp, vertical = 2.dp))
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(text = paso, fontFamily = FontFamily.SansSerif, fontSize = 16.sp,
                                color = MaterialTheme.colorScheme.onBackground)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TituloSeccion(texto: String) {
    Text(text = texto, fontFamily = FontFamily.SansSerif, fontSize = 18.sp,
        color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(bottom = 8.dp))
}

@Composable
fun ImagenCoctel (@DrawableRes imagen : Int?, nombre : String, alVolver : () -> Unit) {
    Box {
        if (imagen != null) {
            Image(
                painter = painterResource(id = imagen),
                contentDescription = nombre,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth().aspectRatio(1f)
            )
        } else {
            // Imagen genérica para los cócteles creados desde el formulario
            Box(modifier = Modifier.fillMaxWidth().aspectRatio(1f).background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center) {
                Icon(
                    painter = painterResource(id = R.drawable.coctel_generico),
                    contentDescription = nombre,
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.size(160.dp)
                )
            }
        }
        IconButton (
            onClick = alVolver,
            colors = IconButtonDefaults.iconButtonColors(containerColor = MaterialTheme.colorScheme.background),
            modifier = Modifier.statusBarsPadding().padding(8.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_arrow_back),
                contentDescription = "Volver",
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaDetallesPreview() {
    Pantallas_cocteleriaTheme {
        PantallaDetalles(coctel = CartaCocteles.cocteles.first(), alVolver = { })
    }
}
