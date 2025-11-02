package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplication.ui.theme.MyApplicationTheme
import androidx.compose.ui.graphics.Color

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            var isChecked by remember { mutableStateOf(false) }
            MyApplicationTheme {
                Column {
//                    ProfileCard(
//                        name = "Hasnain",
//                        age = 23,
//                        color = Color.Green
//                    )
//                    CounterApp()
                    CounterAppAdd()
                    ToggleCheckBox(check = isChecked,  onCheckChange = { newValue ->
                        isChecked = newValue
                    })
                }
            }
        }
    }
}

