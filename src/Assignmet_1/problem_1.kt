package Assignmet_1


fun main() {

    val numbers = listOf<Int>(8, 0, 1, 5)
    println("Min is ${gitMin(numbers)}")
}

fun gitMin(numbers: List<Int>): Int {
    var min = numbers[0]

    for (number in numbers) if (number < min) min = number
    return min
}