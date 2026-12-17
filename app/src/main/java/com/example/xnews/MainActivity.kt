package com.example.xnews

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.compose.material3.Icon
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.xnews.category.CategoryScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsApp()
        }
    }
}


@Composable
fun NewsApp() {
    val navController = rememberNavController()
    Scaffold(bottomBar = { NewsBottomNavigation(navController = navController) }) {
        Box(Modifier.padding(it)) {
            NavHost(navController = navController, startDestination = Home.route) {
                composable(Home.route) {
                    HomeScreen()
                }
                composable(Category.route) {
                    CategoryScreen()
                }
            }
        }
    }
}


@Composable
fun NewsBottomNavigation(navController: NavController) {
    val destinationList = listOf<Destinations>(
        Home,
        Category
    )

    val selectedIndex = rememberSaveable {
        mutableStateOf(0)
    }

    NavigationBar() {
        destinationList.forEachIndexed { index, destinations ->
            NavigationBarItem(
                label = { Text(text = destinations.title?: "") },
                icon = { Icon(
                    imageVector = destinations.icon,
                    contentDescription = destinations.title?: ""
                ) },
                selected = index == selectedIndex.value,
                onClick = {
                    selectedIndex.value = index
                    navController.navigate(destinationList[index].route) {
                        popUpTo(Home.route)
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}
