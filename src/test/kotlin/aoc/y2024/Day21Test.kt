package aoc.y2024

import aoc.PuzzleTest
import aoc.y2024.Day21.directionalKeypad
import aoc.y2024.Day21.numericKeypad
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import kotlin.test.assertEquals

class Day21Test : PuzzleTest<Int, Long>(Day21) {
    companion object {
        @JvmStatic
        fun paths() = listOf(
            Arguments.of("029A", "<vA<AA>>^AvAA<^A>A<v<A>>^AvA^A<vA>^A<v<A>^A>AAvA^A<v<A>A>^AAAvA<^A>A"),
            Arguments.of("980A", "<v<A>>^AAAvA^A<vA<AA>>^AvAA<^A>A<v<A>A>^AAAvA<^A>A<vA>^A<A>A"),
            Arguments.of("179A", "<v<A>>^A<vA<A>>^AAvAA<^A>A<v<A>>^AAvA^A<vA>^AA<A>A<v<A>A>^AAAvA<^A>A"),
            Arguments.of("456A", "<v<A>>^AA<vA<A>>^AAvAA<^A>A<vA>^A<A>A<vA>^A<A>A<v<A>A>^AAvA<^A>A"),
            Arguments.of("379A", "<v<A>>^AvA^A<vA<AA>>^AAvA<^A>AAvA^A<vA>^AA<A>A<v<A>A>^AAAvA<^A>A"),
        )
    }

    private val testInput = """
        029A
        980A
        179A
        456A
        379A
    """.trimIndent()

    init {
        part1(testInput, 126384)
    }

    @Test
    fun `should successfully find path for 029A`() {
        val path1 = "<A^A>^^AvvvA"
        assertEquals(
            path1.length,   // 12
            Day21.keypadPaths(setOf("029A"), numericKeypad).first().length)

        val path2 = "v<<A>>^A<A>AvA<^AA>A<vAAA>^A"
        assertEquals(
            path2.length,   // 28
            Day21.keypadPaths(setOf(path1), directionalKeypad).first().length)

        val path3 = "<vA<AA>>^AvAA<^A>A<v<A>>^AvA^A<vA>^A<v<A>^A>AAvA^A<v<A>A>^AAAvA<^A>A"
        assertEquals(
            path3.length,   // 68
            Day21.keypadPaths(setOf(path2), directionalKeypad).first().length)
    }

    @ParameterizedTest
    @MethodSource("paths")
    fun `should successfully find shortest path`(code: String, path: String) {
        assertEquals(path.length, Day21.shortestPath(code).length)
    }
}
