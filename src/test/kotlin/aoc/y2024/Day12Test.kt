package aoc.y2024

import aoc.PuzzleTest

class Day12Test : PuzzleTest<Long, Long>(Day12) {
    private val map1 = """
        AAAA
        BBCD
        BBCC
        EEEC
    """.trimIndent()

    private val map2 = """
        OOOOO
        OXOXO
        OOOOO
        OXOXO
        OOOOO
    """.trimIndent()

    private val map3 = """
        RRRRIICCFF
        RRRRIICCCF
        VVRRRCCFFF
        VVRCCCJFFF
        VVVVCJJCFE
        VVIVCCJJEE
        VVIIICJJEE
        MIIIIIJJEE
        MIIISIJEEE
        MMMISSJEEE
    """.trimIndent()

    private val map4 = """
        EEEEE
        EXXXX
        EEEEE
        EXXXX
        EEEEE
    """.trimIndent()

    private val map5 = """
        AAAAAA
        AAABBA
        AAABBA
        ABBAAA
        ABBAAA
        AAAAAA
    """.trimIndent()

    init {
        part1(map1, 140)
        part1(map2, 772)
        part1(map3, 1930)
        part2(map1, 80)
        part2(map2, 436)
        part2(map4, 236)
        part2(map5, 368)
        part2(map3, 1206)
    }
}
