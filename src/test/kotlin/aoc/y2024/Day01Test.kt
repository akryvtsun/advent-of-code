package aoc.y2024

import aoc.PuzzleTest

class Day01Test : PuzzleTest<Long, Long>(Day01) {
    private val input = """
        3   4
        4   3
        2   5
        1   3
        3   9
        3   3
    """.trimIndent()

    init {
        part1(input, 11)
        part2(input, 31)
    }
}
