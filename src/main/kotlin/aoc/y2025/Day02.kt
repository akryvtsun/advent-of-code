package aoc.y2025

import aoc.Puzzle

object Day02 : Puzzle<Long, Long>(2025, 2, "Gift Shop") {

    override fun part1(input: String): Long {
        fun isInvalid(n: Long): Boolean {
            val s = n.toString()
            if (s.length % 2 == 0) {
                val popolam = s.length / 2
                val first = s.take(popolam)
                val second = s.drop(popolam)
                return first == second
            }
            return false
        }

        return input.split(",")
            .sumOf {
                val (from, to) = it.split("-").map(String::toLong)
                (from..to).sumOf { if (isInvalid(it)) it else 0 }
            }
    }

    override fun part2(input: String): Long {
        fun isInvalid(n: Long): Boolean {
            val s = n.toString()
            for (i in 2..(s.length)) {
                if (s.length % i == 0) {
                    val len = s.length / i
                    if (s.chunked(len).distinct().size == 1) return true
                }
            }
            return false
        }

        return input.split(",")
            .sumOf {
                val (from, to) = it.split("-").map(String::toLong)
                (from..to).sumOf { if (isInvalid(it)) it else 0 }
            }
    }
}

fun main(args: Array<String>) = Day02.run(args)
