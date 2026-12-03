package aoc.y2019

import aoc.Puzzle
import kotlin.math.floor

object Day01 : Puzzle<Int, Int>(2019, 1, "The Tyranny of the Rocket Equation") {

    private fun masses(input: String) = input.lines().map(String::toInt)

    fun fuel(mass: Int) = floor(mass / 3.0).toInt() - 2

    override fun part1(input: String): Int {
        return masses(input).sumOf { fuel(it) }
    }

    override fun part2(input: String): Int {
        fun mass(v: Int): Int {
            val m = fuel(v)
            if (m <= 0) return 0
            return m + mass(m)
        }

        return masses(input).sumOf { mass(it) }
    }
}

fun main(args: Array<String>) = Day01.run(args)
