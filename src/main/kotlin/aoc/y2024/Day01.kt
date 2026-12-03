package aoc.y2024

import aoc.Puzzle
import kotlin.math.abs

object Day01 : Puzzle<Long, Long>(2024, 1, "Historian Hysteria") {

    private fun transform(input: String): Pair<List<Long>, List<Long>> {
        val left = mutableListOf<Long>()
        val right = mutableListOf<Long>()
        input.lines().forEach { line ->
            val parts = line.split("   ")
            left.add(parts[0].toLong())
            right.add(parts[1].toLong())
        }
        return left to right
    }

    override fun part1(input: String): Long {
        val (list1, list2) = transform(input)
        val sorted1 = list1.sorted()
        val sorted2 = list2.sorted()
        val pairs = sorted1 zip sorted2
        return pairs.map { abs(it.second - it.first) }.sum()
    }

    override fun part2(input: String): Long {
        val (list1, list2) = transform(input)
        return list1
            .map { target -> target * list2.count { it == target } }
            .sum()
    }
}

fun main(args: Array<String>) = Day01.run(args)
