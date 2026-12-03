package aoc.y2025

import aoc.Puzzle

object Day05 : Puzzle<Int, Long>(2025, 5, "Cafeteria") {

    private fun ranges(input: String) = input.substringBefore("\n\n").lines().map {
        val range = it.trim().split("-")
        range[0].toLong()..range[1].toLong()
    }

    private fun ids(input: String) = input.substringAfter("\n\n").lines().map(String::toLong)

    override fun part1(input: String): Int = ids(input).count { id -> ranges(input).any { id in it } }

    override fun part2(input: String): Long {
        fun List<LongRange>.compact() = sequence {
            if (isEmpty()) return@sequence

            var optimized = first()
            for (current in drop(1)) {
                if (current.first <= optimized.last) {
                    optimized = optimized.first..maxOf(optimized.last, current.last)
                } else {
                    yield(optimized)
                    optimized = current
                }
            }
            yield(optimized)
        }

        fun LongRange.length(): Long = last - first + 1

        return ranges(input).sortedBy { it.first }
            .compact()
            .sumOf { it.length() }
    }
}

fun main(args: Array<String>) = Day05.run(args)
