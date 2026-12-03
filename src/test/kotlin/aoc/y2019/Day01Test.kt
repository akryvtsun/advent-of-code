package aoc.y2019

import aoc.PuzzleTest

class Day01Test : PuzzleTest<Int, Int>(Day01) {
    private val testInput = """
        14
        1969
        100756
    """.trimIndent()

    init {
        part1(testInput, 34239)
        part2(testInput, 51314)
    }
}
