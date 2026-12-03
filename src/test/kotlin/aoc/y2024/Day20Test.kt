package aoc.y2024

import aoc.PuzzleTest

class Day20Test : PuzzleTest<Int, Int>(Day20()) {
    private val testInput = """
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

    init {
        part1(testInput, 5, using = Day20(minSaving = 20))
        part2(testInput, 41, using = Day20(minSaving = 70))
    }
}
