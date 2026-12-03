package aoc.y2024

import aoc.PuzzleTest

class Day07Test : PuzzleTest<Long, Long>(Day07) {
    private val testInput = """
        190: 10 19
        3267: 81 40 27
        83: 17 5
        156: 15 6
        7290: 6 8 6 15
        161011: 16 10 13
        192: 17 8 14
        21037: 9 7 18 13
        292: 11 6 16 20
    """.trimIndent()

    init {
        part1(testInput, 3749)
        part2(testInput, 11387)
    }
}
