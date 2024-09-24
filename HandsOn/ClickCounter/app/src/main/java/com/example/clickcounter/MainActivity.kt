package com.example.clickcounter

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.clickcounter.ui.theme.ClickCounterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ClickCounterTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ClickCounter(
                        modifier = Modifier.padding(innerPadding),
                        viewModel = viewModel
                    )
                }
            }
        }
        }}
//        setContent {
//            ClickCounterTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    ClickCounter(
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }
//            }
//        }
//    }
//}


@Composable
fun ClickCounter(
    modifier: Modifier = Modifier,
    viewModel: ClickViewModel,) {
    Log.d("MyApp", "Recompose")
    val uiState by viewModel.uiState.collectAsState()
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button(
            onClick = {
                viewModel.click()
            }
        ) {
            Text("Click!")
        }
        Text(
            text = "Clicked ${uiState.count} times.",
            )
    }}


//@Composable
//fun ClickCounter(modifier: Modifier = Modifier){
//    Log.d("MyApp", "Recompose")
//    var clicked by remember { mutableIntStateOf(0) }
//    //var clicked by rememberSaveable { mutableIntStateOf(0) }
//    Column(
//        modifier = modifier.fillMaxSize(),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center
//    )    {
//        Button(
//            onClick = {
//                clicked++
//            }
//        ){
//            Text("Click!")
//        }
//        Text(
//            text = "Clicked $clicked times.",
//            )
//    }
//}
//
//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    ClickCounterTheme {
//
//    }
//}