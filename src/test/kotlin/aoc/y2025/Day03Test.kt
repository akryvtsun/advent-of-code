package aoc.y2025

import aoc.PuzzleTest

class Day03Test : PuzzleTest<Int, Long>(Day03) {
    private val testInput = """
        987654321111111
        811111111111119
        234234234234278
        818181911112111
    """.trimIndent()

    init {
        part1(testInput, 357)
        part2(testInput, 3121910778619)
    }
}
