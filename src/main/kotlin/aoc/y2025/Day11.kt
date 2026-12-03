package aoc.y2025

import aoc.Puzzle

object Day11 : Puzzle<Int, Long>(2025, 11, "Reactor") {

    private fun graph(input: String) = input.lines()
        .associate { line ->
            line.split(": ").let { it[0] to it[1].split(" ") }
        }

    override fun part1(input: String): Int {
        val graph = graph(input)
        var count = 0

        val init = "you"
        val state = ArrayDeque(listOf(init))

        while (state.isNotEmpty()) {
            val current = state.removeFirst()   // BFS. For DFS *.removeLast() is needed
            if (current == "out") {
                count++
                continue
            }
            val next = graph[current]!!
            state += next
        }

        return count
    }

    // part 2 path points
    const val START = "svr"
    const val POINT1 = "dac"
    const val POINT2 = "fft"
    const val END = "out"

    override fun part2(input: String): Long {
        val graph = graph(input)

        data class Path(val start: String, val notPass: Set<String>, val end: String)

        val memo = mutableMapOf<Path, Long>()

        fun track(state: Path): Long {
            if (state.start == state.end) return 1
            if (state.start in state.notPass) return 0

            val next = graph[state.start]!!
            return next.sumOf {
                val newState = Path(it, state.notPass, state.end)
                memo.getOrPut(newState) { track(newState) }
            }
        }

        val part1 =
            track(Path(start = START, notPass = setOf(POINT2, END), end = POINT1)) *
                    track(Path(start = POINT1, notPass = setOf(START, END), end = POINT2)) *
                    track(Path(start = POINT2, notPass = setOf(START, POINT1), end = END))

        val part2 =
            track(Path(start = START, notPass = setOf(POINT1, END), end = POINT2)) *
                    track(Path(start = POINT2, notPass = setOf(START, END), end = POINT1)) *
                    track(Path(start = POINT1, notPass = setOf(START, POINT2), end = END))

        return part1 + part2
    }
}

fun main(args: Array<String>) = Day11.run(args)
