package aoc.y2024

import aoc.Puzzle

typealias Lock = List<Int>
typealias Key = List<Int>

object Day25 : Puzzle<Int, Unit>(2024, 25, "Code Chronicle") {

    private fun getSignature(block: String): List<Int> {
        val signature = mutableListOf<Int>()
        val lines = block.lines()
        for (x in 0 until lines.first().length) {
            var count = 0
            for (y in 1 .. 5) {
                if (lines[y][x] == '#') count++
            }
            signature += count
        }
        return signature
    }

    fun transform(input: String): Pair<List<Lock>, List<Key>> {
        val blocks = input.split("\n\n")

        val (lBlocks, kBlocks) = blocks.partition { it[0] == '#' }
        val locks = lBlocks.map(::getSignature)
        val keys = kBlocks.map(::getSignature)

        return locks to keys
    }

    private fun match(key: Key, lock: Lock): Boolean {
        return (key zip lock).all { (keyPin, lockPin) -> keyPin + lockPin <= 5 }
    }

    override fun part1(input: String): Int {
        val (locks, keys) = transform(input)
        return locks.sumOf { l -> keys.count { k -> match(k, l) } }
    }

    override fun part2(input: String) = Unit
}

fun main(args: Array<String>) = Day25.run(args)
