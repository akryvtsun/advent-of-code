package aoc.y2025

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments.arguments
import org.junit.jupiter.params.provider.MethodSource

@DisplayName("Day 3: Lobby")
class Day03Test {
    companion object {
        val testInput = """
            987654321111111
            811111111111119
            234234234234278
            818181911112111
        """.trimIndent()


        @JvmStatic
        fun part1Data() = listOf(
            arguments(testInput, 357)
        )

        @JvmStatic
        fun part2Data() = listOf(
            arguments(testInput, 3121910778619)
        )
    }

    @ParameterizedTest
    @MethodSource("part1Data")
    fun part1Test(input: String, result: Int) {
        assertThat(
            Day03.part1(input)
        ).isEqualTo(result)
    }

    @ParameterizedTest
    @MethodSource("part2Data")
    fun part2Test(input: String, result: Long) {
        assertThat(
            Day03.part2(input)
        ).isEqualTo(result)
    }
}