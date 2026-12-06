package Year2026

import Day
import Point
import bfs
import kotlin.collections.filterValues
import kotlin.collections.getOrPut
import kotlin.text.split

private class Day06(
    private val anchors: Map<String, Point>,
    private val targetId: String,
) : Day {
    override val testInput = """
        7-8
        6-9,8
        1-4,6
        5-7,6,2
        9-2,4
        3-1
        8-3
    """

    private fun List<String>.connections(): Map<String, Set<String>> {
        return buildMap<String, MutableSet<String>> {
            this@connections.forEach { line ->
                val (from, to) = line.split('-')
                to.split(',').forEach {
                    getOrPut(from) { mutableSetOf() }.add(it)
                    getOrPut(it) { mutableSetOf() }.add(from)
                }
            }
        }
    }

    private fun Map<String, Set<String>>.distancesFrom(start: String): Map<String, Int> {
        return buildMap {
            bfs(
                start = start to 0,
                next = { (light, distance) ->
                    this@distancesFrom.getValue(light).map { it to distance + 1 }
                },
                key = { (light, _) -> light },
                visit = { (light, distance) -> put(light, distance) },
            )
        }
    }

    override fun part1(input: List<String>): Int {
        val connections = input.connections()
        val corners = connections.filterValues { it.size == 2 }.keys
        val distances = corners.map { connections.distancesFrom(it) }
        val center = connections.keys.single { p ->
            val distance = distances.first().getValue(p)
            distances.all { it.getValue(p) == distance }
        }
        return center.toInt()
    }

    override fun part2(input: List<String>): String {
        val connections = input.connections()
        val corners = connections.filterValues { it.size == 2 }.keys
        val c1 = corners.first()
        val c1Distances = connections.distancesFrom(c1)
        val c2 = corners.filter { it != c1 }.minBy { c1Distances.getValue(it) }
        val c2Distance = connections.distancesFrom(c2)
        val s = c1Distances.getValue(c2)

        fun localPosition(light: String): Point {
            val d1 = c1Distances.getValue(light)
            val d2 = c2Distance.getValue(light)
            val x = (d1 - d2 + s) / 2
            return x to (d1 - x)
        }

        val anchorsMap = anchors.keys.associateWith(::localPosition)
        val target = localPosition(targetId)
        val anchor = anchors.keys.first()
        val (x2, y2) = anchors.getValue(anchor)

        for (swapAxes in listOf(false, true)) {
            fun axes(point: Point): Point {
                return if (swapAxes) {
                    point.second to point.first
                } else {
                    point
                }
            }

            val (x3, y3) = axes(anchorsMap.getValue(anchor))
            for (xSign in listOf(-1, 1)) {
                for (ySign in listOf(-1, 1)) {
                    fun place(point: Point): Point {
                        val (x, y) = axes(point)
                        return (x2 + xSign * (x - x3)) to
                            (y2 + ySign * (y - y3))
                    }

                    if (anchors.all { (id, position) -> place(anchorsMap.getValue(id)) == position }) {
                        val (x, y) = place(target)
                        return "$x,$y"
                    }
                }
            }
        }

        error("no solution")
    }
}

fun main() {
    val example = Day06(
        anchors = mapOf("1" to (11 to 20), "2" to (10 to 22), "3" to (12 to 20)),
        targetId = "7",
    )
    val actual = Day06(
        anchors = mapOf("1" to (47 to 30), "2" to (29 to 59), "3" to (56 to 35)),
        targetId = "2026",
    )

    example.test1(expected = 6)
    actual.result1()

    example.test2(expected = "12,22")
    actual.result2()
}
