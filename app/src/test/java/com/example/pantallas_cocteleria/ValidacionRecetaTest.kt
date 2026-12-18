package com.example.pantallas_cocteleria

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class ValidacionRecetaTest {

    private val filaValida = FilaIngrediente(cantidad = "50", unidad = "ml", nombre = "Ron")

    @Test
    fun nombreObligatorio() {
        assertNotNull(errorNombre("   "))
        assertNull(errorNombre("Mojito"))
    }

    @Test
    fun cantidadEntre1y200() {
        assertNotNull(errorCantidad("0"))
        assertNull(errorCantidad("1"))
        assertNull(errorCantidad("200"))
        assertNotNull(errorCantidad("201"))
        assertNotNull(errorCantidad("abc"))
        assertNotNull(errorCantidad(""))
    }

    @Test
    fun etiquetasMaximoTres() {
        assertNull(errorEtiquetas(""))
        assertNull(errorEtiquetas("Fresco, Cítrico, Dulce"))
        assertNotNull(errorEtiquetas("a, b, c, d"))
        assertNotNull(errorEtiquetas("a,,b"))
    }

    @Test
    fun noSeGuardaSinIngredientesNiPasos() {
        assertNull(construirCoctel("Mojito", "", emptyList(), listOf("Mezclar")))
        assertNull(construirCoctel("Mojito", "", listOf(filaValida), emptyList()))
        assertNull(construirCoctel("Mojito", "", listOf(filaValida), listOf("  ")))
    }

    @Test
    fun formularioValidoCreaElCoctel() {
        val coctel = construirCoctel(" Mojito ", "Fresco , Cítrico", listOf(filaValida), listOf("Mezclar"))
        assertNotNull(coctel)
        assertEquals("Mojito", coctel!!.nombre)
        assertEquals("Fresco · Cítrico", coctel.etiqueta)
        assertEquals(listOf(IngredientesCoctel(50, "Ron", "ml")), coctel.ingredientes)
        assertNull(coctel.imagen)
        assertEquals(listOf("Mezclar"), coctel.pasos)
    }
}
