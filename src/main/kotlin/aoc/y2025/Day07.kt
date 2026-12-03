package aoc.y2025

import aoc.Puzzle

object Day07 : Puzzle<Int, Long>(2025, 7, "Laboratories") {

    override fun part1(input: String): Int {
        val area = Surface(input.lines())
        val startPoint = area.find('S')
        val splitters = area.findAll('^')
        var count = 0
        var beams = setOf(startPoint)
        while (true) {
            val newBeams: Set<Point> = beams.flatMap { b ->
                val newB = b.down()
                if (newB in splitters) {
                    count++
                    listOf(newB.left(), newB.right())
                } else
                    listOf(newB)
            }
                .filter { it in area }
                .toSet()
            if (newBeams.isEmpty()) break
            beams = newBeams
        }
        return count
    }

    override fun part2(input: String): Long {
        val area = Surface(input.lines())
        val startPoint = area.find('S')
        val splitters = area.findAll('^')
        var beams = mapOf(startPoint to 1L)
        while (true) {
            val newBeams = mutableMapOf<Point, Long>()

            beams.flatMap { (b, c) ->
                val newB = b.down()
                val targets = if (newB in splitters) {
                    listOf(newB.left(), newB.right())
                } else
                    listOf(newB)
                targets.map { it to c }
            }
                .filter { (point, _) -> point in area }
                .forEach { (point, count) ->
                    newBeams.compute(point) { _, v -> v?.plus(count) ?: count }
                }

            if (newBeams.isEmpty()) break
            beams = newBeams
        }
        return beams.values.sum()
    }
}

fun main(args: Array<String>) = Day07.run(args)
