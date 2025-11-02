package com.example.myapplication

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.material3.Surface
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp

@Composable
fun CounterApp() {

    var count by remember { mutableStateOf(0) }
    var isPressedInc by remember { mutableStateOf(false) }
    var isPressedDec by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    Column(
        modifier = Modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Item 1")
        Text("Item 2")
        Text("Item 3")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Count: $count",
            modifier = Modifier.padding(bottom = 24.dp),
            fontSize = 32.sp,
            textAlign = TextAlign.Center
        )

        // ---- Increment Button ----
        Surface(
            modifier = Modifier
                .padding(8.dp)
                .pointerInput(Unit) {
                    detectTapGestures(
                        onPress = {
                            isPressedInc = true
                            scope.launch {
                                while (isPressedInc) {
                                    count++
                                    delay(100)
                                }
                            }
                            tryAwaitRelease()
                            isPressedInc = false
                        }
                    )
                }
                .background(Color.Green)
                .padding(vertical = 12.dp, horizontal = 24.dp)
        ) {
            Text(
                text = "Hold to Increment ++",
                color = Color.White,
                fontSize = 18.sp
            )
        }

        // ---- Decrement Button ----
        Surface(
            modifier = Modifier
                .padding(8.dp)
                .pointerInput(Unit) {
                    detectTapGestures(
                        onPress = {
                            isPressedDec = true
                            scope.launch {
                                while (isPressedDec) {
                                    if (count > 0) count--
                                    delay(100)
                                }
                            }
                            tryAwaitRelease()
                            isPressedDec = false
                        }
                    )
                }
                .background(Color.Red)
                .padding(vertical = 12.dp, horizontal = 24.dp)
        ) {
            Text(
                text = "Hold to Decrement --",
                color = Color.White,
                fontSize = 18.sp
            )
        }

        // ---- Reset Button ----
        Surface(
            modifier = Modifier
                .padding(8.dp)
                .pointerInput(Unit) {
                    detectTapGestures(
                        onTap = { count = 0 }
                    )
                }
                .background(Color.Gray)
                .padding(vertical = 12.dp, horizontal = 24.dp)
        ) {
            Text(
                text = "Reset",
                color = Color.White,
                fontSize = 18.sp
            )
        }
    }
}
