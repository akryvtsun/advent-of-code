package aoc.y2019

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments.arguments
import org.junit.jupiter.params.provider.MethodSource

@DisplayName("Day 1: The Tyranny of the Rocket Equation")
class Day01Test {
    companion object {
        val testInput = """
            14
            1969
            100756
        """.trimIndent()

        @JvmStatic
        fun part1Data() = listOf(
            arguments(testInput, 34239)
        )

        @JvmStatic
        fun part2Data() = listOf(
            arguments(testInput, 51314)
        )
    }

    @ParameterizedTest
    @MethodSource("part1Data")
    fun part1Test(input: String, result: Int) {
        assertThat(
            Day01.part1(input)
        ).isEqualTo(result)
    }

    @ParameterizedTest
    @MethodSource("part2Data")
    fun part2Test(input: String, result: Int) {
        assertThat(
            Day01.part2(input)
        ).isEqualTo(result)
    }
}