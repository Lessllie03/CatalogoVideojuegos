package com.example.catalogovideojuegos

data class Game(
    val title: String,
    val platform: String,
    val imagen: Int // <-- Ahora es un Int para las imágenes reales
)