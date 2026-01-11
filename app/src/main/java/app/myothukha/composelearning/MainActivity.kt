package app.myothukha.composelearning

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import app.myothukha.composelearning.ui.theme.ComposeLearningTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            var name by remember {
                mutableStateOf("")
            }

            val snackbarState = SnackbarHostState()
            val scope = rememberCoroutineScope()

            ComposeLearningTheme {
                Scaffold(
                    snackbarHost = { SnackbarHost(snackbarState) },
                    modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting( onFinish = {
                        scope.launch {
                            snackbarState.showSnackbar("Hello, $name")
                        }
                    },
                        name = name,
                        onUpdated = { updatedName ->
                            name = updatedName
                        },
                        modifier = Modifier.padding(innerPadding)

                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(
    name: String,
    onUpdated: (String)-> Unit,
    onFinish: ()-> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
    ) {
        TextField(
            name,
            onValueChange = { updatedName ->
                onUpdated(updatedName)
            }
        )


        Button(
            onClick = onFinish
        ) {
            Text("Submit")
        }

    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ComposeLearningTheme {
        Greeting( onFinish = {
            print("Hi")
        },
            name = "Android",
            onUpdated = {
                print("Yolo")
            },
        )
    }
}