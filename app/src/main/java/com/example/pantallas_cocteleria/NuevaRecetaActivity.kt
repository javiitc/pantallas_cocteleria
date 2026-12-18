package com.example.pantallas_cocteleria

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.pantallas_cocteleria.ui.theme.Pantallas_cocteleriaTheme

class NuevaRecetaActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Pantallas_cocteleriaTheme {
                PantallaNuevaReceta(
                    alGuardar = { coctel ->
                        setResult(RESULT_OK, Intent().putExtra(EXTRA_COCTEL, coctel))
                        finish()
                    },
                    alVolver = { finish() }
                )
            }
        }
    }
}
