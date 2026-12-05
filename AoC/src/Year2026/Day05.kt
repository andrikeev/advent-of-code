package Year2026

import Day
import bfs

private object Day05 : Day {
    override val testInput = """
        [9] [*9] [/2] [1->9] [oct] [bksp]
    """

    private sealed interface Cmd {
        data class Set(val number: Int) : Cmd
        data class Multiply(val number: Int) : Cmd
        data class Divide(val number: Int) : Cmd
        data class Replace(val from: Int, val to: Int) : Cmd
        data object Oct: Cmd
        data object Delete: Cmd
    }

    private fun parseCommand(button: String): Cmd {
        val label = button.removeSurrounding("[", "]")
        return when {
            label == "oct" -> Cmd.Oct
            label == "bksp" -> Cmd.Delete
            label.startsWith('*') -> Cmd.Multiply(label.drop(1).toInt())
            label.startsWith('/') -> Cmd.Divide(label.drop(1).toInt())
            "->" in label -> {
                val (from, to) = label.split("->")
                Cmd.Replace(from.toInt(), to.toInt())
            }
            else -> Cmd.Set(label.toInt())
        }
    }

    private fun String.apply(cmd: Cmd): String {
        return when (cmd) {
            is Cmd.Set -> {
                if (this == "0") {
                    cmd.number.toString()
                } else {
                    this + cmd.number.toString()
                }
            }
            is Cmd.Multiply -> {
                if (this == "0") {
                    "0"
                } else {
                    (this.toInt() * cmd.number).toString()
                }
            }
            is Cmd.Divide -> {
                if (this == "0") {
                    "0"
                } else {
                    (this.toInt() / cmd.number).toString()
                }
            }
            is Cmd.Replace -> {
                this.replace(cmd.from.toString(), cmd.to.toString())
            }
            is Cmd.Oct -> {
                this.toInt().toString(8)
            }
            is Cmd.Delete -> {
                if (this.length == 1) {
                    "0"
                } else {
                    this.dropLast(1)
                }
            }
        }
    }

    override fun part1(input: List<String>): Any {
        val commands = input.first().split(' ').map(::parseCommand)
        val reachable = mutableSetOf<Int>()
        bfs(
            start = "0" to 0,
            next = { (display, presses) ->
                if (presses == 3) {
                    emptyList()
                } else {
                    commands.map { display.apply(it) to presses + 1 }
                }
            },
            key = { (display, _) -> display },
            visit = { (display, _) -> reachable.add(display.toInt()) },
        )
        return reachable.sum()
    }

    override fun part2(input: List<String>): Any {
        val commands = input.first().split(' ').map(::parseCommand)
        val reachable = mutableSetOf<Int>()
        bfs(
            start = "0",
            next = { display ->
                commands.map { display.apply(it) }
                    .filter { it.length <= 4 }
            },
            key = { it },
            visit = { display -> reachable.add(display.toInt()) },
        )
        return reachable.sum()
    }
}

fun main() = with(Day05) {
    test1(expected = 4268)
    result1()

    test2(expected = 35_332_647)
    result2()
}
