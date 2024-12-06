package com.example.mycompanyapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mycompanyapp.ui.theme.MyCompanyAppTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyCompanyAppTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppLayout(user = "Tanja", modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CenterAlignedTopAppBar(drawerState: DrawerState, coroutineScope: CoroutineScope) {
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(rememberTopAppBarState())
    TopAppBar(
        title = {
            Text(
                "Company App",
            )
        },
        navigationIcon = {
            IconButton(onClick = {
                coroutineScope.launch {
                    if (drawerState.isClosed) drawerState.open()
                    else drawerState.close()
                }
            }) {
                Icon(
                    imageVector = Icons.Filled.Menu,
                    contentDescription = "Menu Icon"
                )
            }
        },
        scrollBehavior = scrollBehavior,
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.primary,
        ),
    )
}

@Composable
fun AppLayout(user: String, modifier: Modifier) {
    val navController = rememberNavController() // NavController for navigation
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val coroutineScope = rememberCoroutineScope()

    // ModalNavigationDrawer to hold the drawer
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            // Drawer content with navigation options
            ModalDrawerSheet {
                Column(
                    modifier = Modifier.fillMaxSize().padding(16.dp),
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
                            selected = false,
                            onClick = {
                                navController.navigate("home") // Navigate to home screen
                                coroutineScope.launch { drawerState.close() } // Close the drawer
                            }
                        )
                        NavigationDrawerItem(
                            label = { Text(text = "News") },
                            selected = false,
                            onClick = {
                                navController.navigate("news") // Navigate to news screen
                                coroutineScope.launch { drawerState.close() } // Close the drawer
                            }
                        )
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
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
                composable("home") { HomeScreen(user) }
                composable("news") { NewsScreen() }
                //lisätään muita sitten jos kerkee
            }
        }
    }
}


@Composable
fun HomeScreen(user: String){
    Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize()) {
            //CenterAlignedTopAppBar(drawerState = drawerState, coroutineScope = coroutineScope
            //)

                UserCard(user = "Tanja")
                Spacer(modifier = Modifier.height(20.dp))
                Meetings()
                Spacer(modifier = Modifier.height(20.dp))
                Todos()
            }
        }

@Composable
fun NewsScreen() {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "News",
            style = TextStyle(fontSize = 24.sp),
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )
    }
}

@Composable
fun UserCard(user: String) {
//nämä siirretään login sivulle, samoin user haetaan sieltä
// variable for simple date format.
    val sdf = SimpleDateFormat("dd.MM.yyyy @ HH:mm")

// calling a simple date format
    val formatTime = sdf.format(Date())
    val time = formatTime

    Card(colors = CardDefaults.cardColors(
        containerColor = Color.LightGray,
    ),) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(25.dp)) {
            Image(
                painter = painterResource(id = R.drawable.avatar),
                contentDescription = stringResource(id = R.string.avatar_desc)
            )
            Text(text = user, style = TextStyle(fontSize = 20.sp))
            Text(text = "You logged in $time")
        }
    }
}

//miksi tämä ei toimi lazy columinina mutta todos toimii???
@Composable
fun Meetings() {
    LazyColumn {
        item {
            Text(
                text = "Meetings",
                style = TextStyle(fontSize = 20.sp),
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth())
            MeetingInfo()
            MeetingInfo()
            MeetingInfo()
            MeetingInfo()
            MeetingInfo()
            MeetingInfo()
            MeetingInfo()
            MeetingInfo()
            MeetingInfo()
        }

    }
}

@Composable
fun MeetingInfo() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(modifier = Modifier.padding(12.dp),
            imageVector = Icons.Filled.DateRange,
            contentDescription = "Edit Icon"
        )
        Column {
            Text(text = "Lääkäri")
            Text(text = "8.12.2024 22:00")
        }
    }
}

@Composable
fun Todos() {
    LazyColumn {
        item {
            Text(
                text = "Todos",
                style = TextStyle(fontSize = 20.sp),
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth())
            TodoInfo()
            TodoInfo()
            TodoInfo()
            TodoInfo()
            TodoInfo()
            TodoInfo()
            TodoInfo()

        }

    }
}

@Composable
fun TodoInfo() {
    // Using remember correctly to store the state across recompositions
    var checked by remember { mutableStateOf(false) }

    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(
            checked = checked,
            onCheckedChange = { checked = it }
        )
        Text("Tee jotain tärkeää")
    }
}

@Preview
@Composable
fun UserCardPreview() {
    AppLayout(user = "Tanja", modifier = Modifier)
}