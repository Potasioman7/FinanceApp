import androidx.compose.ui.graphics.Color

data class User(
    val name: String,
    val balance: Double
)

data class SummaryCard(
    val title: String,
    val amount: String,
    val subtitle: String? = null,
    val color: Color
)

data class Transaction(
    val name: String,
    val category: String,
    val amount: Double,
    val time: String,
    val icon: Int // Usaremos IDs de recursos locales
)