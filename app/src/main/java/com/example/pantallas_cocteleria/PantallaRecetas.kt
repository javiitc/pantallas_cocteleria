package com.example.pantallas_cocteleria

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pantallas_cocteleria.ui.theme.Pantallas_cocteleriaTheme

@Composable
fun TarjetaCoctel(coctel : Coctel, alPulsar : () -> Unit) {
    Card (onClick = alPulsar,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp)) {

        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = coctel.nombre.uppercase(), fontFamily = FontFamily.SansSerif, fontSize = 18.sp, color = MaterialTheme.colorScheme.onPrimary)

            Spacer (modifier = Modifier.height(8.dp))

            Text (text = coctel.etiqueta, fontFamily = FontFamily.SansSerif, fontSize = 14.sp, color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.clip(RoundedCornerShape(4.dp))
                    .background(MaterialTheme.colorScheme.background).padding(horizontal = 6.dp, vertical = 2.dp))
        }
    }
}

@Composable
fun PantallaCocteles() {
    val cocteles = remember { CartaCocteles.cocteles }

    Scaffold(containerColor = MaterialTheme.colorScheme.background) { innerpadding ->
        LazyColumn(modifier = Modifier.padding(innerpadding)) {
            items(cocteles) { coctel ->
                TarjetaCoctel(coctel = coctel, alPulsar = { })
            }
        }
    }
}