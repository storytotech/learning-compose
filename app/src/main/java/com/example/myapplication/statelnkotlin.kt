package com.example.myapplication

import android.R.attr.value
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
@Composable
fun CounterAppAdd(modifier: Modifier = Modifier) {
    var count by rememberSaveable { mutableStateOf(0) }

    Column {
        Text("$count")
        Button(onClick = {count = count +1}) {Text("increment ++") }
        Button(onClick = {if(count > 0){
            count = count -1
        } }) {Text("decrement -- ") }
    }
}

