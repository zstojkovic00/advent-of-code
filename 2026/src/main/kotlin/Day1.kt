package zeljko.com

import readInputLines

enum class Direction { MOST, LEAST }

fun main() {
    val lines = readInputLines(false, 2026, 1)

    val result1 = findThreeMostCommonIds(lines)
    println(result1)

    val result2 = findThreeLeastCommonIds(lines)
    println(result2)
}

fun findThreeMostCommonIds(lines: List<String>): Int =
    findTopThreeByDirection(lines, Direction.MOST)

fun findThreeLeastCommonIds(lines: List<String>): Int =
    findTopThreeByDirection(lines, Direction.LEAST)

fun findTopThreeByDirection(lines: List<String>, direction: Direction): Int {
    val ids = lines.map { it.toInt() }

    val countById = ids.groupBy { it }
        .map { it.key to it.value.size }
        .toMap()

    val sorted = when (direction) {
        Direction.MOST -> countById.entries.sortedByDescending { it.value }
        Direction.LEAST -> countById.entries.sortedBy { it.value }
    }

    val (x, y, z) = sorted.take(3)
    return x.key * y.key * z.key
}