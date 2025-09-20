package com.example.menudietetico.modelos

data class Elemento_menu(
    val nombre: String,
    val submenus: Int,
    val menus_nombres: Array<String>,
    val menus_ids: Array<Int>,
    val nivel: Int
)