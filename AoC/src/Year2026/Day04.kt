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

    private fun solve(line: String): Int {
        var r = line.length
        var i = 1
        while (i < line.length) {
            val length = line.length - i
            val groups = line.chunked(length)
            var f = true
            for (j in 0..<length) {
                var c = '?'
                groups.forEach {
                    val c2 = it.getOrElse(j) { '?' }
                    when {
                        c2 == '?' -> Unit
                        c == '?' -> c = c2
                        c != c2 -> f = false
                    }
                }
            }
            if (f) {
                r = length
            }
            i++
        }

        return r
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
