package aoc.y2024

import aoc.PuzzleTest
import aoc.y2024.Day10.getScore
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class Day10Test : PuzzleTest<Int, Int>(Day10) {
    private val testInput = """
        89010123
        78121874
        87430965
        96549874
        45678903
        32019012
        01329801
        10456732
    """.trimIndent()

    init {
        part1(testInput, 36)
        part2(testInput, 81)
    }

    @Test
    fun `check score function`() {
        val input = """
            ...0...
            ...1...
            ...2...
            6543456
            7.....7
            8.....8
            9.....9
        """.trimIndent()
        val data = Day10.transform(input)
        assertThat(data.getScore(Day10.Point(0, 3)))
            .isEqualTo(2)
    }

    @Test
    fun `check score function 2`() {
        val input = """
            ..90..9
            ...1.98
            ...2..7
            6543456
            765.987
            876....
            987....
        """.trimIndent()
        val data = Day10.transform(input)
        assertThat(data.getScore(Day10.Point(0, 3)))
            .isEqualTo(4)
    }

    @Test
    fun `check score function 3`() {
        val input = """
            10..9..
            2...8..
            3...7..
            4567654
            ...8..3
            ...9..2
            .....01
        """.trimIndent()
        val data = Day10.transform(input)
        assertThat(data.getScore(Day10.Point(0, 1)))
            .isEqualTo(1)
        assertThat(data.getScore(Day10.Point(6, 5)))
            .isEqualTo(2)
    }
}
