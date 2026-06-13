package com.idgs903.idgs903compose.ComponentsDesign

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.idgs903.idgs903compose.ui.theme.IDGS903ComposeTheme

@Composable
fun MyRow(modifier: Modifier){
    Column(modifier = Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {
        Row() {
            Text("Hola Papu",modifier =
                Modifier.background(Color.Yellow)
                    .padding(10.dp))
            Text("Holiwis Papu")
            Text("Wenas Papu")
        }
        Text("Otro Texto")
    }
}

@Preview
@Composable
fun Saludo2(){
    IDGS903ComposeTheme {
        MyRow(Modifier.fillMaxSize())
    }
}