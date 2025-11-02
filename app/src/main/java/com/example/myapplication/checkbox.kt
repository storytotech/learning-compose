package com.example.myapplication

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun ToggleCheckBox(check : Boolean,onCheckChange: (Boolean) -> Unit) {

Row (horizontalArrangement = Arrangement.Center,
    modifier = Modifier.fillMaxSize(), // Row ko full screen do
    verticalAlignment = Alignment.CenterVertically)
{  androidx.compose.material3.Checkbox(
    checked = check,
    onCheckedChange = { newValue ->
        onCheckChange(newValue) }
)
}  }

