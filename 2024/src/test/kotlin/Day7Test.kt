import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

/**
 * Line format: "target: n1 n2 n3 ..."
 * Check if the numbers can be combined with operators to get the target.
 */

class Day7Test {
    companion object {
        val lines = readInputLines(test = true, 2024, 7)
    }

    @Test
    fun `should find equations that match their test values`() {
        var result = 0

        lines.forEach { line ->
            val numbers = line.substringAfter(": ").split(" ").map { it.toInt() }.toList()
            val value = line.substringBefore(":").toInt()

            if (isValueValid(numbers, value)) {
                result += value
            }
        }

        assertThat(result).isEqualTo(3749)
    }

    private fun isValueValid(numbers: List<Int>, value: Int, i: Int = 1, current: Int = numbers[0]): Boolean {
        if (i == numbers.size) {
            return current == value
        }

        if (isValueValid(numbers, value, i + 1, current + numbers[i])) {
            return true
        }

        return isValueValid(numbers, value, i + 1, current * numbers[i])
    }


}