package aoc.y2025

import aoc.PuzzleTest

class Day09Test : PuzzleTest<Long, Long>(Day09) {
    private val testInput = """
        7,1
        11,1
        11,7
        9,7
        9,5
        2,5
        2,3
        7,3
    """.trimIndent()

    init {
        part1(testInput, 50)
        part2(testInput, 24)
    }
}
