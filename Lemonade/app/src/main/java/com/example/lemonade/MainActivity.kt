package com.example.lemonade

import android.R.attr.onClick
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.graphics.component1
import com.example.lemonade.ui.theme.LemonadeTheme
import androidx.compose.runtime.getValue

import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeTheme {
                //
                }
            }
        }
    }



@Composable
fun lemondeApp(modifier: Modifier= Modifier){
    var result by remember{ mutableStateOf(1) }
    var squeezesLeft by remember { mutableStateOf(0) }
    val (imageResource, textResource) = when(result){
        1-> R.drawable.lemon_tree to R.string.lemonade_1
        2->R.drawable.lemon_squeeze to R.string.lemonade_2
        3->R.drawable.lemon_drink to R.string.lemonade_3
        else->R.drawable.lemon_restart to R.string.lemonade_4
    }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Button(onClick={
            when(result){
                1 -> {
                    squeezesLeft = (1..4).random()
                    result = 2
                }
                2->{
                    squeezesLeft--
                    if (squeezesLeft<=0){
                        result =3
                    }
                }
                3->{
                    result = 4
                }
                else -> result = 1
            }
        },
                shape = RoundedCornerShape(32.dp),
        ){
            Image(
                painter = painterResource(imageResource),
                contentDescription = imageResource.toString()
            )
        }
        Spacer(Modifier.height(16.dp))
        Text(
            text= stringResource(textResource),
            fontSize = 18.sp
        )
    }
}

@Preview(
    showSystemUi = true
)
@Composable
fun lemonadeAppPreview(){
    lemondeApp(
        modifier = Modifier.fillMaxSize().wrapContentSize(Alignment.Center)
    )
}