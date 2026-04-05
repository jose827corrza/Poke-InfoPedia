package com.josedev.pokedex.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.josedev.pokedex.navigation.AppNavigation
import com.josedev.pokedex.navigation.routes.AppRoute

@Composable
fun NavigationComp(modifier: Modifier = Modifier)
{
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val navigation = rememberNavController()

    // Observe current back stack entry to get current route
    val navBackStackEntry by navigation.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {}
    ) {
        Scaffold(
            bottomBar = {
                // Only show BottomBar if NOT on the Splash Screen
                if (currentRoute != AppRoute.SplashScreen().route) {
                    BottomBar(navigation)
                }
            }
        ) { innerPadding ->
            Box(modifier = Modifier.padding(innerPadding)) {
                AppNavigation(navigation = navigation)
            }
        }
    }
}

@Composable
fun BottomBar(
    navigation: NavController,
    modifier: Modifier = Modifier
) {
    BottomAppBar(
        modifier = modifier,
        actions = {
            Spacer(modifier = Modifier.weight(1f))
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                IconButton(onClick = {
                    // TODO decide how will be this information stored
                }) {
                    Icon(Icons.Default.Star, contentDescription = "Localized description")
                }

                Text(text = "Favoritos")
            }
            Spacer(modifier = Modifier.weight(1f))
        }
    )
}
