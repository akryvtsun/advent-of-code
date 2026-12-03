package aoc.y2024

import aoc.PuzzleTest

class Day11Test : PuzzleTest<Int, Long>(Day11) {
    private val testInput = "125 17"

    init {
        part1(testInput, 55312)
    }
}
