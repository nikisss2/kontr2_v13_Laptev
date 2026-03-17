import kotlinx.coroutines.*

class Product(
    override val name: String,
    override val price: Double,
    override val unit: String,
    override val type: String,
    override val quantity: Int,
    val discount: Double = 0.0
) : BaseProduct() {

    fun calculateDelay() {
        println("Товар '$name': расчет")
        Thread.sleep(1000)
        val total = calculateTotalPrice()
        val withDiscount = total * (1 - discount / 100)
        println("Товар '$name': итоговая сумма = ${"%.2f".format(total)} руб.")
        println("Со скидкой ${discount}% = ${"%.2f".format(withDiscount)} руб.")
    }

    suspend fun calculate(id: Int) {
        println("#$id для товара '$name' запущена")
        delay(500)

        val total = calculateTotalPrice()
        println("#$id для товара '$name': сумма = ${"%.2f".format(total)} руб.")
    }

    fun discount(newDiscount: Double): Product {
        return Product(name, price, unit, type, quantity, newDiscount)
    }

    override fun getFullInfo(): String {
        val base = super.getFullInfo()
        return if (discount > 0) {
            "$base, скидка: $discount%"
        } else {
            base
        }
    }
}