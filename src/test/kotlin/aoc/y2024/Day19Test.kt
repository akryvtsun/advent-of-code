package aoc.y2024

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments.arguments
import org.junit.jupiter.params.provider.MethodSource

@DisplayName("Day 19: Linen Layout")
class Day19Test {
    companion object {
        val testInput = """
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


        @JvmStatic
        fun part1Data() = listOf(
            arguments(testInput, 6)
        )

        @JvmStatic
        fun part2Data() = listOf(
            arguments(testInput, 16)
        )
    }

    @ParameterizedTest
    @MethodSource("part1Data")
    fun part1Test(input: String, result: Int) {
        assertThat(
            Day19.part1(input)
        ).isEqualTo(result)
    }

    @ParameterizedTest
    @MethodSource("part2Data")
    fun part2Test(input: String, result: Long) {
        assertThat(
            Day19.part2(input)
        ).isEqualTo(result)
    }
}