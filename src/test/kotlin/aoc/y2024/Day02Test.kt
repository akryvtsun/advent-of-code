package aoc.y2024

import aoc.PuzzleTest

class Day02Test : PuzzleTest<Int, Int>(Day02) {
    private val input = """
        7 6 4 2 1
        1 2 7 8 9
        9 7 6 2 1
        1 3 2 4 5
        8 6 4 4 1
        1 3 6 7 9
    """.trimIndent()

    init {
        part1(input, 2)
        part2(input, 4)
    }
}
