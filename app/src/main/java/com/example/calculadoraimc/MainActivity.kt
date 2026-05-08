package com.example.calculadoraimc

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
import com.example.calculadoraimc.ui.theme.CalculadoraIMCTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.background
import androidx.compose.runtime.*
import androidx.compose.material3.TextField
import androidx.compose.material3.Button
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculadoraIMCTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CalculatorIMC()
                }
            }
        }
    }
}

@Composable
fun CalculatorIMC(){

    var peso by remember { mutableStateOf("") }
    var altura by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }
    var classificacao by remember { mutableStateOf("") }

    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(Color.LightGray)
            .padding(16.dp)
    ){
        Text(text = "Calculadora de IMC")

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = peso,
            onValueChange = { peso = it },
            label = { Text("Peso (kg)") }
        )

        TextField(
            value = altura,
            onValueChange = { altura = it },
            label = { Text("Altura (m)") }
        )

        Button(
            onClick = {

                val pesoFloat = peso.toFloatOrNull()
                val alturaFloat = altura.toFloatOrNull()

                if(pesoFloat != null && alturaFloat != null){
                    val imc = pesoFloat / (alturaFloat * alturaFloat)

                    resultado = "IMC : $imc"

                    classificacao = when {
                        imc < 17 -> "Muito abaixo do peso"
                        imc >= 17 && imc <= 19.49 -> "Abaixo do peso"
                        imc >= 18.5 && imc <= 24.99 -> "Peso normal"
                        imc >= 25 && imc <= 29.99  -> "Acima do peso"
                        imc >= 30 && imc <= 34.99 -> "Obesidade I"
                        imc >= 35 && imc <= 39.99 -> "Obesidade II (severa)"

                        else -> "Obesidade III (mórbida)"

                    }
                } else {
                    resultado = "Digite valores válidos"
                    classificacao = ""
                }
            }
        ){
            Text("Calcular")
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ){
            Text(text = resultado)
            Text(text = classificacao)
        }
    }
}
