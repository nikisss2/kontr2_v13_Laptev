abstract class BaseProduct: ProductInterface {
    abstract val name: String
    abstract val price: Double
    abstract val unit: String
    abstract val type: String
    abstract val quantity: Int

    override fun getFullInfo(): String {
        return "$name ($type) - $price руб./$unit, количество: $quantity, категория: $type"
    }

    override fun calculateTotalPrice(): Double {
        return price * quantity
    }

    override fun getCategory(): String {
        return when (type.lowercase()) {
            "еда", "продукты", "напитки" -> "Продовольственные"
            "техника", "электроника" -> "Бытовая техника"
            "одежда", "обувь" -> "Вещи"
            else -> "Прочие товары"
        }
    }

    fun getShortInfo(): String {
        return "$name - ${price}руб./$unit ($quantity шт.)"
    }
}