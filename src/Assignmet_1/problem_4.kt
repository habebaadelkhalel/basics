package Assignmet_1


fun main() {
    val numbers = intArrayOf(1, 4, 2, 5, -1, 8)
    println("the sum of event is ${calculateEven(numbers)}")
}

fun calculateEven(numbers: IntArray): Int {
    var sum = 0
    for (number in numbers) if (number % 2 == 0) sum += number
    return sum
}