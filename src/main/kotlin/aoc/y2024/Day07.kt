package aoc.y2024

import aoc.Puzzle

typealias LongOp = (Long, Long) -> Long

object Day07 : Puzzle<Long, Long>(2024, 7, "Bridge Repair") {

    data class Equation(val test: Long, val nums: List<Long>)

    fun transform(input: String): List<Equation> {
        return input.lines()
            .map { line ->
                val test = line.substringBefore(':').toLong()
                val nums = line.substringAfter(": ").split(" ").map { it.toLong() }
                Equation(test, nums)
            }
    }


    override fun part1(input: String) = solve(input, listOf(Long::plus, Long::times))

    fun concat(arg1: Long, arg2: Long) = "$arg1$arg2".toLong()

    override fun part2(input: String) = solve(input, listOf(Long::plus, Long::times, ::concat))

    fun solve(input: String, ops: List<LongOp>) = transform(input)
        .filter { isTrue(it, ops) }
        .sumOf { it.test }

    private fun isTrue(equation: Equation, ops: List<LongOp>): Boolean {
        val opsPermutations = generateOps(equation.nums.size - 1, ops)
        return opsPermutations.any { operations ->
            equation.nums.reduceIndexed { index, acc, value ->
                operations[index - 1](acc, value)
            } == equation.test
        }
    }

    private fun generateOps(size: Int, ops: List<LongOp>): Sequence<List<LongOp>> = sequence {
        for (operation in ops) {
            if (size == 1) {
                yield(listOf(operation))
            } else {
                for (permutation in generateOps(size - 1, ops)) {
                    yield(listOf(operation) + permutation)
                }
            }
        }
    }
}

fun main(args: Array<String>) = Day07.run(args)
