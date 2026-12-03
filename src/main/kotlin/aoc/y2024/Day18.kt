package aoc.y2024

import aoc.Puzzle
import java.util.PriorityQueue
import kotlin.math.absoluteValue

/** Coordinates range from 0 to [size]; part 1 simulates the first [bytes] bytes (the example uses 6 and 12). */
class Day18(
    val size: Int = 70,
    val bytes: Int = 1024,
) : Puzzle<Int, String>(2024, 18, "RAM Run") {

    enum class Direction(val delta: Point) {
        UP(Point(-1, 0)),
        RIGHT(Point(0, 1)),
        DOWN(Point(1, 0)),
        LEFT(Point(0, -1));
    }

    fun transform(input: String): List<Point> {
        return input.lines().map { line ->
            val (x, y) = line.split(',')
            Point(y.toInt(), x.toInt())
        }
    }

    private val height get() = size + 1
    private val width get() = size + 1

    override fun part1(input: String): Int {
        val brokenCells = transform(input).take(bytes).toSet()
        val begin = Point(0, 0)
        val end = Point(height-1, width-1)

        val pq = PriorityQueue<List<Point>>(compareBy { it.size })
        pq.add(listOf(begin))
        val visited = mutableSetOf(begin)
        while (true) {
            val curPath = pq.remove()
            val curPos = curPath.last()
            if (curPos == end) return curPath.size-1

            Direction.entries
                .map { curPos + it.delta }
                .filter { it.y in 0..<height && it.x in 0..<width }
                .filter { it !in brokenCells }
                .filter { it !in visited }
                .forEach { pq.add(curPath + it); visited += it }
        }
    }

    override fun part2(input: String): String {
        val fallen = transform(input)
        val begin = Point(0, 0)
        val end = Point(height-1, width-1)

        fun isExitReachable(brokenCells: Set<Point>): Boolean {
            val pq = PriorityQueue<List<Point>>(compareBy { it.size })
            pq.add(listOf(begin))
            val visited = mutableSetOf(begin)
            while (true) {
                val curPath = pq.poll()
                if (curPath == null) return false
                val curPos = curPath.last()
                if (curPos == end) return true

                Direction.entries
                    .map { curPos + it.delta }
                    .filter { it.y in 0..<height && it.x in 0..<width }
                    .filter { it !in brokenCells }
                    .filter { it !in visited }
                    .forEach { pq.add(curPath + it); visited += it }
            }
        }

        return (1..fallen.size)
            .map(fallen::take)
            .binarySearch {
                if (isExitReachable(it.toSet())) -1 else 1
            }
            .let { fallen[it.absoluteValue - 1] }
            .let { (y, x) -> "$x,$y" }
    }
}

fun main(args: Array<String>) = Day18().run(args)
