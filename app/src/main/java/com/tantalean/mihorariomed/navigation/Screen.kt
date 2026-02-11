package com.tantalean.mihorariomed.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    data object Home : Screen("home", "Inicio", Icons.Filled.Home)
    data object AddToma : Screen("add_toma", "Nueva Toma", Icons.Filled.Add)
    data object EditToma : Screen("edit_toma/{id}", "Editar Toma", Icons.Filled.Edit) {
        fun createRoute(id: Int) = "edit_toma/$id"
    }
}
