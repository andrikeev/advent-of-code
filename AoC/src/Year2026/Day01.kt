package Year2026

import expect
import readInput
import testInput

fun main() {

    fun solve(input: List<String>, mostCommon: Boolean): Long {
        val counts = input.groupingBy(String::toInt).eachCount().entries
        val sorted = if (mostCommon) {
            counts.sortedByDescending(Map.Entry<Int, Int>::value)
        } else {
            counts.sortedBy(Map.Entry<Int, Int>::value)
        }
        return sorted.take(3).fold(1L) { acc, (id, _) -> acc * id }
    }

    fun part1(input: List<String>): Any {
        return solve(input, mostCommon = true)
    }

    fun part2(input: List<String>): Any {
        return solve(input, mostCommon = false)
    }

    val input = readInput("Year2026/Day01")
    val testInput = testInput(
        """
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
        """.trimIndent()
    )

    // part 1
    expect(part1(testInput), 186276L)
    println("Part 1: ${part1(input)}")

    // part 2
    expect(part2(testInput), 193050L)
    println("Part 2: ${part2(input)}")
}
