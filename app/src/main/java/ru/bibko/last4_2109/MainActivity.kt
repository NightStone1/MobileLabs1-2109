package ru.bibko.last4_2109

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import ru.bibko.last4_2109.ui.theme.MobileLabs12109Theme
import android.util.Log //добавление логирования


class MainActivity : ComponentActivity() {
    private val TAG = "LAST4_2109" //добавленный тег

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        Log.d(TAG, "onCreate вызвана") //логирование
        setContent {
            MobileLabs12109Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        greeting = "LAST4: 2109\nВариант: 22-ФАБ-ИВ109", // измененное приветствие в соответствии с вариантом
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart вызвана") //логирование
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume вызвана") //логирование
    }
}

@Composable
fun Greeting(greeting: String, modifier: Modifier = Modifier) {
    Text(
        text = "Привет! $greeting",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MobileLabs12109Theme {
        Greeting("Android")
    }
}