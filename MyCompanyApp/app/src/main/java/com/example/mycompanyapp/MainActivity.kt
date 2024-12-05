package com.example.mycompanyapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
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
                    // Initialize the list of messages here, not globally
                    HomePage(modifier = Modifier.padding(innerPadding))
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
            IconButton(onClick = { // Toggle the drawer when the hamburger icon is clicked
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
fun HomePage(modifier: Modifier) {
    // Drawer state to control the opening and closing of the drawer
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val coroutineScope = rememberCoroutineScope() // Coroutine scope for drawer actions

    // Main drawer
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text("Drawer title", modifier = Modifier.padding(16.dp))
                HorizontalDivider()
                NavigationDrawerItem(
                    label = { Text(text = "Drawer Item 1") },
                    selected = false,
                    onClick = { /* Handle navigation */ }
                )

                // Add more items as needed
            }
        }
    ) {
        // Main content
        Column( // Apply the passed modifier here
            horizontalAlignment = Alignment.CenterHorizontally) {
            CenterAlignedTopAppBar(drawerState = drawerState, coroutineScope = coroutineScope)
            Column(
                modifier.padding(top = 50.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                UserCard(user = "Tanja")
                Spacer(modifier = Modifier.height(20.dp))
                Meetings()
                Spacer(modifier = Modifier.height(20.dp))
                Todos()
            }
        }
    }

}


@Composable
fun UserCard(user: String) {
    // on below line we are creating and initializing
// variable for simple date format.
    val sdf = SimpleDateFormat("dd.MM.yyyy @ HH:mm")

// on below line we are creating a variable for
// current date and time and calling a simple
// date format in it.
    val time = sdf.format(Date())

    Card(colors = CardDefaults.cardColors(
        containerColor = Color.LightGray,
    ),) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(25.dp)) {
            Image(
                painter = painterResource(id = R.drawable.avatar),
                contentDescription = stringResource(id = R.string.avatar_desc)
            )
            Text(text = user, style = TextStyle(fontSize = 20.sp))
            Text(text = "You logged in $time",)
        }
    }
}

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
        }

    }
}

@Composable
fun MeetingInfo() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = { /* Handle menu navigation */ }) {
            Icon(
                imageVector = Icons.Filled.DateRange,
                contentDescription = "Edit Icon"
            )
        }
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
    HomePage(modifier = Modifier)
}