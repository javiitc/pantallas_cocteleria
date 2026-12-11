package com.example.pantallas_cocteleria
import android.os.Parcelable
import androidx.annotation.DrawableRes
import kotlinx.parcelize.Parcelize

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
    @DrawableRes val imagen: Int? = null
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
            imagen = R.drawable.mojito
        ), Coctel(
            nombre = "Margarita",
            etiqueta = "Fresco · Amargo",
            ingredientes = listOf(
                IngredientesCoctel(cantidad = 50, nombre = "Tequila", unidad = "ml"),
                IngredientesCoctel(cantidad = 45, nombre = "Limón", unidad = "ml"),
                IngredientesCoctel(cantidad = 30, nombre = "Triple Seco", unidad = "ml")),
            imagen = R.drawable.margarita),
        Coctel(nombre = "Cosmopolitan",
            etiqueta = "Fresco · Amargo",
            ingredientes = listOf(
                IngredientesCoctel(cantidad = 50, nombre = "Vodka", unidad = "ml"),
                IngredientesCoctel(cantidad = 45, nombre = "Arándanos", unidad = "ml"),
                IngredientesCoctel(cantidad = 30, nombre = "Triple Seco", unidad = "ml"),
                IngredientesCoctel(cantidad = 30, nombre = "Lima", unidad = "ml")
            ), imagen = R.drawable.cosmopolitan),
        Coctel(nombre = "Daiquiri",
            etiqueta = "Fresco · Citríco",
            ingredientes = listOf(
                IngredientesCoctel(cantidad = 50, nombre = "Ron Blanco", unidad = "ml"),
                IngredientesCoctel(cantidad = 30, nombre = "Limón", unidad = "ml"),
                IngredientesCoctel(cantidad = 20, nombre = "Azúcar", unidad = "ml")),
            imagen = R.drawable.daiquiri),
        Coctel(nombre = "Espresso Martini",
            etiqueta = "Café · Dulce",
            ingredientes = listOf(
                IngredientesCoctel(cantidad = 50, nombre = "Vodka", unidad = "ml"),
                IngredientesCoctel(cantidad = 50, nombre = "Cafe", unidad = "ml"),
                IngredientesCoctel(cantidad = 30, nombre = "Káhlua", unidad = "ml"),
                IngredientesCoctel(cantidad = 15, nombre = "Azucar", unidad = "ml")),
            imagen = R.drawable.espresso_martini),
        Coctel(nombre = "Negroni",
            etiqueta = "Cítrico · Amargo",
            ingredientes = listOf(
                IngredientesCoctel(cantidad = 30, nombre = "Ginebra", unidad = "ml"),
                IngredientesCoctel(cantidad = 30, nombre = "Campari", unidad = "ml"),
                IngredientesCoctel(cantidad = 30, nombre = "Vermouth Rojo", unidad = "ml")),
            imagen = R.drawable.negroni),
        Coctel(nombre = "Pornstar Martini",
            etiqueta = "Dulce",
            ingredientes = listOf(
                IngredientesCoctel(cantidad = 50, nombre = "Vodka", unidad = "ml"),
                IngredientesCoctel(cantidad = 30, nombre = "Licor de Maracuyá", unidad = "ml"),
                IngredientesCoctel(cantidad = 50, nombre = "Maracuyá", unidad = "ml"),
                IngredientesCoctel(cantidad = 20, nombre = "Vainilla", unidad = "ml")),
            imagen = R.drawable.pornstar_martini),
        Coctel(nombre = "Old Fashioned",
            etiqueta = "Amargo",
            ingredientes = listOf(
                IngredientesCoctel(cantidad = 50, nombre = "Whisky Bourbon", unidad = "ml"),
                IngredientesCoctel(cantidad = 3, nombre = "Angostura", unidad = "dashes"),
                IngredientesCoctel(cantidad = 15, nombre = "Azúcar", unidad = "ml")),
            imagen = R.drawable.old_fashioned),
        Coctel(nombre = "Whisky Sour",
            etiqueta = "Dulce · Sedoso",
            ingredientes = listOf(
                IngredientesCoctel(cantidad = 50, nombre = "Whisky", unidad = "ml"),
                IngredientesCoctel(cantidad = 30, nombre = "Limón", unidad = "ml"),
                IngredientesCoctel(cantidad = 30, nombre = "Azúcar", unidad = "ml"),
                IngredientesCoctel(cantidad = 20, nombre = "Clara de Huevo", unidad = "ml")),
            imagen = R.drawable.sour),
        Coctel (nombre = "Dry Martini",
            etiqueta = "Seco",
            ingredientes = listOf(
                IngredientesCoctel(cantidad = 50, nombre = "Vodka / Ginebra", unidad = "ml"),
                IngredientesCoctel(cantidad = 15, nombre = "Vermouth Seco", unidad = "ml")),
            imagen = R.drawable.dry_martini))
}