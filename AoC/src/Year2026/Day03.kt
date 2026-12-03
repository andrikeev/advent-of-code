package Year2026

import Day
import charGrid
import forEach

private object Day03 : Day {
    override val testInput = """
        #####
        #####
        #####
        #####
        #####
    """

    override fun part1(input: List<String>): Any {
        val (grid, m, n) = input.charGrid()
        var s = 0
        grid.forEach { c, i, j ->
            if (c == '#') {
                for (p in 1 until minOf(m - i, n - j)) {
                    if (
                        grid[i][j + p] == '#' &&
                        grid[i + p][j] == '#' &&
                        grid[i + p][j + p] == '#'
                    ) {
                        s++
                    }
                }
            }
        }
        return s
    }

    override fun part2(input: List<String>): Any {
        val (grid, m, n) = input.charGrid()
        var s = 0
        grid.forEach { c, i, j ->
            if (c == '#') {
                for (p in 1 until m - i) {
                    for (q in 0..minOf(p - 1, j)) {
                        val r = p - q
                        if (j + r < n) {
                            if (
                                grid[i + q][j + r] == '#' &&
                                grid[i + r][j - q] == '#' &&
                                grid[i + p][j + r - q] == '#'
                            ) s++
                        }
                    }
                }
            }
        }
        return s
    }
}

fun main() = with(Day03) {
    test1(
        input = """
            #...#
            .....
            .....
            .....
            #...#
        """,
        expected = 1,
    )
    test1(
        input = """
            .#..#
            .....
            .....
            .#..#
            .....
        """,
        expected = 1,
    )
    test1(
        input = """
            .....
            .....
            .##..
            .##..
            .....
        """,
        expected = 1,
    )
    test1(
        input = """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
        """,
        expected = 1,
    )
    test1(
        input = """
            #..#
            .##.
            .##.
            #..#
        """,
        expected = 2,
    )
    test1(
        input = """
            #...#
            .....
            ..#.#
            .....
            #.#.#
        """,
        expected = 2,
    )
    test1(
        input = """
            #...#..
            .......
            ..#...#
            .......
            #...#..
            .......
            ..#...#
        """,
        expected = 2,
    )
    test1(
        input = """
            .##..
            .##.#
            .....
            #.##.
            ..##.
        """,
        expected = 2,
    )
    test1(
        input = """
            #.#.#
            .....
            #.#.#
            .....
            #.#.#
        """,
        expected = 5,
    )
    test1(expected = 30)
    result1()

    test2(
        input = """
            #...#
            .....
            .....
            .....
            #...#
        """,
        expected = 1,
    )
    test2(
        input = """
            .#...
            ....#
            .....
            #....
            ...#.
        """,
        expected = 1,
    )
    test2(
        input = """
            ..#..
            .....
            #...#
            .....
            ..#..
        """,
        expected = 1,
    )
    test2(
        input = """
            ....#..
            .......
            #......
            .......
            ......#
            .......
            ..#....
        """,
        expected = 1,
    )
    test2(
        input = """
            #..#..#
            .......
            .......
            #..#..#
            .......
            .......
            #..#..#
        """,
        expected = 6,
    )
    test2(
        input = """
            ..#....
            ....#..
            .#....#
            ...#...
            #....#.
            ..#....
            ....#..
        """,
        expected = 6,
    )
    test2(
        input = """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
        """,
        expected = 5,
    )
    test2(
        input = """
            #######
            #######
            #######
            #######
            #######
            #######
            #######
        """,
        expected = 196,
    )
    result2()
}
