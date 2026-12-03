package aoc.y2024

import aoc.PuzzleTest

class Day17Test : PuzzleTest<String, Long>(Day17) {
    private val testInput1 = """
        Register A: 729
        Register B: 0
        Register C: 0
        
        Program: 0,1,5,4,3,0
    """.trimIndent()

    private val testInput2 = """
        Register A: 117440
        Register B: 0
        Register C: 0
        
        Program: 0,3,5,4,3,0
    """.trimIndent()

    private val caseInput2 = """
        Register A: 10
        Register B: 0
        Register C: 0
        
        Program: 5,0,5,1,5,4
    """.trimIndent()

    private val caseInput3 = """
        Register A: 2024
        Register B: 0
        Register C: 0
        
        Program: 0,1,5,4,3,0
    """.trimIndent()

    private val part2Input = """
        Register A: -1
        Register B: -1
        Register C: -1
        
        Program: 0,3,5,4,3,0
    """.trimIndent()

    init {
        part1(testInput1, "4,6,3,5,6,3,5,2,1,0")
        part1(testInput2, "0,3,5,4,3,0")
        part1(caseInput2, "0,1,2")
        part1(caseInput3, "4,2,5,6,7,7,7,7,3,1,0")
        part2(part2Input, 117440)
    }
}
