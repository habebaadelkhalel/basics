package Assignmet_1


fun main() {

    val numbers = listOf<Int>(1, 9, 0, 5, 4, 2)
    getSecondSmallest(numbers)
}

fun getSecondSmallest(numbers: List<Int>): Unit {
    var smallestNumber = numbers[0];
    var secondSmallestNumber = Int.MAX_VALUE

    for (number in numbers) {
        if (number < smallestNumber) {
            secondSmallestNumber = smallestNumber
            smallestNumber = number
        }
    }
    println("The second smallest number is $secondSmallestNumber")
}