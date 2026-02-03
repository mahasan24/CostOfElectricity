package com.example.costofelectricity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import com.example.costofelectricity.ui.theme.CostOfElectricityTheme
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CostOfElectricityTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ElectricityCostCalculator(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ElectricityCostCalculator(modifier: Modifier = Modifier) {
    var consumption by remember { mutableStateOf("") }
    var pricePerKwh by remember { mutableFloatStateOf(0.25f) }
    var isReducedVat by remember { mutableStateOf(false) }


    val payment = calculatePayment(
        consumption = consumption.toFloatOrNull() ?: 0f,
        pricePerKwh = pricePerKwh,
        isReducedVat = isReducedVat
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Cost of Electricity",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 32.dp)
        )


        OutlinedTextField(
            value = consumption,
            onValueChange = { consumption = it },
            label = { Text("Consumption (kWh)") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        )


        Text(
            text = "Price/kWh: %.2f €".format(pricePerKwh),
            fontSize = 16.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
        )


        Slider(
            value = pricePerKwh,
            onValueChange = { pricePerKwh = it },
            valueRange = 0f..0.5f,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        )


        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = isReducedVat,
                onCheckedChange = { isReducedVat = it }
            )
            Text(
                text = "Reduced VAT (10%)",
                fontSize = 16.sp,
                modifier = Modifier.padding(start = 8.dp)
            )
        }


        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.primaryContainer,
            tonalElevation = 4.dp
        ) {
            Text(
                text = "Payment: %.2f €".format(payment),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

fun calculatePayment(consumption: Float, pricePerKwh: Float, isReducedVat: Boolean): Float {
    val roundedPrice = (pricePerKwh * 100).roundToInt() / 100f

    val cost = roundedPrice * consumption

    val vatPercentage = if (isReducedVat) 10f else 24f

    val vatAmount = (vatPercentage / 100) * cost

    val payment = cost + vatAmount

    return payment
}

@Preview(showBackground = true)
@Composable
fun ElectricityCostCalculatorPreview() {
    CostOfElectricityTheme {
        ElectricityCostCalculator()
    }
}