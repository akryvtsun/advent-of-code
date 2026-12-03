package aoc.y2025

import aoc.PuzzleTest

class Day05Test : PuzzleTest<Int, Long>(Day05) {
    private val testInput = """
        3-5
        10-14
        16-20
        12-18

        1
        5
        8
        11
        17
        32
    """.trimIndent()

    init {
        part1(testInput, 3)
        part2(testInput, 14)
    }
}
