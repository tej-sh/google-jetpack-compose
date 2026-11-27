package com.example.greetingcard

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.greetingcard.ui.theme.GreetingCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GreetingCardTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background
                ) {

                    BusinessCard(
                        name = "j'niger", email = "gmail.com", ph_no = "903909"
                    )
                }
            }
        }
    }
}

@Composable
fun BusinessCard(name: String, email: String, ph_no: String, modifier: Modifier = Modifier) {
    val image = painterResource(com.example.greetingcard.R.drawable.android_logo)
    Column () {
        Image(
            painter = image,
            contentDescription = null,
        )
        Text(
            text = name,
        )
        Text(
            text = email,
        )
        Text(
            text = ph_no,
        )
    }
}

@Composable
fun GreetingText(message: String, from: String, modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .padding(8.dp)
            .fillMaxSize()
    ) {
        Text(
            text = message,
//            modifier = modifier.padding(25.dp),
//            fontSize = 36.sp,
//            lineHeight = 40.sp
        )
        Text(
            text = from
        )
    }
}

@Composable
fun GreetingImage(message: String, from: String, modifier: Modifier = Modifier) {
    val image = painterResource(com.example.greetingcard.R.drawable.androidparty)
    Box(

        modifier = modifier
    ) {
        Image(
            painter = image,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            alpha = 0.5f
        )
        GreetingText(
            message = "msg-1",
            from = "msg-2",
        )
    }
}

@Preview(
    showBackground = true, showSystemUi = true, name = "image-preview"
)
@Composable
fun GreetingImagePreview() {
    GreetingImage(
        message = "msg-1",
        from = "msg-2",

        )
}


@Preview(
    showBackground = true, showSystemUi = true, name = "hehe"
)
@Composable
fun GreetingPreview() {
    GreetingCardTheme {
        GreetingText(" test1: Tejesh", from = "test2")
    }
}

@Preview(
    showBackground = true, showSystemUi = true, name = "hehe"
)
@Composable
fun BusinessCardPreview() {
    GreetingCardTheme() {
        BusinessCard(" test1: Tejesh", email = "test2", ph_no = "90900")
    }
}
