package com.example.foodorderapp

data class MenuItem(
    val id: Int,
    val name: String,
    val price: Int,
    var quantity: Int = 0
)

val dummyMenuItems = listOf(
    MenuItem(1, "Nasi Goreng", 15000),
    MenuItem(2, "Mie Ayam", 12000),
    MenuItem(3, "Ayam Bakar", 25000),
    MenuItem(4, "Soto Ayam", 13000),
    MenuItem(5, "Gado-Gado", 11000),
    MenuItem(6, "Es Teh Manis", 5000),
    MenuItem(7, "Jus Alpukat", 10000),
    MenuItem(8, "Bakso", 14000),
)