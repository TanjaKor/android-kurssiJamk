package com.example.mycompanyapp.ui.components

//import com.example.mycompanyapp.LocalTheme
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mycompanyapp.LoginActivity
import com.example.mycompanyapp.R
import com.example.mycompanyapp.navigation.DrawerScreen
import com.example.mycompanyapp.navigation.NavigationViewModel
import com.example.mycompanyapp.ui.screens.EmployeesScreen
import com.example.mycompanyapp.ui.screens.HomeScreen
import com.example.mycompanyapp.ui.screens.LoginForm
import com.example.mycompanyapp.ui.screens.NewsScreen
import com.example.mycompanyapp.ui.screens.OfficesScreen
import com.example.mycompanyapp.ui.screens.SettingsScreen
import com.example.mycompanyapp.ui.viewmodels.EmployeesViewModel
import com.example.mycompanyapp.ui.viewmodels.NewsViewModel
import com.example.mycompanyapp.ui.viewmodels.OfficesViewModel
import com.example.mycompanyapp.ui.viewmodels.SharedViewModel
import com.example.ui.theme.AppTypography
import kotlinx.coroutines.launch


@Composable
fun AppLayout(
    user: String,
    loginTime: String,
    modifier: Modifier = Modifier
) {
    val sharedViewModel: SharedViewModel = viewModel()
    val newsViewModel: NewsViewModel = viewModel()
    val employeesViewModel: EmployeesViewModel = viewModel()
    val officesViewModel: OfficesViewModel = viewModel()
    val navigationViewModel: NavigationViewModel = viewModel()
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current

    // Observe dark mode state using LocalTheme
    //val isDarkMode = LocalTheme.current.isDark

    // ModalNavigationDrawer to hold the drawer
    MaterialTheme(
        //colorScheme = if (isDarkMode) darkColorScheme() else lightColorScheme(),
        colorScheme = lightColorScheme(),
        typography = AppTypography)
    {
        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                // Drawer content with navigation options
                ModalDrawerSheet {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.SpaceBetween,
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Image(
                                painter = painterResource(id = R.drawable.avatar),
                                contentDescription = stringResource(id = R.string.avatar_desc)
                            )
                            Text(user, style = TextStyle(fontSize = 20.sp))
                            Text("tamako@firma.fi")
                            Spacer(modifier = Modifier.height(20.dp))
                            // Navigation items in the drawer
                            NavigationDrawerItem(
                                label = { Text(text = "Home") },
                                selected = navigationViewModel.selectedScreen.value == DrawerScreen.Home,
                                onClick = {
                                    navigationViewModel.changeScreen(DrawerScreen.Home)
                                    navController.navigate("home") // Navigate to home screen
                                    coroutineScope.launch { drawerState.close() } // Close the drawer
                                }
                            )
                            NavigationDrawerItem(
                                label = { Text(text = "News") },
                                selected = navigationViewModel.selectedScreen.value == DrawerScreen.News,
                                onClick = {
                                    navigationViewModel.changeScreen(DrawerScreen.News)
                                    navController.navigate("news") // Navigate to news screen
                                    coroutineScope.launch { drawerState.close() } // Close the drawer
                                }
                            )
                            NavigationDrawerItem(
                                label = { Text(text = "Employees") },
                                selected = navigationViewModel.selectedScreen.value == DrawerScreen.Employees,
                                onClick = {
                                    navigationViewModel.changeScreen(DrawerScreen.Employees)
                                    navController.navigate("employees") // Navigate to home screen
                                    coroutineScope.launch { drawerState.close() } // Close the drawer
                                }
                            )
                            NavigationDrawerItem(
                                label = { Text(text = "Offices") },
                                selected = navigationViewModel.selectedScreen.value == DrawerScreen.Offices,
                                onClick = {
                                    navigationViewModel.changeScreen(DrawerScreen.Offices)
                                    navController.navigate("offices") // Navigate to home screen
                                    coroutineScope.launch { drawerState.close() } // Close the drawer
                                }
                            )
                            NavigationDrawerItem(
                                label = { Text(text = "Settings") },
                                selected = navigationViewModel.selectedScreen.value == DrawerScreen.Settings,
                                onClick = {
                                    navigationViewModel.changeScreen(DrawerScreen.Settings)
                                    navController.navigate("settings") // Navigate to home screen
                                    coroutineScope.launch { drawerState.close() } // Close the drawer
                                }
                            )
                                                    }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            // Logout with TextButton
                            TextButton(
                                onClick = {
                                    coroutineScope.launch { drawerState.close() } // Close the drawer
                                     // Perform logout logic here
                                    Toast.makeText(context, "You have been logged out.", Toast.LENGTH_SHORT).show()

                                    // Navigate to the login screen
                                    val intent = Intent(context, LoginActivity::class.java)
                                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                                    context.startActivity(intent)
                                }
                            ) {
                                Text("Logout", fontSize = 20.sp)
                            }
                            Text("Firma App")
                            Text("Version 1.1.1.")
                        }
                    }
                }
            }
        ) {
            // Main content area
            Column(modifier = modifier.fillMaxSize()) {
                // TopAppBar with drawer button
                CenterAlignedTopAppBar(drawerState = drawerState, coroutineScope = coroutineScope)
                // Navigation host to display different screens
                NavHost(navController = navController, startDestination = "home") {
                    composable("home") {
                        HomeScreen(user, loginTime)
                    }
                    composable("news") {
                        NewsScreen(
                            newsUiState = newsViewModel.newsUiState,
                            newsViewModel)
                    }
                    composable("employees") {
                        EmployeesScreen(
                            employeesUiState = employeesViewModel.employeesUiState,
                            employeesViewModel)
                    }
                    composable("offices") {
                        OfficesScreen(officesUiState = officesViewModel.officesUiState,
                            sharedViewModel = sharedViewModel)
                    }
                    composable("settings") {
                        SettingsScreen(
                            user,
                            loginTime,
                            employeesViewModel,
                            sharedViewModel,
                            newsViewModel)
                    }
                }
            }
        }
    }
}