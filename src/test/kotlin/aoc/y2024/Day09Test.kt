package aoc.y2024

import aoc.PuzzleTest

class Day09Test : PuzzleTest<Long, Long>(Day09) {
    private val testInput = "2333133121414131402"

    init {
        part1(testInput, 1928)
        part2(testInput, 2858)
    }
}
