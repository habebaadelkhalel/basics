package Assignmet_1

fun main() {
    val scores = getStudentScores()
    val bestScore = getBestScore(scores)
    assignGrades(scores, bestScore)
}

fun getStudentScores(): MutableList<Int> {
    println("How many scores you want to enter ?")
    val numbers = readln().toInt()

    val scores = mutableListOf<Int>()
    for (i in 1..numbers) {
        val score = readln().toInt()
        scores.add(score)
    }
    return scores

}

fun getBestScore(scores: MutableList<Int>): Int {
    var bestScore = scores[0]
    for (score in scores) if (score > bestScore) bestScore = score
    return bestScore
}

fun assignGrades(scores: MutableList<Int>, bestScore: Int) {
    for ((index, score) in scores.withIndex()) {
        if (score >= bestScore - 10) {
            println("Student ${index + 1} score is $score and grade is A")
        } else if (score >= bestScore - 20) {
            println("Student ${index + 1} score is $score and grade is B")
        } else if (score >= bestScore - 30) {
            println("Student ${index + 1} score is $score and grade is C")
        } else if (score >= bestScore - 40) {
            println("Student ${index + 1} score is $score and grade is D")
        } else {
            println("Student ${index + 1} score is $score and grade is F")
        }
    }
}