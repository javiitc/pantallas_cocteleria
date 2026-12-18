package com.example.pantallas_cocteleria

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.content.IntentCompat
import com.example.pantallas_cocteleria.ui.theme.Pantallas_cocteleriaTheme

class DetalleActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val coctel = IntentCompat.getParcelableExtra(intent, EXTRA_COCTEL, Coctel::class.java)
        if (coctel == null) {
            finish()
            return
        }

        setContent {
            Pantallas_cocteleriaTheme {
                PantallaDetalles(coctel = coctel, alVolver = { finish() })
            }
        }
    }
}
