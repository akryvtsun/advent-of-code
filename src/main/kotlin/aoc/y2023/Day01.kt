package aoc.y2023

import aoc.Puzzle

object Day01 : Puzzle<Int, Int>(2023, 1, "Trebuchet?!") {

    val digiMap = mapOf(
        "zero" to 0,
        "one" to 1,
        "two" to 2,
        "three" to 3,
        "four" to 4,
        "five" to 5,
        "six" to 6,
        "seven" to 7,
        "eight" to 8,
        "nine" to 9,
    )

    override fun part1(input: String): Int {
        return input.lines()
            .map { line ->
                val first = line.first { it.isDigit() }
                val last = line.findLast { it.isDigit() }
                "$first$last"
            }
            .sumOf { it.toInt() }
    }

    override fun part2(input: String): Int {
        return input.lines()
            .sumOf { line ->
                val nums = numbers(line)
                val first = nums.first()
                val last = nums.last()
                first * 10 + last
            }
    }

    private fun numbers(line: String) = buildList {
        for (i in line.indices) {
            if (line[i].isDigit()) {
                add(line[i].digitToInt())
            } else {
                for (e in digiMap.entries) {
                    if (line.startsWith(e.key, i)) {
                        add(e.value)
                        break
                    }
                }
            }
        }
    }
}

fun main(args: Array<String>) = Day01.run(args)
