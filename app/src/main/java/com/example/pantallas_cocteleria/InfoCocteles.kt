package com.example.pantallas_cocteleria
import android.os.Parcelable
import androidx.annotation.DrawableRes
import kotlinx.parcelize.Parcelize

const val EXTRA_COCTEL = "EXTRA_COCTEL"

@Parcelize
data class IngredientesCoctel(
    val cantidad: Int,
    val nombre: String,
    val unidad: String
) : Parcelable

@Parcelize
data class Coctel(
    val nombre: String,
    val etiqueta: String,
    val ingredientes: List<IngredientesCoctel>,
    @DrawableRes val imagen: Int? = null,
    val pasos: List<String> = emptyList()
) : Parcelable

object CartaCocteles {
    val cocteles = listOf(
        Coctel(
            nombre = "Mojito",
            etiqueta = "Fresco · Citríco",
            ingredientes = listOf(
                IngredientesCoctel(cantidad = 50, nombre = "Ron Blanco", unidad = "ml"),
                IngredientesCoctel(cantidad = 45, nombre = "Limón", unidad = "ml"),
                IngredientesCoctel(cantidad = 30, nombre = "Azúcar", unidad = "ml"),
            ),
            imagen = R.drawable.mojito,
            pasos = listOf(
                "Machaca suavemente la hierbabuena con el azúcar y el limón en el vaso.",
                "Llena el vaso de hielo picado y añade el ron.",
                "Completa con soda y remueve de abajo arriba."
            )
        ), Coctel(
            nombre = "Margarita",
            etiqueta = "Fresco · Amargo",
            ingredientes = listOf(
                IngredientesCoctel(cantidad = 50, nombre = "Tequila", unidad = "ml"),
                IngredientesCoctel(cantidad = 45, nombre = "Limón", unidad = "ml"),
                IngredientesCoctel(cantidad = 30, nombre = "Triple Seco", unidad = "ml")),
            imagen = R.drawable.margarita,
            pasos = listOf(
                "Escarcha el borde de la copa con sal.",
                "Agita el tequila, el triple seco y el limón con hielo.",
                "Cuela en la copa fría."
            )),
        Coctel(nombre = "Cosmopolitan",
            etiqueta = "Fresco · Amargo",
            ingredientes = listOf(
                IngredientesCoctel(cantidad = 50, nombre = "Vodka", unidad = "ml"),
                IngredientesCoctel(cantidad = 45, nombre = "Arándanos", unidad = "ml"),
                IngredientesCoctel(cantidad = 30, nombre = "Triple Seco", unidad = "ml"),
                IngredientesCoctel(cantidad = 30, nombre = "Lima", unidad = "ml")
            ), imagen = R.drawable.cosmopolitan,
            pasos = listOf(
                "Agita todos los ingredientes con hielo.",
                "Cuela en una copa de cóctel fría.",
                "Decora con piel de naranja."
            )),
        Coctel(nombre = "Daiquiri",
            etiqueta = "Fresco · Citríco",
            ingredientes = listOf(
                IngredientesCoctel(cantidad = 50, nombre = "Ron Blanco", unidad = "ml"),
                IngredientesCoctel(cantidad = 30, nombre = "Limón", unidad = "ml"),
                IngredientesCoctel(cantidad = 20, nombre = "Azúcar", unidad = "ml")),
            imagen = R.drawable.daiquiri,
            pasos = listOf(
                "Agita el ron, el limón y el azúcar con hielo.",
                "Cuela dos veces en una copa fría."
            )),
        Coctel(nombre = "Espresso Martini",
            etiqueta = "Café · Dulce",
            ingredientes = listOf(
                IngredientesCoctel(cantidad = 50, nombre = "Vodka", unidad = "ml"),
                IngredientesCoctel(cantidad = 50, nombre = "Cafe", unidad = "ml"),
                IngredientesCoctel(cantidad = 30, nombre = "Káhlua", unidad = "ml"),
                IngredientesCoctel(cantidad = 15, nombre = "Azucar", unidad = "ml")),
            imagen = R.drawable.espresso_martini,
            pasos = listOf(
                "Prepara un espresso y déjalo enfriar un poco.",
                "Agita con fuerza todos los ingredientes con hielo.",
                "Cuela en copa y decora con tres granos de café."
            )),
        Coctel(nombre = "Negroni",
            etiqueta = "Cítrico · Amargo",
            ingredientes = listOf(
                IngredientesCoctel(cantidad = 30, nombre = "Ginebra", unidad = "ml"),
                IngredientesCoctel(cantidad = 30, nombre = "Campari", unidad = "ml"),
                IngredientesCoctel(cantidad = 30, nombre = "Vermouth Rojo", unidad = "ml")),
            imagen = R.drawable.negroni,
            pasos = listOf(
                "Remueve los tres ingredientes con hielo en un vaso mezclador.",
                "Sirve en vaso bajo con un cubo grande de hielo.",
                "Decora con piel de naranja."
            )),
        Coctel(nombre = "Pornstar Martini",
            etiqueta = "Dulce",
            ingredientes = listOf(
                IngredientesCoctel(cantidad = 50, nombre = "Vodka", unidad = "ml"),
                IngredientesCoctel(cantidad = 30, nombre = "Licor de Maracuyá", unidad = "ml"),
                IngredientesCoctel(cantidad = 50, nombre = "Maracuyá", unidad = "ml"),
                IngredientesCoctel(cantidad = 20, nombre = "Vainilla", unidad = "ml")),
            imagen = R.drawable.pornstar_martini,
            pasos = listOf(
                "Agita todos los ingredientes con hielo.",
                "Cuela en copa fría y decora con medio maracuyá."
            )),
        Coctel(nombre = "Old Fashioned",
            etiqueta = "Amargo",
            ingredientes = listOf(
                IngredientesCoctel(cantidad = 50, nombre = "Whisky Bourbon", unidad = "ml"),
                IngredientesCoctel(cantidad = 3, nombre = "Angostura", unidad = "dashes"),
                IngredientesCoctel(cantidad = 15, nombre = "Azúcar", unidad = "ml")),
            imagen = R.drawable.old_fashioned,
            pasos = listOf(
                "Disuelve el azúcar con la angostura en el vaso.",
                "Añade hielo y el bourbon, y remueve un minuto.",
                "Perfuma con piel de naranja."
            )),
        Coctel(nombre = "Whisky Sour",
            etiqueta = "Dulce · Sedoso",
            ingredientes = listOf(
                IngredientesCoctel(cantidad = 50, nombre = "Whisky", unidad = "ml"),
                IngredientesCoctel(cantidad = 30, nombre = "Limón", unidad = "ml"),
                IngredientesCoctel(cantidad = 30, nombre = "Azúcar", unidad = "ml"),
                IngredientesCoctel(cantidad = 20, nombre = "Clara de Huevo", unidad = "ml")),
            imagen = R.drawable.sour,
            pasos = listOf(
                "Agita todos los ingredientes sin hielo para montar la clara.",
                "Vuelve a agitar con hielo.",
                "Cuela en vaso bajo con hielo."
            )),
        Coctel (nombre = "Dry Martini",
            etiqueta = "Seco",
            ingredientes = listOf(
                IngredientesCoctel(cantidad = 50, nombre = "Vodka / Ginebra", unidad = "ml"),
                IngredientesCoctel(cantidad = 15, nombre = "Vermouth Seco", unidad = "ml")),
            imagen = R.drawable.dry_martini,
            pasos = listOf(
                "Remueve la ginebra y el vermouth con hielo en un vaso mezclador.",
                "Cuela en copa muy fría y decora con una aceituna."
            )))
}