package app.myothukha.composelearning

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import app.myothukha.composelearning.ui.theme.ComposeLearningTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeLearningTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        val color = remember {
                            mutableStateOf(Color.Yellow)
                        }

                        Box(modifier =
                            Modifier
                                .background(color.value)
                                .fillMaxSize()
                                .weight(1f)

                        )
                        ColorBox(
                            modifier = Modifier
                                .weight(1f)
                        ){
                                updatedColor ->
                            color.value = updatedColor

                        }

                    }
                }
            }
        }
    }
}

@Composable
fun ColorBox(modifier: Modifier = Modifier,
             onTap: (Color) -> Unit
){

    Box(
        modifier = modifier
            .background(
                Color.Cyan
            )
            .fillMaxSize()
            .clickable{
                onTap(
                    Color(
                        Random.nextFloat(),
                        Random.nextFloat(),
                        Random.nextFloat(),
                        1f
                    )

                )
            }
    ) { }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ComposeLearningTheme {
//        Greeting("Android")
        Column() {
            Box(modifier =
                Modifier
                    .fillMaxSize()
                    .background(Color.Green)
                    .weight(1f)
            )

            ColorBox(
                modifier = Modifier
                    .weight(1f)
            ){

            }

        }
    }
}