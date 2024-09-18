package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeTheme {
                Scaffold(
                    topBar = {
                        CenterAlignedTopAppBar(
                            colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                                containerColor = Color.Yellow,
                                titleContentColor = Color.Black,
                            ),
                            title = {
                                Text(
                                    stringResource(id = R.string.app_name),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        )
                    },
                    modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LemonadeTree(
                        modifier = Modifier.padding(innerPadding).background(Color.Black)
                    )
                }
            }
        }
    }
}

@Composable
fun LemonadeTree(modifier: Modifier = Modifier) {
    var step by remember { mutableStateOf(1) }
    var imageResource = R.drawable.lemon_tree
    var textResource = R.string.lemon_select
    var contentDesc = R.string.lemon_tree
    var times by remember { mutableStateOf(0)}
    when(step)
    {
        1 -> {
            imageResource = R.drawable.lemon_tree
            textResource = R.string.lemon_select
            contentDesc = R.string.lemon_tree
            times = (2..4).random()
        }
        2 -> {
            imageResource = R.drawable.lemon_squeeze
            textResource = R.string.lemon_squeeze
            contentDesc = R.string.lemon
        }
        3 -> {
            imageResource =R.drawable.lemon_drink
            textResource = R.string.lemon_drink
            contentDesc = R.string.glass
        }
        else -> {
            imageResource = R.drawable.lemon_restart
            textResource = R.string.lemon_start_again
            contentDesc = R.string.empty
        }
    }
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {
        Image(
            painter = painterResource(imageResource),
            contentDescription = contentDesc.toString(),
            modifier = Modifier
                .clickable {
                    if (step == 2) {
                        times--
                        if(times == 0)
                        {step = 3}
                    }
                    else if (step<4)
                        { step++}
                    else {step=1}
                }
                .border(4.dp, Color.White, CutCornerShape(6.dp))
                .background(Color.LightGray, CutCornerShape(6.dp))
                .padding(20.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(stringResource(textResource), color = Color.White, fontSize = 18.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun LemonadePreview() {
    LemonadeTheme {
        LemonadeTree()
    }
}