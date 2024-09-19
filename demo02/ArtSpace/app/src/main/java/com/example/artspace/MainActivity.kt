package com.example.artspace

import android.graphics.Paint.Align
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            ArtSpaceTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ArtwithImageTextAndButtons(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ArtwithImageTextAndButtons(modifier: Modifier= Modifier){
    var currentImage by remember { mutableStateOf(1) }
    var currentTitle by remember { mutableStateOf(1) }
    var currentArtist by remember { mutableStateOf(1) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        when(currentImage) {
            1 -> {
                ArtWorkImage(imgRes = R.drawable.pic1)
                ArtWorkInfoText(
                    titleResource = R.string.party_title,
                    artistResource = R.string.androidparty_artist                )
                DisplayControllers(
                    onNextClick = {
                        Log.d("MyapP", "next clicked $currentImage")
                        currentImage++
                        currentTitle++
                        currentArtist++
                    },
                    onPreviousClick = {
                        Log.d("MyapP", "previous clicked $currentImage")
                        currentImage = 4
                        currentTitle = 4
                        currentArtist = 4
                    }
                )
            }
            2 -> {
                ArtWorkImage(imgRes = R.drawable.pic2)
                ArtWorkInfoText(titleResource = R.string.eye_title,
                    artistResource = R.string.eye_artist)
                DisplayControllers(
                    onNextClick = {
                        currentImage++
                        currentTitle++
                        currentArtist++
                    },
                    onPreviousClick = {
                        currentImage--
                        currentTitle--
                        currentArtist--
                    }
                )
            }
            3 -> {
                ArtWorkImage(imgRes = R.drawable.pic3)
                ArtWorkInfoText(titleResource = R.string.child_title,
                    artistResource = R.string.child_artist)
                DisplayControllers(
                    onNextClick = {
                        currentImage++
                        currentTitle++
                        currentArtist++
                    },
                    onPreviousClick = {
                        currentImage--
                        currentTitle--
                        currentArtist--
                    }
                )
            }
            else -> {
                ArtWorkImage(imgRes = R.drawable.pic4)
                ArtWorkInfoText(titleResource = R.string.dadalorian_title,
                    artistResource = R.string.dadalorian_artist)
                DisplayControllers(
                    onNextClick = {
                        currentImage = 1
                        currentTitle= 1
                        currentArtist = 1
                    },
                    onPreviousClick = {
                        currentImage--
                        currentTitle--
                        currentArtist--
                    }
                )
            }
        }
    }
}


@Composable
fun ArtWorkImage(imgRes: Int, modifier: Modifier = Modifier) {
   Image(
        painter = painterResource(imgRes),
        contentDescription = null,
        modifier = Modifier
            .padding(15.dp)
            .border(7.dp, Color.Black)
    )
}

@Composable
fun ArtWorkInfoText(titleResource: Int, artistResource: Int, modifier: Modifier = Modifier) {
    Column(
        modifier = Modifier.padding(top = 20.dp, bottom = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    )  {
        Text(
            text = stringResource(titleResource),
            fontWeight = FontWeight(700),
            fontSize = 24.sp,
            textAlign = TextAlign.Center
        )
        Text(
            text = stringResource(artistResource),
            fontStyle = FontStyle.Italic,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun DisplayControllers(
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit,
    modifier: Modifier=Modifier) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,) {
        Button( onClick = { onPreviousClick() } ) {
            Text(text = "Previous")
        }
        Button  (onClick = { onNextClick() }) {
            Text(text = "Next")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArtPreview() {
    ArtSpaceTheme {
        ArtwithImageTextAndButtons()
    }
}