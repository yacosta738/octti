package com.yap.algorithms.minimaxsum

import kotlin.collections.*
import kotlin.io.*
import kotlin.text.*

/*
 * Complete the 'miniMaxSum' function below.
 *
 * The function accepts INTEGER_ARRAY arr as parameter.
 */

fun miniMaxSum(arr: Array<Int>): Unit {
    var answer: Pair<Int, Int> = Pair(Int.MAX_VALUE, 0) // left min, right max

    for (i in arr.indices){
        val newArr = arr.filterIndexed { index, _ -> index != i }.toTypedArray()
        val sum =  newArr.sum()
        if (answer.first > sum){
            answer = answer.copy(first = sum)
        }
        if (answer.second < sum){
            answer = answer.copy(second = sum)
        }
    }
    println("${answer.first} ${answer.second}")
}

fun main(args: Array<String>) {
    val testCases = arrayOf(
        "1 3 5 7 9",
        "1 2 3 4 5",
        "7 69 2 221 8974"
    )

    val useStdin = System.getenv("CMD")?.equals("true", ignoreCase = true) ?: false

    if (useStdin) {
        val arr = readLine()!!.trimEnd().split(" ").map{ it.toInt() }.toTypedArray()
        miniMaxSum(arr)
    } else {
        testCases.forEach { testCase ->
            val arr = testCase.trimEnd().split(" ").map{ it.toInt() }.toTypedArray()
            println("Input: $testCase")
            miniMaxSum(arr)
            println("---")
        }
    }
}