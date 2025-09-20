package com.example.menudietetico.ui.pantallas

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.menudietetico.modelos.Elemento_menu
import com.example.menudietetico.ui.moleculas.botones_circulares

@Preview(showBackground = true)
@Composable
fun pantalla_menu(modificador: Modifier = Modifier) {
    var menus by remember {
        mutableStateOf(
            mutableListOf<Elemento_menu>(
                Elemento_menu(
                    nombre = "Principal",
                    5,
                    arrayOf("Personaje", "Amigos", "Mensajes", "Locaciones", "Configuracion"),
                    arrayOf(1, 2, 3, 4, 5),
                    0
                ),
                Elemento_menu(
                    nombre = "Personaje", 3,
                    arrayOf("Items", "Skills", "Equipamiento"), arrayOf(6, 7, 8), 1
                ),
                Elemento_menu(
                    nombre = "Amigos", 3,
                    arrayOf("Jugador1", "Jugador2", "Pedro"), arrayOf(9, 10, 11), 2
                ),
                Elemento_menu(
                    nombre = "Mensajes", 3,
                    arrayOf("Jugador1", "Hola", "Jugador2", "Adios"), arrayOf(12, 13, 14), 3
                ),
                Elemento_menu(
                    nombre = "Locaciones", 6,
                    arrayOf("Piso 1", "Piso 2", "Piso 3"), arrayOf(15, 16, 17, 18, 19), 4
                ),
                Elemento_menu(
                    nombre = "Configuracion", 0,
                    arrayOf("Perfil", "Privacidad", "Pantalla"), arrayOf(20, 21, 22, 23, 24), 5
                ),
            )
        )
    }
    var menu_actual by remember { mutableStateOf(0) }

    menu_actual = actualizarMenu(menus,menu_actual)
}

@Composable
fun actualizarMenu(menus: MutableList<Elemento_menu>, menu_actual:Int): Int {
    var menu_nuevo: Int = 0
    Column {
        for (Elemento_menu in menus) {
            if (Elemento_menu.nivel == menu_actual) {
                for ((index, String) in Elemento_menu.menus_nombres.withIndex()) {
                    botones_circulares(
                        id = String,
                        al_pulsar_boton = {
                            menu_nuevo = Elemento_menu.menus_ids[index]
                        },
                    )
                }
            }
        }
    }
    return menu_nuevo
}
