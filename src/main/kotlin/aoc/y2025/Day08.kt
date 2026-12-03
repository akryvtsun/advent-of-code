package aoc.y2025

import aoc.Puzzle
import kotlin.math.pow
import kotlin.math.sqrt

/** Part 1 connects the [pairs] closest pairs of junction boxes (the example uses 10). */
class Day08(
    val pairs: Int = 1000,
) : Puzzle<Int, Long>(2025, 8, "Playground") {

    data class Point3d(val x: Int, val y: Int, val z: Int) {
        // not Manhattan distance!
        fun distanceTo(other: Point3d): Double =
            sqrt(
                (x - other.x).toDouble().pow(2) +
                        (y - other.y).toDouble().pow(2) +
                        (z - other.z).toDouble().pow(2)
            )
    }

    private fun boxes(input: String) = input.lines()
        .map {
            val (x, y, z) = it.split(",").map(String::toInt)
            Point3d(x, y, z)
        }

    // generate boxes pairs sorted by distance
    private fun distances(boxes: List<Point3d>) = boxes.pairs()
            .sortedBy { (b1, b2) -> b1.distanceTo(b2) }

    private fun mergeCircuits(boxes: List<Point3d>, distances: Sequence<Pair<Point3d, Point3d>>): Pair<List<Set<Point3d>>, Pair<Point3d, Point3d>?> {
        val circuits = boxes.map { setOf(it) }.toMutableList()
        var lastPair: Pair<Point3d, Point3d>? = null
        for (pair in distances) {
            val mergedCircuit = mutableSetOf<Point3d>()

            fun process(box: Point3d) {
                val oldCircuit = circuits.firstOrNull { box in it }
                oldCircuit?.let {
                    circuits.remove(it)
                    mergedCircuit.addAll(it)
                }
            }

            process(pair.first)
            process(pair.second)

            if (mergedCircuit.isNotEmpty()) circuits.add(mergedCircuit)

            if (circuits.size == 1 && lastPair == null) {
                lastPair = pair
            }
        }
        return circuits to lastPair
    }

    override fun part1(input: String): Int {
        val boxes = boxes(input)
        val limited = distances(boxes).take(pairs)

        val (circuits, _) = mergeCircuits(boxes, limited)

        val max3circuits = circuits.sortedByDescending { it.size }.take(3)
        return max3circuits.fold(1) { acc, i -> acc * i.size }
    }

    override fun part2(input: String): Long {
        val boxes = boxes(input)
        val (_, lastPair) = mergeCircuits(boxes, distances(boxes))
        return lastPair!!.first.x.toLong() * lastPair.second.x.toLong()
    }
}

fun main(args: Array<String>) = Day08().run(args)
