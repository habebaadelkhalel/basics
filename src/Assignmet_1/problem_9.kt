package Assignmet_1

fun main() {
    val numbers = intArrayOf(1, 2, 3, 1, 3, 6)
    countGeneral(numbers)
}

fun countGeneral(numbers: IntArray) {
    val frequency = mutableMapOf<Int, Int>()

    for (number in numbers) {
        frequency[number] = (frequency[number] ?: 0) + 1
    }

    for ((number, count) in frequency) {
        println("$number -> $count")
    }
}