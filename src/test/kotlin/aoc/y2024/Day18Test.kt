package aoc.y2024

import aoc.PuzzleTest

class Day18Test : PuzzleTest<Int, String>(Day18(size = 6, bytes = 12)) {
    private val testInput = """
        5,4
        4,2
        4,5
        3,0
        2,1
        6,3
        2,4
        1,5
        0,6
        3,3
        2,6
        5,1
        1,2
        5,5
        2,5
        6,5
        1,4
        0,4
        6,4
        1,1
        6,1
        1,0
        0,5
        1,6
        2,0
    """.trimIndent()

    init {
        part1(testInput, 22)
        part2(testInput, "6,1")
    }
}
