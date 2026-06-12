import kotlin.math.ceil

fun main() {
    // Лимиты
    val masterCardLimitWithoutCommission: Int = 75000
    val dayLimit: Int = 150000
    val monthLimit: Int = 300000

    // Накопленные суммы (состояние)
    var totalDayAmount: Int = 0
    var totalMonthAmount: Int = 0

    fun commission(
        transferAmount: Int,
        typeCard: String,
        totalDayAmount: Int,
        totalMonthAmount: Int
    ): Int {
        val card = typeCard.lowercase()

        // Сначала проверяем лимиты
        if (totalDayAmount + transferAmount > dayLimit) {
            throw IllegalArgumentException("Превышен суточный лимит: $dayLimit")
        }
        if (totalMonthAmount + transferAmount > monthLimit) {
            throw IllegalArgumentException("Превышен месячный лимит: $monthLimit")
        }

        return when (card) {
            "мир" -> 0
            "visa" -> maxOf(ceil(transferAmount * 0.0075).toInt(), 35)
            "mastercard" -> {
                if (transferAmount <= masterCardLimitWithoutCommission) {
                    0
                }
                else (ceil (transferAmount*0.006).toInt()+20)

            }
            else -> throw IllegalArgumentException("Неизвестная карта: $typeCard")
        }
    }

    val transfers = listOf(
        Pair(15000, "Mastercard"),
        Pair(50000, "Visa"),
        Pair(20000, "Мир")
    )

    for ((amount, card) in transfers) {
        // Проверяем, влезает ли перевод в лимиты с учётом накопленного
        if (totalDayAmount + amount > dayLimit) {
            println("❌ Отклонено (суточный лимит): $amount (уже потрачено $totalDayAmount)")
            continue
        }
        if (totalMonthAmount + amount > monthLimit) {
            println("❌ Отклонено (месячный лимит): $amount (уже потрачено $totalMonthAmount)")
            continue
        }

        val comm = commission(amount, card, totalDayAmount, totalMonthAmount)
        println("✅ Перевод $amount, карта $card, комиссия $comm")

        // Обновляем накопленные суммы
        totalDayAmount += amount
        totalMonthAmount += amount
    }

    println("Итого за день: $totalDayAmount / $dayLimit")
    println("Итого за месяц: $totalMonthAmount / $monthLimit")
}
