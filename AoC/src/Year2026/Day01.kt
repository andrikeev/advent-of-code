package Year2026

import Day

private object Day01 : Day {
    override val testInput = """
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
    """

    private fun solve(input: List<String>, mostCommon: Boolean): Long {
        val counts = input.groupingBy(String::toInt).eachCount().entries
        val sorted = if (mostCommon) {
            counts.sortedByDescending(Map.Entry<Int, Int>::value)
        } else {
            counts.sortedBy(Map.Entry<Int, Int>::value)
        }
        return sorted.take(3).fold(1L) { acc, (id, _) -> acc * id }
    }

    override fun part1(input: List<String>): Any {
        return solve(input, mostCommon = true)
    }

    override fun part2(input: List<String>): Any {
        return solve(input, mostCommon = false)
    }
}

fun main() = with(Day01) {
    test1(expected = 186276L)
    result1()

    test2(expected = 193050L)
    result2()
}
