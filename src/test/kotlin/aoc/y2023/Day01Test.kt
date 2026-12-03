package aoc.y2023

import aoc.PuzzleTest

class Day01Test : PuzzleTest<Int, Int>(Day01) {
    private val input1 = """
        1abc2
        pqr3stu8vwx
        a1b2c3d4e5f
        treb7uchet
    """.trimIndent()

    private val input2 = """
        two1nine
        eightwothree
        abcone2threexyz
        xtwone3four
        4nineeightseven2
        zoneight234
        7pqrstsixteen
    """.trimIndent()

    init {
        part1(input1, 142)
        part2(input2, 281)
    }
}
