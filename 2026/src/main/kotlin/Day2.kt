package zeljko.com

import readInputString

fun main() {
    val input = readInputString(false, 2026, 2)
    val result1 = findDistance(input)
    println(result1)
    val result2 = findFurthestDistance(input)
    println(result2)
}

fun findFurthestDistance(input: String): Int {
    val priority: Map<String, Int> = mapOf(
        "r" to 0,
        "v" to 1,
        "b" to 2,
        "g" to 3,
        "y" to 4,
        "o" to 5
    )

    val instructions = input.split("")
        .filter { it.isNotBlank() }
        .sortedBy { priority[it] }
        .joinToString("")

    return findDistance(instructions)
}

fun findDistance(input: String): Int {
    val pattern: Map<String, Int> = mapOf(
        "r" to 0,
        "o" to 1,
        "y" to 2,
        "g" to 3,
        "b" to 4,
        "v" to 5
    )

    val instructions = input.split("").filter { it.isNotBlank() }
    var start = 0
    var distance = 0

    for (instruction in instructions) {
        val pattern = pattern[instruction]

        if (start >= pattern!!) {
            distance += 6 - start
            distance += pattern
            start = pattern
        } else {
            distance += pattern - start
            start = pattern
        }
    }

    return distance
}
