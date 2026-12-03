package aoc.y2025

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments.arguments
import org.junit.jupiter.params.provider.MethodSource

@DisplayName("Day 5: Cafeteria")
class Day05Test {
    companion object {
        val testInput = """
            3-5
            10-14
            16-20
            12-18

            1
            5
            8
            11
            17
            32
        """.trimIndent()


        @JvmStatic
        fun part1Data() = listOf(
            arguments(testInput, 3)
        )

        @JvmStatic
        fun part2Data() = listOf(
            arguments(testInput, 14)
        )
    }

    @ParameterizedTest
    @MethodSource("part1Data")
    fun part1Test(input: String, result: Int) {
        assertThat(
            Day05.part1(input)
        ).isEqualTo(result)
    }

    @ParameterizedTest
    @MethodSource("part2Data")
    fun part2Test(input: String, result: Long) {
        assertThat(
            Day05.part2(input)
        ).isEqualTo(result)
    }
}