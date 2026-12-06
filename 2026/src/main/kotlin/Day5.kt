package zeljko.com

import readInputString
import kotlin.math.pow

fun main() {
    val input = readInputString(false, 2026, 5)
    val buttons = mutableListOf<String>()
    val sb = StringBuilder()
    var i = 0

    while (i < input.length) {
        if (input[i] == '[') {
            i++
            while (input[i] != ']') {
                sb.append(input[i])
                i++
            }
            buttons.add(sb.toString())
            sb.setLength(0)
        }
        i++
    }

    println(everyNumberWithThreePresses(buttons))
}

fun everyNumberWithThreePresses(buttons: List<String>): Long {
    val n = buttons.size.toDouble()
    val combinations = (1 + n + n.pow(2) + n.pow(3)).toLong()
    println("Combinations: $combinations")

    val numbers = mutableSetOf(0L)

    repeat(3) {
        numbers.addAll(numbers.flatMap { applyButtons(buttons, it) })
    }

    return numbers.sum()
}

private fun applyButtons(
    buttons: List<String>,
    start: Long,
) : MutableList<Long> {
    val results = mutableListOf<Long>()
    for (button in buttons) {
        if (button.all { it.isDigit() }) {
            if (start == 0L) {
                results.add(button.toLong())
            } else {
                results.add((start.toString() + button).toLong())
            }
        } else if (button.startsWith("*")) {
            val num = button.removePrefix("*").toLong()
            results.add(start * num)
        } else if (button.startsWith("/")) {
            val num = button.removePrefix("/").toLong()
            results.add(start / num)
        } else if (button == "oct") {
            results.add(java.lang.Long.toOctalString(start).toLong())
        } else if (button == "bksp") {
            results.add(start / 10)
        } else if (button.contains("->")) {
            val (from, to) = button.split("->")
            results.add(start.toString().replace(from, to).toLong())
        }
    }
    return results
}
