package zeljko.com

import math.Vec2
import readInputLines


fun main() {
    val grid = readInputLines(false, 2026, 3)
    print(countSquares(grid))

    require(
        countSquares(
            """
        #...#
        .....
        .....
        .....
        #...#
    """.trimIndent().lines()
        ) == 1
    )

    require(
        countSquares(
            """
        #..#
        .##.
        .##.
        #..#
    """.trimIndent().lines()
        ) == 2
    )

    require(
        countSquares(
            """
        #.#.#
        .....
        #.#.#
        .....
        #.#.#
    """.trimIndent().lines()
        ) == 5
    )

    require(
        countSquares(
            """
        #####
        #####
        #####
        #####
        #####
    """.trimIndent().lines()
        ) == 30
    )

    println(countRotatedSquares(grid) + countSquares(grid))
}

fun countRotatedSquares(grid: List<String>): Int {

    return 0
}

fun countSquares(grid: List<String>): Int {
    val trees = mutableSetOf<Vec2>()

    grid.forEachIndexed { y, line ->
        line.forEachIndexed { x, char ->
            if (char == '#') {
                trees.add(Vec2(x, y))
            }
        }
    }

    var count = 0
    for ((x, y) in trees) {
        for (d in 1 until grid.size) {
            val isSquare = Vec2(x, y + d) in trees
                    && Vec2(x + d, y) in trees
                    && Vec2(x + d, y + d) in trees
            if (isSquare) count++
        }
    }

    return count
}
