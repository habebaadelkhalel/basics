package Assignmet_1


fun main() {
    val numbers = intArrayOf(8, 5, 1, 3)
    val avg = getAverage(numbers)
    analyzeScores(numbers, avg)
}

fun getAverage(numbers: IntArray): Double {
    var sum: Double = 0.0
    for (number in numbers) sum += number
    return sum / numbers.size
}

fun analyzeScores(numbers: IntArray, average: Double) {
    var aboveAvg = 0
    var belowAvg = 0
    var equalAvg = 0

    for (score in numbers) {
        when {
            score > average -> aboveAvg++
            score > average -> belowAvg++
            else -> equalAvg++
        }
    }
    println("Above average: $aboveAvg")
    println("Below average: $belowAvg")
    println("Equal average: $equalAvg")
}