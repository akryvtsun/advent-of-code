package aoc.y2025

import aoc.PuzzleTest

class Day01Test : PuzzleTest<Int, Int>(Day01) {
    private val testInput = """
        L68
        L30
        R48
        L5
        R60
        L55
        L1
        L99
        R14
        L82
    """.trimIndent()

    init {
        part1(testInput, 3)
        part2(testInput, 6)
    }
}
