package aoc.y2023

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import kotlin.test.Test

@DisplayName("Day 1: Trebuchet?!")
class Day01Test {

    @Nested
    @DisplayName("Part 1")
    inner class Part1 {
        val input = """
            1abc2
            pqr3stu8vwx
            a1b2c3d4e5f
            treb7uchet
        """.trimIndent()

        @Test
        fun `Matches example`() {
            assertThat(
                Day01.part1(input)
            ).isEqualTo(142)
        }
    }

    @Nested
    @DisplayName("Part 2")
    inner class Part2 {
        val input = """
            two1nine
            eightwothree
            abcone2threexyz
            xtwone3four
            4nineeightseven2
            zoneight234
            7pqrstsixteen
        """.trimIndent()

        @Test
        fun `Matches example`() {
            assertThat(
                Day01.part2(input)
            ).isEqualTo(281)
        }
    }
}