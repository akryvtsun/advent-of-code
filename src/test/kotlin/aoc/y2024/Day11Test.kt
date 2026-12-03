package aoc.y2024

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments.arguments
import org.junit.jupiter.params.provider.MethodSource

@DisplayName("Day 11: Plutonian Pebbles")
class Day11Test {
    companion object {
        const val testInput = "125 17"

        @JvmStatic
        fun part1Data() = listOf(
            arguments(testInput, 55312)
        )
    }

    @ParameterizedTest
    @MethodSource("part1Data")
    fun part1Test(input: String, result: Int) {
        assertThat(
            Day11.part1(input)
        ).isEqualTo(result)
    }
}
