package aoc.y2025

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments.arguments
import org.junit.jupiter.params.provider.MethodSource

@DisplayName("Day 1: Secret Entrance")
class Day01Test {
    companion object {
        val testInput = """
            L68
            L30
            R48
            L5
            R60
            L55
            L1
            L99
            R14
            L82
        """.trimIndent()


        @JvmStatic
        fun part1Data() = listOf(
            arguments(testInput, 3)
        )

        @JvmStatic
        fun part2Data() = listOf(
            arguments(testInput, 6)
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