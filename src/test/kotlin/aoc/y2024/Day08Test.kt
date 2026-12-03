package aoc.y2024

import aoc.TaskData
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments.arguments
import org.junit.jupiter.params.provider.MethodSource

@DisplayName("Day 8: Resonant Collinearity")
class Day08Test {
    companion object {
        val testInput = """
            ............
            ........0...
            .....0......
            .......0....
            ....0.......
            ......A.....
            ............
            ............
            ........A...
            .........A..
            ............
            ............
        """.trimIndent()

        val realInput = TaskData(2024, 8).asString()

        @JvmStatic
        fun part1Data() = listOf(
            arguments(testInput, 14),
            arguments(realInput, 376)
        )

        @JvmStatic
        fun part2Data() = listOf(
            arguments(testInput, 34),
            arguments(realInput, 1352)
        )
    }

    @ParameterizedTest
    @MethodSource("part1Data")
    fun part1Test(input: String, result: Long) {
        assertThat(
            Day08(input).solvePart1()
        ).isEqualTo(result)
    }

    @ParameterizedTest
    @MethodSource("part2Data")
    fun part2Test(input: String, result: Long) {
        assertThat(
            Day08(input).solvePart2()
        ).isEqualTo(result)
    }
}