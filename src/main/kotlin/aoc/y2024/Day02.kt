package aoc.y2024

import aoc.Puzzle
import kotlin.math.abs
import kotlin.math.sign

object Day02 : Puzzle<Int, Int>(2024, 2, "Red-Nosed Reports") {

    private fun transform(input: String) =
        input.lines()
            .map { it.split(" ").map(String::toInt) }

    override fun part1(input: String): Int {
        val paths = transform(input)
        return paths.count { isSafe(it) }
    }

    private fun isSafe(path: List<Int>): Boolean {
        return path
            .zipWithNext()
            .map { it.second - it.first }
            .zipWithNext()
            .all { isSafeStep(it.first) && haveSameSign(it.first, it.second) && isSafeStep(it.second) }
    }

    private fun haveSameSign(first: Int, second: Int) = first.sign == second.sign

    private fun isSafeStep(step: Int) = abs(step) in 1..3

    override fun part2(input: String): Int {
        val paths = transform(input)
        return paths.count { isSafe2(it) }
    }

    private fun isSafe2(path: List<Int>): Boolean {
        if (!isSafe(path)) {
            val mpath = path.toMutableList()
            for (i in path.indices) {
                val v = mpath.removeAt(i)
                if (isSafe(mpath)) return true
                mpath.add(i, v)
            }
            return false
        }
        else
            return true
    }
}

fun main(args: Array<String>) = Day02.run(args)
