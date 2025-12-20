package app.myothukha.composelearning

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.safeGestures
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.myothukha.composelearning.ui.theme.ComposeLearningTheme
import org.w3c.dom.Text

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeLearningTheme {
                Scaffold(modifier = Modifier.fillMaxSize(),
//                    contentWindowInsets = WindowInsets.safeGestures,
                    contentWindowInsets = WindowInsets.safeDrawing,
                    topBar = {
                        TopAppBar(
                            title ={ Text("Names List",
                            )}
                        )}

                ) { innerPadding ->
                    NameList(
                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun NameList(name: String, modifier: Modifier = Modifier) {
    var name by remember {
        mutableStateOf("")
    }

    var names by remember {
        mutableStateOf(listOf<String>())
    }

    fun onAdd(){
        if (name.isEmpty()){
            return;
        }
        names += name.trim()
        name = ""
    }

    Column(
        modifier = modifier
            .padding(15.dp)
            .fillMaxSize()
    ) {

        // MARK: Input and Main Button
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { text ->
                    name = text
                },

                modifier = Modifier.weight(1f)
            )


            Spacer(
                modifier = Modifier.width(20.dp)
            )

            Button(onClick = {onAdd()}) {
                Text("Add")
            }
        }

        // MARK: Name List
        LazyColumn(
        ) {
            items(names){
                currentName ->
                NameListItem(currentName)
            }
        }
    }

}


@Composable
fun NameListItem(name: String){
    Text(name,
        fontSize = 13.sp,
        fontWeight = FontWeight.W500,
        modifier = Modifier
            .fillMaxWidth()
            .padding(5.dp)
            .clip(RoundedCornerShape(50.dp))
            .background(MaterialTheme.colorScheme.primaryContainer)
            .padding(horizontal = 60.dp)
            .padding(vertical = 25.dp)
    )
}



@Preview(showBackground = true)
@Composable
fun NameListPreview() {
    ComposeLearningTheme {
//        NameList("Android")
        Column {
            NameListItem("Sam")
            NameListItem("Sam")
        }
    }
}