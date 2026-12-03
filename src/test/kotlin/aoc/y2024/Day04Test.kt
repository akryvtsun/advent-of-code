package aoc.y2024

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.Arguments.arguments
import org.junit.jupiter.params.provider.MethodSource

@DisplayName("Day 4: Ceres Search")
class Day04Test {
    companion object {

        @JvmStatic
        fun part1Data(): List<Arguments> {
            val ex1 = """
                ..X...
                .SAMX.
                .A..A.
                XMAS.S
                .X....
            """.trimIndent()

            val ex2 = """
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

            return listOf(
                arguments(ex1, 4),
                arguments(ex2, 18)
            )
        }

        @JvmStatic
        fun part2Data(): List<Arguments> {
            val ex1 = """
                M.S
                .A.
                M.S
            """.trimIndent()

            val ex2 = """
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

            return listOf(
                arguments(ex1, 1),
                arguments(ex2, 9)
            )
        }
    }

    @ParameterizedTest
    @MethodSource("part1Data")
    fun part1Test(input: String, result: Int) {
        assertThat(
            Day04.part1(input)
        ).isEqualTo(result)
    }

    @ParameterizedTest
    @MethodSource("part2Data")
    fun part2Test(input: String, result: Int) {
        assertThat(
            Day04.part2(input)
        ).isEqualTo(result)
    }
}