package com.yap.algorithms.staircase

/*
 * Complete the 'staircase' function below.
 *
 * The function accepts INTEGER n as parameter.
 */

fun staircase(n: Int): Unit {
    val whiteSpace = " "
    val symbol = "#"
    repeat(n) { index ->
        println("${whiteSpace.repeat(n-index-1)}${symbol.repeat(index+1)}")
    }
}

fun main(args: Array<String>) {
    staircase(6)
}
