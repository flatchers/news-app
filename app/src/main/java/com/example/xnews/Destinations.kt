package com.example.xnews

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.ui.graphics.vector.ImageVector

interface Destinations {
    val route: String
    val icon: ImageVector
    val title: String
}

object Home: Destinations {
    override val route = "Home"
    override val icon = Icons.Outlined.Home
    override val title = "Home"
}

object Category: Destinations {
    override val route = "Category"
    override val icon = Icons.Outlined.Menu
    override val title = "Category"
}