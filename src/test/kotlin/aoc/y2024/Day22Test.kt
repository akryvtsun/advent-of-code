package aoc.y2024

import aoc.PuzzleTest
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class Day22Test : PuzzleTest<Long, Long>(Day22) {
    private val testInput1 = """
        1
        10
        100
        2024
    """.trimIndent()

    private val testInput2 = """
        1
        2
        3
        2024
    """.trimIndent()

    init {
        part1(testInput1, 37327623)
        part2(testInput2, 23)
    }

    @Test
    fun `should successfully gen 10 secret numbers`() {
        var num = 123L
        val secrets = List(10) {
            num = Day22.nextSecret(num)
            num
        }
        assertEquals(
            listOf<Long>(
                15887950, 16495136, 527345, 704524, 1553684,
                12683156, 11100544, 12249484, 7753432, 5908254),
            secrets
        )
    }
}
