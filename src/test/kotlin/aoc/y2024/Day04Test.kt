package aoc.y2024

import aoc.PuzzleTest

class Day04Test : PuzzleTest<Int, Int>(Day04) {
    private val small = """
        ..X...
        .SAMX.
        .A..A.
        XMAS.S
        .X....
    """.trimIndent()

    private val large = """
        MMMSXXMASM
        MSAMXMSMSA
        AMXSXMAAMM
        MSAMASMSMX
        XMASAMXAMM
        XXAMMXXAMA
        SMSMSASXSS
        SAXAMASAAA
        MAMMMXMMMM
        MXMXAXMASX
    """.trimIndent()

    private val smallX = """
        M.S
        .A.
        M.S
    """.trimIndent()

    private val largeX = """
        .M.S......
        ..A..MSMS.
        .M.S.MAA..
        ..A.ASMSM.
        .M.S.M....
        ..........
        S.S.S.S.S.
        .A.A.A.A..
        M.M.M.M.M.
        ..........
    """.trimIndent()

    init {
        part1(small, 4)
        part1(large, 18)
        part2(smallX, 1)
        part2(largeX, 9)
    }
}
