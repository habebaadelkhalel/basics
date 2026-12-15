package Assignmet_1


fun main() {
    val numbers = intArrayOf(1, 0, 3, 6, 2, 5)
    println(numbers.contentToString())
    selectionSort(numbers)
    println(numbers.contentToString())
}

fun selectionSort(numbers: IntArray) {
    for (i in 0 until numbers.size) {
        var minIndex = i

        for (j in i + 1 until numbers.size) {
            if (numbers[j] < numbers[minIndex]) {
                minIndex = j
            }
        }

        if (minIndex != i) {
            val temp = numbers[minIndex]
            numbers[minIndex] = numbers[i]
            numbers[i] = temp
        }
    }
}