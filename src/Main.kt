fun main() {
    println("Введите начало интервала M:")
    val M = readLine()!!.toInt()

    println("Введите конец интервала N:")
    val N = readLine()!!.toInt()

    if (M > N) {
        println("Ошибка: M должно быть меньше или равно N")
        return
    }

    val numbersWithMaxDivisors = findNumbersWithMaxDivisors(M, N)

    println("\nЧисла из интервала [$M, $N] с наибольшим количеством делителей:")
    println("Числа: ${numbersWithMaxDivisors.numbers.joinToString()}")
    println("Количество делителей: ${numbersWithMaxDivisors.maxDivisors}")
}
fun countDivisors(number: Int): Int {
    if (number == 1) return 1

    var count = 0
    val sqrtNumber = Math.sqrt(number.toDouble()).toInt()

    for (i in 1..sqrtNumber) {
        if (number % i == 0) {
            count += 2
        }
    }
    if (sqrtNumber * sqrtNumber == number) {
        count--
    }

    return count
}
fun findNumbersWithMaxDivisors(M: Int, N: Int): NumbersResult {
    var maxDivisors = 0
    val numbers = mutableListOf<Int>()

    for (num in M..N) {
        val divisorsCount = countDivisors(num)

        if (divisorsCount > maxDivisors) {
            maxDivisors = divisorsCount
            numbers.clear()
            numbers.add(num)
        } else if (divisorsCount == maxDivisors) {
            numbers.add(num)
        }
    }

    return NumbersResult(numbers, maxDivisors)
}

// Класс для хранения результата
data class NumbersResult(val numbers: List<Int>, val maxDivisors: Int)