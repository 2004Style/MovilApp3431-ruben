package com.upn.movilapp3431

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import com.upn.movilapp3431.entities.Transaction
import com.upn.movilapp3431.ui.theme.MovilApp3431Theme

class ListaTransactionActivity: ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val transactions = listOf(
            Transaction("Pago de electricidad", "2025-08-01", 120.50, "Gasto"),
            Transaction("Sueldo mensual", "2025-08-05", 2500.00, "Ingreso"),
            Transaction("Compra supermercado", "2025-08-10", 340.75, "Gasto"),
            Transaction("Venta de laptop", "2025-08-15", 1500.00, "Ingreso"),
            Transaction("Pago de internet", "2025-08-20", 90.00, "Gasto")
        )

        setContent {
            MovilApp3431Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LazyColumn(modifier = Modifier.padding(innerPadding)) {
                        items(transactions.size) { index ->
                            val transaction = transactions[index]
                            Card (
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(8.dp)
                                    .clickable {
                                    println("Clicked on: ${transaction.descripcion}")
                                },
                                colors = CardDefaults.cardColors(
                                    containerColor = Color(0xFFF5F5F5)
                                ),
                                elevation = CardDefaults.cardElevation(4.dp)


                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(8.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = transaction.descripcion,
                                        style = MaterialTheme.typography.bodyLarge
                                    )

                                    val colorMonto = if (transaction.tipo == "Ingreso") Color.Blue else Color.Red

                                    Text(
                                        text = "$${transaction.monto}",
                                        color = colorMonto,
                                        style = MaterialTheme.typography.bodyLarge,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                Text(
                                    modifier = Modifier.padding(start = 8.dp, bottom = 8.dp),
                                    text = transaction.fecha,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.Gray
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
