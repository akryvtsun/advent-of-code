package aoc.y2024

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments.arguments
import org.junit.jupiter.params.provider.MethodSource

@DisplayName("Day 18: RAM Run")
class Day18Test {
    companion object {
        val testInput = """
            5,4
            4,2
            4,5
            3,0
            2,1
            6,3
            2,4
            1,5
            0,6
            3,3
            2,6
            5,1
            1,2
            5,5
            2,5
            6,5
            1,4
            0,4
            6,4
            1,1
            6,1
            1,0
            0,5
            1,6
            2,0
        """.trimIndent()

        @JvmStatic
        fun part1Data() = listOf(
            arguments(testInput, 22)
        )

        @JvmStatic
        fun part2Data() = listOf(
            arguments(testInput, "6,1")
        )
    }

    private val example = Day18(size = 6, bytes = 12)

    @ParameterizedTest
    @MethodSource("part1Data")
    fun part1Test(input: String, result: Int) {
        assertThat(
            example.part1(input)
        ).isEqualTo(result)
    }

    @ParameterizedTest
    @MethodSource("part2Data")
    fun part2Test(input: String, result: String) {
        assertThat(
            example.part2(input)
        ).isEqualTo(result)
    }
}
