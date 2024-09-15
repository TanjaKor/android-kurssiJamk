package com.example.jetpackdemo

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.jetpackdemo.ui.theme.JetPackDemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetPackDemoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Log.d("MyApp", innerPadding.toString())
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    var clicked by remember { mutableIntStateOf(0)}
    var newName by remember {mutableStateOf("")}
    var names by remember {mutableStateOf(listOf<String>())}


    Column {
        Text(
            text = "Hello $name!",
            modifier = modifier
        )
        Button(onClick = {
            Log.d("MyApp", "Button clicked")
        }) {
            Text(text = "Filled")
        }
        ElevatedButtonExample {
            Log.d("MyAPp", "Elevated Button clicked")
        }
        //lisätään coilin avulla netistä kuva, muista kysyä lupa käyttää internettiä
        AsyncImage(
            model ="https://student.labranet.jamk.fi/~mapas/android.png",
            contentDescription = null,
            //modifier on uusi modifier
            modifier = Modifier
                .height(60.dp)
                .width(60.dp)
                .clickable {
                    clicked++
                }
        )
        Text("Android has been clicked $clicked times")
        TextField(
            value = newName,
            onValueChange = { newName = it },
            label = { Text("name") }
        )
        Button(onClick = {
            names = names + newName
            Log.d("MyyApp", names.toString())
            newName = ""
        }) {
            Text(text = "Add")
        }
        //list of names
        Column(
            modifier = Modifier
                .background(Color.LightGray)
                .size(100.dp)
                .verticalScroll(rememberScrollState())
        ) {
            names.forEach { name ->
                Text(name)
            }
        }
    }
}
//Näin voit siirtää tietoa erillisistä komponenteista toiseen, tässä
//tapauksessa pääkomponentille (Unit) (unit = container of the used component)
@Composable
fun ElevatedButtonExample(onClick: () -> Unit) {
    ElevatedButton(onClick = { onClick() }) {
        Text(text = "Elevated Button")
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    JetPackDemoTheme {
        Greeting("Android")
    }
}