package com.yap.algorithms.twosum

/**
 *
 * @created 31/1/26
 */
class TwoSum {
    fun twoSum(nums: IntArray, target: Int): IntArray {
        val numMap = HashMap<Int, Int>()
        for (i in nums.indices) {
            val num = nums[i]
            val candidate = target - num
            if (candidate in numMap) {
                return intArrayOf(numMap.getValue(candidate), i)
            }
            numMap[num] = i
        }
        throw IllegalArgumentException("No two sum solution")
    }
}

fun main(args: Array<String>) {
    val ts = TwoSum()

    val testCases = listOf(
        Triple(intArrayOf(2, 7, 11, 15), 9, "[0, 1]"),
        Triple(intArrayOf(3, 2, 4), 6, "[1, 2]"),
        Triple(intArrayOf(3, 3), 6, "[0, 1]")
    )

    testCases.forEachIndexed { index, (input, target, expected) ->
        val result = ts.twoSum(input, target)
        val passed = result.contentToString() == expected
        println("Test ${index + 1}: ${if (passed) "✓ PASS" else "✗ FAIL"}")
        println("  Input: ${input.contentToString()}, Target: $target")
        println("  Expected: $expected | Got: ${result.contentToString()}")
        println()
    }
}