import kotlinx.coroutines.*
import kotlin.system.measureTimeMillis

fun inputProduct(index: Int): Product? {
    print("Название: ")
    val name = readln()
    if (name.isBlank()) {
        println("Ошибка: название не может быть пустым!")
        return null
    }

    print("Цена (руб.): ")
    val priceInput = readln()
    val price = priceInput.toDoubleOrNull()
    if (price == null || price <= 0) {
        println("Ошибка: цена должна быть положительным числом!")
        return null
    }

    print("Единицы измерения: ")
    val unit = readln()
    if (unit.isBlank()) {
        println("Ошибка: единицы измерения не могут быть пустыми!")
        return null
    }

    print("Вид товара: ")
    val type = readln()
    if (type.isBlank()) {
        println("Ошибка: вид товара не может быть пустым!")
        return null
    }

    print("Количество: ")
    val quantityInput = readln()
    val quantity = quantityInput.toIntOrNull()
    if (quantity == null || quantity <= 0) {
        println("Ошибка: количество должно быть положительным целым числом!")
        return null
    }
    print("Скидка % (0 если нет): ")
    val discountInput = readln()
    val discount = discountInput.toDoubleOrNull()
    if (discount == null || discount < 0 || discount > 100) {
        println("Ошибка: скидка должна быть от 0 до 100!")
        return null
    }

    return Product(name, price, unit, type, quantity, discount)
}


suspend fun main(launch: Any?.() -> Unit) {
    val products = arrayOfNulls<Product>(3)

    for (i in 0..<3) {
        val product = inputProduct(i + 1)
        if (product != null) {
            products[i] = product
            println("Товар №${i + 1} успешно добавлен")
        } else {
            println("Товар №${i + 1} не добавлен")

        }
    }

    for ((index, product) in products.withIndex()) {
        if (product != null) {
            println("${index + 1}. ${product.getFullInfo()}")
            println("   Категория: ${product.getCategory()}")
            println("   Общая стоимость: ${"%.2f".format(product.calculateTotalPrice())} руб.")
        }
    }

    print("\nВведите количество запусков для корутин (n): ")
    val n = readln().toInt()
    if (n <= 0) {
        println("Ошибка: n должно быть положительным целым числом!")
    }

    for (product in products) {
        product?.calculateDelay()
    }

    val executionTime = measureTimeMillis {
        val jobs = mutableListOf<Job>()

        for (product in products) {
            if (product != null)
                for (counter in 1..n) {
                    val job = launch {
                        product.calculateDelay()
                    }
                    jobs.add(job)
                }
        }
        for (job in jobs) {
            job.join()
        }
    }


}

private fun MutableList<Job>.add(element: Any) {}



