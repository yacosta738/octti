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
    var total = 0L
    var min = Long.MAX_VALUE
    var max = Long.MIN_VALUE

    for (num in arr) {
        total += num
        if (num < min) min = num.toLong()
        if (num > max) max = num.toLong()
    }
    println("${total - max} ${total - min}")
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