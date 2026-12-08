package aoc2026

import readInputLines

fun main() {
    val lines = readInputLines(false, 2026, 6)
    val lights = parseLights(lines)
    println(findCenterNode(lights))
}

private fun parseLights(lines: List<String>): MutableMap<Int, MutableSet<Int>> {
    val lights = mutableMapOf<Int, MutableSet<Int>>()

    lines.forEach { line ->
        val parts = line.split("-")

        val id = parts[0].toInt()
        val pointers = parts[1].split(",").map { it.toInt() }

        lights.getOrPut(id) { mutableSetOf() }.addAll(pointers)

        for (pointer in pointers) {
            lights.getOrPut(pointer) { mutableSetOf() }.add(id)
        }
    }

    return lights
}

fun findCenterNode(lights: MutableMap<Int, MutableSet<Int>>): Int {
    while (lights.size > 1) {
        val inner = lights.filter { it.value.size == 4 }
        val border = lights.filter { it.value.size != 4 }

        for ((_, pointers) in inner) {
            pointers.removeAll { it in border }
        }

        lights.keys.removeAll(border.keys)
    }

    return lights.keys.single()
}
