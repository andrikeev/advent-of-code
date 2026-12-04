package Year2026

import Day

private object Day04 : Day {
    override val testInput = """
        rgbrgbrgbr
        ?rv
        o??v???y
        ??bg?v??
        ??b?????
        ???
    """

    private fun fitsPeriod(line: String, period: Int): Boolean {
        val pattern = CharArray(period) { '?' }
        for (index in line.indices) {
            val color = line[index]
            if (color == '?') continue

            val slot = index % period
            val known = pattern[slot]
            if (known != '?' && known != color) {
                return false
            }
            pattern[slot] = color
        }
        return true
    }

    private fun solve(line: String): Int {
        for (i in 1..<line.length) {
            if (fitsPeriod(line, i)) {
                return i
            }
        }
        return line.length
    }

    override fun part1(input: List<String>): Int {
        return input.sumOf(::solve)
    }

    override fun part2(input: List<String>): Any {
        return solve(input.joinToString(""))
    }
}

fun main() = with(Day04) {
    test1(expected = 16)
    result1()

    test2(
        input = """
            rro??
            ?g
            ?g???
            ??r?????
            ??g?
            ??
            yy?v?o
            ???v
            b?g??
            ?y??v?or
            ????r?o
            ??
            ?????
            ?r??v?r
        """,
        expected = 16,
    )
    result2()
}
