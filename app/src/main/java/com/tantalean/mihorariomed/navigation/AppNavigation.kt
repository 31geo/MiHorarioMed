package com.tantalean.mihorariomed.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.tantalean.mihorariomed.component.BottomBar
import com.tantalean.mihorariomed.component.DrawerContent
import com.tantalean.mihorariomed.component.TopBar
import com.tantalean.mihorariomed.ui.screen.EditScreen
import com.tantalean.mihorariomed.ui.screen.FormScreen
import com.tantalean.mihorariomed.ui.screen.HomeScreen
import com.tantalean.mihorariomed.viewmodel.TomaViewModel
import kotlinx.coroutines.launch

@Composable
fun AppNavigation(viewModel: TomaViewModel = viewModel()) {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val uiState by viewModel.uiState.collectAsState()

    val currentTitle = when {
        currentRoute == Screen.Home.route -> Screen.Home.title
        currentRoute == Screen.AddToma.route -> Screen.AddToma.title
        currentRoute?.startsWith("edit_toma") == true -> Screen.EditToma.title
        else -> "Mi Horario Med"
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            DrawerContent(
                currentRoute = currentRoute,
                onItemClick = { route ->
                    scope.launch { drawerState.close() }
                    if (currentRoute != route) {
                        navController.navigate(route) {
                            popUpTo(Screen.Home.route) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                }
            )
        }
    ) {
        Scaffold(
            topBar = {
                TopBar(
                    title = currentTitle,
                    onMenuClick = {
                        scope.launch {
                            if (drawerState.isClosed) drawerState.open()
                            else drawerState.close()
                        }
                    }
                )
            },
            bottomBar = {
                BottomBar(navController = navController)
            }
        ) { paddingValues ->
            NavHost(
                navController = navController,
                startDestination = Screen.Home.route,
                modifier = Modifier.padding(paddingValues)
            ) {
                composable(Screen.Home.route) {
                    HomeScreen(
                        uiState = uiState,
                        onEdit = { id ->
                            navController.navigate(Screen.EditToma.createRoute(id))
                        },
                        onDelete = { id -> viewModel.deleteToma(id) },
                        onRefresh = { viewModel.loadTomas() },
                        onClearError = { viewModel.clearError() }
                    )
                }

                composable(Screen.AddToma.route) {
                    FormScreen(
                        uiState = uiState,
                        onSave = { toma -> viewModel.createToma(toma) },
                        onSuccess = {
                            navController.navigate(Screen.Home.route) {
                                popUpTo(Screen.Home.route) { inclusive = true }
                            }
                        },
                        onClearError = { viewModel.clearError() },
                        onClearSuccess = { viewModel.clearOperationSuccess() }
                    )
                }

                composable(
                    route = Screen.EditToma.route,
                    arguments = listOf(navArgument("id") { type = NavType.IntType })
                ) { backStackEntry ->
                    val id = backStackEntry.arguments?.getInt("id") ?: return@composable
                    EditScreen(
                        tomaId = id,
                        uiState = uiState,
                        onUpdate = { tomaId, toma -> viewModel.updateToma(tomaId, toma) },
                        onSuccess = {
                            navController.navigate(Screen.Home.route) {
                                popUpTo(Screen.Home.route) { inclusive = true }
                            }
                        },
                        onClearError = { viewModel.clearError() },
                        onClearSuccess = { viewModel.clearOperationSuccess() }
                    )
                }
            }
        }
    }
}
