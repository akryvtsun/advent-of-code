package aoc.y2024

import aoc.TaskData
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments.arguments
import org.junit.jupiter.params.provider.MethodSource

@DisplayName("Day 9: Disk Fragmenter")
class Day09Test {
    companion object {
        val testInput = "2333133121414131402"

        val realInput = TaskData(2024, 9).asString()

        @JvmStatic
        fun part1Data() = listOf(
            arguments(testInput, 1928),
            arguments(realInput, 6386640365805)
        )

        @JvmStatic
        fun part2Data() = listOf(
            arguments(testInput, 2858),
            arguments(realInput, 6423258376982)
        )
    }

    @ParameterizedTest
    @MethodSource("part1Data")
    fun part1Test(input: String, result: Long) {
        assertThat(
            Day09(input).solvePart1()
        ).isEqualTo(result)
    }

    @ParameterizedTest
    @MethodSource("part2Data")
    fun part2Test(input: String, result: Long) {
        assertThat(
            Day09(input).solvePart2()
        ).isEqualTo(result)
    }
}