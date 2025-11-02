package com.example.myapplication

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun Greet(name : String){
    Text("hello $name")
}

@Composable
fun ProfileCard(name:String,age : Int,color : Color){
    Text("name : hai yahah per $name age hai yahhan per $age ${color.toString()}")
}