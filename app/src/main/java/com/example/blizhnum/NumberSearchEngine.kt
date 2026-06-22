package com.example.blizhnum

class NumberSearchEngine {
    private val numbers: IntArray

    init {
        numbers = generateRandomArray()
    }

    fun findNearestNumber(target: Int): Pair<Int, Int> {
        var nearestNumber = numbers[0]
        var minDistance = kotlin.math.abs(numbers[0] - target)

        for (i in 1 until numbers.size) {
            val distance = kotlin.math.abs(numbers[i] - target)
            if (distance < minDistance) {
                minDistance = distance
                nearestNumber = numbers[i]
            }
        }

        return Pair(nearestNumber, minDistance)
    }

    private fun generateRandomArray(): IntArray {
        val array = IntArray(Constants.ARRAY_SIZE)
        for (i in array.indices) {
            array[i] = (Constants.MIN_RANDOM_VALUE..Constants.MAX_RANDOM_VALUE).random()
        }
        return array
    }
}