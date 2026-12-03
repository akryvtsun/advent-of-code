package aoc.y2024

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments.arguments
import org.junit.jupiter.params.provider.MethodSource

@DisplayName("Day 20: Race Condition")
class Day20Test {
    companion object {
        val testInput = """
            ###############
            #...#...#.....#
            #.#.#.#.#.###.#
            #S#...#.#.#...#
            #######.#.#.###
            #######.#.#...#
            #######.#.###.#
            ###..E#...#...#
            ###.#######.###
            #...###...#...#
            #.#####.#.###.#
            #.#...#.#.#...#
            #.#.#.#.#.#.###
            #...#...#...###
            ###############
        """.trimIndent()

        @JvmStatic
        fun part1Data() = listOf(
            arguments(testInput, 20, 5)
        )

        @JvmStatic
        fun part2Data() = listOf(
            arguments(testInput, 70, 41)
        )
    }

    @ParameterizedTest
    @MethodSource("part1Data")
    fun part1Test(input: String, minSaving: Int, result: Int) {
        assertThat(
            Day20(minSaving).part1(input)
        ).isEqualTo(result)
    }

    @ParameterizedTest
    @MethodSource("part2Data")
    fun part2Test(input: String, minSaving: Int, result: Int) {
        assertThat(
            Day20(minSaving).part2(input)
        ).isEqualTo(result)
    }
}
