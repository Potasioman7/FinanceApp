package com.example.financeapp



import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
//noinspection UsingMaterialAndMaterial3Libraries
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Aquí puedes envolverlo en tu tema si ya lo tienes creado
            Surface(color = MaterialTheme.colorScheme.background) {
                FinanceHomeScreen()
            }
        }
    }
}

data class Transaction(
    val name: String,
    val category: String,
    val amount: Double,
    val time: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector // Cambia Int por esto
)
@Composable
fun SummarySmallCard(
    title: String,
    amount: String,
    bgColor: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = bgColor)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = title, color = Color.Gray, style = MaterialTheme.typography.bodyMedium)
            Text(text = amount, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
        }
    }
}
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun FinanceHomeScreen() {
    // Datos de ejemplo
    val transactions = listOf(
        Transaction("Supermarket", "Groceries", 45.99, "10:30 AM", Icons.Default.ShoppingCart),
        Transaction("Gas Station", "Fuel", -30.5, "12:15 PM", Icons.Default.ShoppingCart),
        Transaction("Coffee Shop", "Food & Drinks", 5.75, "8:00 AM", Icons.Default.ShoppingCart),
        Transaction("Electronics Store", "Electronics", 120.0, "3:45 PM", Icons.Default.ShoppingCart),
        Transaction("Bookstore", "Books", 25.99, "2:00 PM", Icons.Default.ShoppingCart),
        Transaction("Restaurant", "Dining", 60.0, "7:30 PM", Icons.Default.ShoppingCart)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp)
    ) {
        // --- Header ---
        HeaderSection(userName = "Juan")

        Spacer(modifier = Modifier.height(24.dp))

        // --- Summary Section ---
        SummarySection()

        Spacer(modifier = Modifier.height(24.dp))

        // --- Transactions List ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Transactions", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(text = "See All", color = Color.Gray, style = MaterialTheme.typography.bodyMedium)
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(transactions) { transaction ->
                TransactionItem(transaction)
            }
        }
    }
}

@Composable
fun HeaderSection(userName: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            // Placeholder para el avatar
            Box(
                modifier = Modifier
                    .size(45.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFF5F5F5)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Person, contentDescription = null)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(text = "Hola $userName", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Text(text = "Bienvenido", color = Color.Gray, fontSize = 14.sp)
            }
        }
        Icon(Icons.Default.Menu, contentDescription = "Menu", modifier = Modifier.size(28.dp))
    }
}

@Composable
fun SummarySection() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // --- Tarjeta Grande Izquierda (Actividad) ---
        Card(
            modifier = Modifier.weight(1f).fillMaxHeight(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9))
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(Icons.Default.Face, contentDescription = null, modifier = Modifier.size(32.dp))
                Text("Actividad", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                Text("de la Semana", color = Color.Gray, style = MaterialTheme.typography.bodySmall)
            }
        }

        // --- Columna Derecha (Ventas y Ganancias) ---
        Column(
            modifier = Modifier.weight(1f).fillMaxHeight(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Tarjeta de Ventas (Crema)
            SummarySmallCard(
                title = "Ventas",
                amount = "$280.99",
                bgColor = Color(0xFFFBE9E7),
                modifier = Modifier.weight(1f)
            )

            // Tarjeta de Ganancias (Morada) - ESTA ES LA QUE FALTA
            SummarySmallCard(
                title = "Ganancias",
                amount = "$280.99",
                bgColor = Color(0xFFEDE7F6),
                modifier = Modifier.weight(1f)
            )
        }
    }
}
@Composable
fun TransactionItem(transaction: Transaction) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Ícono de categoría
        Box(
            modifier = Modifier
                .size(50.dp)
                .clip(CircleShape)
                .background(Color.Black),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.ShoppingCart, // Simplificado, puedes usar Coil aquí
                contentDescription = null,
                tint = Color.White
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        // Nombre y Categoría
        Column(modifier = Modifier.weight(1f)) {
            Text(text = transaction.name, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
            Text(text = transaction.category, color = Color.Gray, fontSize = 12.sp)
        }

        // Monto y Hora
        Column(horizontalAlignment = Alignment.End) {
            val amountPrefix = if (transaction.amount < 0) "-$" else "$"
            val displayAmount = if (transaction.amount < 0) transaction.amount * -1 else transaction.amount

            Text(
                text = "$amountPrefix$displayAmount",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Text(text = transaction.time, color = Color.Gray, fontSize = 12.sp)
        }
    }
}