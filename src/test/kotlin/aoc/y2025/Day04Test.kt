package aoc.y2025

import aoc.PuzzleTest

class Day04Test : PuzzleTest<Int, Int>(Day04) {
    private val testInput = """
        ..@@.@@@@.
        @@@.@.@.@@
        @@@@@.@.@@
        @.@@@@..@.
        @@.@@@@.@@
        .@@@@@@@.@
        .@.@.@.@@@
        @.@@@.@@@@
        .@@@@@@@@.
        @.@.@@@.@.
    """.trimIndent()

    init {
        part1(testInput, 13)
        part2(testInput, 43)
    }
}
