package com.example.composearticle

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composearticle.ui.theme.ComposeArticleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ComposeArticleTheme {
                Scaffold(modifier = Modifier.fillMaxSize(), containerColor = Color.Magenta) { innerPadding ->
                    Article(
                        title = getString(R.string.title),
                        shortText = getString(R.string.text01),
                        longText = getString(R.string.text02),
                        modifier = Modifier.padding(innerPadding),
                       )
                }
            }
        }
    }
}

@Composable
fun Article(title: String, shortText: String, longText: String, modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.bg_compose_background)
    Column (verticalArrangement = Arrangement.Center) {
        Image(painter = image, contentDescription = null)
        ArticleText(
            title = title,
            text1 = shortText,
            text2 = longText,
            modifier = Modifier
        )
    }
}

@Composable
fun ArticleText(title: String, text1: String, text2: String, modifier: Modifier = Modifier) {
    Text(
        text = title,
        fontSize = 24.sp,
        modifier = Modifier.padding(16.dp)
    )
    Text(
        text = text1,
        textAlign = TextAlign.Justify,
        modifier = Modifier
            .padding(start = 16.dp, end = 16.dp)
    )
    Text(
        text = text2,
        textAlign = TextAlign.Justify,
        modifier = Modifier.padding(16.dp)
        )
}


@Preview(showBackground = true)
@Composable
fun ArticlePreview() {
    ComposeArticleTheme {
        Article(
            title = stringResource(R.string.title),
            shortText = stringResource(R.string.text01),
            longText = stringResource(R.string.text02)
        )
    }
}