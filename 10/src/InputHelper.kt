package utils

fun readString(prompt: String): String {
    while (true) {
        print(prompt)
        var input = readLine()
        if (!input.isNullOrBlank()) {
            return input
        }
        println("Ошибка! Строка не может быть пустой.")
    }
}

fun readInt(prompt: String): Int {
    while (true) {
        print(prompt)
        val input = readLine()
        try {
            val value = input?.toInt() ?: -1
            if (value > 0) {
                return  value
            }
            println("Ошибка! Введите положительное число.")
        } catch (e: NumberFormatException) {
            println("Ошибка! Введите целое число.")
        }
    }
}