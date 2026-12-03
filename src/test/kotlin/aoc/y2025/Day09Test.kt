package aoc.y2025

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments.arguments
import org.junit.jupiter.params.provider.MethodSource

@DisplayName("Day 9: Movie Theater")
class Day09Test {
    companion object {
        val testInput = """
            7,1
            11,1
            11,7
            9,7
            9,5
            2,5
            2,3
            7,3
        """.trimIndent()


        @JvmStatic
        fun part1Data() = listOf(
            arguments(testInput, 50)
        )

        @JvmStatic
        fun part2Data() = listOf(
            arguments(testInput, 24)
        )
    }

    @ParameterizedTest
    @MethodSource("part1Data")
    fun part1Test(input: String, result: Long) {
        assertThat(
            Day09.part1(input)
        ).isEqualTo(result)
    }

    @ParameterizedTest
    @MethodSource("part2Data")
    fun part2Test(input: String, result: Long) {
        assertThat(
            Day09.part2(input)
        ).isEqualTo(result)
    }
}