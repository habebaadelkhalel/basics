package Assignmet_1


fun main() {

    val numbers = intArrayOf(8, 0, 1, 5)
    containsValue(numbers, 1)
}

fun containsValue(numbers: IntArray, num: Int) {
    for (number in numbers) {
        if (number == num) {
            println("Yes")
            return
        }
    }
    println("No")
}