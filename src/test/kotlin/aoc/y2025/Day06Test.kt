package aoc.y2025

import aoc.PuzzleTest

class Day06Test : PuzzleTest<Long, Long>(Day06) {
    private val testInput = """
        123 328  51 64 
         45 64  387 23 
          6 98  215 314
        *   +   *   +  
    """.trimIndent()

    init {
        part1(testInput, 4277556L)
        part2(testInput, 3263827L)
    }
}
