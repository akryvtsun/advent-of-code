package aoc.y2025

import aoc.PuzzleTest

class Day11Test : PuzzleTest<Int, Long>(Day11) {
    private val testInput1 = """
        aaa: you hhh
        you: bbb ccc
        bbb: ddd eee
        ccc: ddd eee fff
        ddd: ggg
        eee: out
        fff: out
        ggg: out
        hhh: ccc fff iii
        iii: out
    """.trimIndent()

    private val testInput2 = """
        svr: aaa bbb
        aaa: fft
        fft: ccc
        bbb: tty
        tty: ccc
        ccc: ddd eee
        ddd: hub
        hub: fff
        eee: dac
        dac: fff
        fff: ggg hhh
        ggg: out
        hhh: out
    """.trimIndent()

    init {
        part1(testInput1, 5)
        part2(testInput2, 2)
    }
}
