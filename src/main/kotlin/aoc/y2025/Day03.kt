package aoc.y2025

import aoc.Puzzle

object Day03 : Puzzle<Int, Long>(2025, 3, "Lobby") {

    private fun banks(input: String) = input.lines()

    override fun part1(input: String) = banks(input).sumOf {
        findMaxJoltage(it, 2).toInt()
    }

    override fun part2(input: String) = banks(input).sumOf {
        findMaxJoltage(it, 12).toLong()
    }

    private tailrec fun findMaxJoltage(bank: String, count: Int, acc: String = ""): String =
        if (count == 1) {
            acc + bank.max()
        } else {
            val window = bank.dropLast(count - 1)
            val maxDigit = window.withIndex().maxBy { it.value }
            findMaxJoltage(bank.drop(maxDigit.index + 1), count - 1, acc + maxDigit.value)
        }
}

fun main(args: Array<String>) = Day03.run(args)
