package Year2026

import Day

private object Day02 : Day {
    private const val COLORS = "roygbv"
    private const val GREEDY_ORDER = "rvbgyo"

    override val testInput = """
        obbvb
    """

    private fun distance(program: Iterable<Char>): Int {
        var pos = 0
        return program.sumOf { color ->
            val next = COLORS.indexOf(color)
            val step = (next - pos - 1).mod(COLORS.length) + 1
            pos = next
            step
        }
    }

    override fun part1(input: List<String>): Any {
        return distance(input.first().asIterable())
    }

    override fun part2(input: List<String>): Any {
        return distance(input.first().toList().sortedBy(GREEDY_ORDER::indexOf))
    }
}

fun main() = with(Day02) {
    test1(expected = 16)
    test1(input = "roygbv", expected = 11)
    test1(input = "vbgyor", expected = 30)
    test1(input = "vvvvvv", expected = 35)
    result1()

    test2(input = "rybryb", expected = 32)
    test2(input = "vrvbvg", expected = 33)
    test2(input = "groovyyoyo", expected = 55)
    test2(input = "roygbvroygbvroygbv", expected = 103)
    result2()
}
