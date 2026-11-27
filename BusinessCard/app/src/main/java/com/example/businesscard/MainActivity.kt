package com.example.businesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.businesscard.ui.theme.BusinessCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    BusinessCard(
                        name = "Tejesh",
                        email = "hello.tej.sh@gmail.com",
                        phone = "666",
                        designation = "android_developer",
                        tag = "tej-sh"
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!", modifier = modifier
    )
}

@Composable
fun BusinessCard(
    name: String,
    email: String,
    phone: String,
    designation: String,
    tag: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        UserCard(
            name = name,
            designation = designation,
            modifier = Modifier.align(Alignment.Center)
        )


        UserDetails(
            email = email,
            phone = phone,
            tag = tag,
            modifier= Modifier.align(Alignment.BottomCenter)
        )

    }
}

@Composable
fun UserCard(
    name: String,
    designation: String,
    modifier: Modifier = Modifier
) {
    val image = painterResource(com.example.businesscard.R.drawable.android_logo)
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = image,
            contentDescription = null,
            modifier = Modifier.size(120.dp)

        )
        Text(
            text = name,
            fontSize = 24.sp
        )
        Text(text = designation)
    }
}


@Composable
fun UserDetails(email: String, phone: String, tag: String, modifier: Modifier = Modifier) {
    Column(
        modifier=modifier,
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row() {
            Icon(
                painter = painterResource(com.example.businesscard.R.drawable.email),
                contentDescription = null
            )
            Spacer(Modifier.width(10.dp))
            Text(text = email)
        }
        Row() {
            Icon(
                painter = painterResource(com.example.businesscard.R.drawable.phone),
                contentDescription = null
            )
            Spacer(Modifier.width(10.dp))
            Text(text = phone)
        }

        Row() {
            Icon(
                painter = painterResource(com.example.businesscard.R.drawable.tag),
                contentDescription = null
            )
            Spacer(Modifier.width(10.dp))
            Text(
                text = tag,
            )
        }
    }
}

@Preview(
    showBackground = true, showSystemUi = true
)
@Composable
fun BusinessCardPreview() {
    BusinessCardTheme {
        BusinessCard(
            name = "Tejesh",
            email = "hello.tej.sh@gmail.com",
            phone = "666",
            designation = "android_developer",
            tag = "tej-sh"
        )
    }
}