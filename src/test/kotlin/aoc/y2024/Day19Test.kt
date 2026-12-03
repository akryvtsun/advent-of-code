package aoc.y2024

import aoc.PuzzleTest

class Day19Test : PuzzleTest<Int, Long>(Day19) {
    private val testInput = """
        r, wr, b, g, bwu, rb, gb, br
    
        brwrr
        bggr
        gbbr
        rrbgbr
        ubwu
        bwurrg
        brgr
        bbrgwb
    """.trimIndent()

    init {
        part1(testInput, 6)
        part2(testInput, 16)
    }
}
