package com.example.calculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.calculator.ui.theme.CalculatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculatorTheme {
                BanglaTeachingScreen()

            }
        }
    }
}

fun myFunction(x: Int,y: Int) = x+y



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BanglaTeachingScreen() {
      var num1 by remember{mutableStateOf("")}
    var num2 by remember{mutableStateOf("")}
    var result by remember{mutableStateOf(0)}

    Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Teaching",
                modifier = Modifier,
                Color(0xFFE70707),
                style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(20.dp))
        OutlinedTextField(
            value = num1
            , onValueChange = { num1 = it}
            , label = {Text(text = "x")}
            ,keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            ,modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(10.dp))
        OutlinedTextField(
            value = num2
            ,onValueChange = {num2 = it}
            ,label = {Text(text = "y")}
            , keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            , modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(10.dp))
        Button(
            onClick = {
                val x = num1.toIntOrNull() ?: 0
                val  y = num2.toIntOrNull() ?: 0
                result = myFunction(x,y)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Calculete")
        }
        Spacer(modifier = Modifier.height(20.dp))
        Card(
            modifier = Modifier
                .fillMaxWidth()
            , colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Text(text = "Result : $result"
                , modifier = Modifier
                    .padding(16.dp)
            , style = MaterialTheme.typography.headlineLarge)
        }

    }
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CalculatorTheme {
        BanglaTeachingScreen()

    }
}