fun main() {
    println("Приложение, с помощью которого пользователь, введя два числа и символ операции, узнает результат.")
    println("Введите выражение в формате: ЧИСЛО1 ЧИСЛО2 ОПЕРАЦИЯ")
    println("Доступные операции: + - * /")
    val input = readln() ?: ""
    val parts = input.split(" ")
    if (parts.size != 3){
        println("Ошибка: неверный формат ввода!")
        println("Пример: 10 5 +")
        return
    }
    val num1 = parts[0].toDoubleOrNull()
    val num2 = parts[1].toDoubleOrNull()
    val operation = parts[2]
    if (num1 == null || num2 == null){
        println("Ошибка: введите корректные числа!")
        return
    }
    val result = when (operation){
        "+" -> num1 + num2
        "-" -> num1 - num2
        "*" -> num1 * num2
        "/" -> {
            if (num2 == 0.0){
                println("Ошибка: деление на ноль!")
                return
            }
            num1 / num2
        }
        else -> {
            println("Ошибка: неизвестная операция '$operation'")
            println("Доступные операции: + - * /")
            return
        }
    }
    println("Результат: $result")
}