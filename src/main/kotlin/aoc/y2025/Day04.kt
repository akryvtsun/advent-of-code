package aoc.y2025

import aoc.Puzzle

object Day04 : Puzzle<Int, Int>(2025, 4, "Printing Department") {

    fun Surface.rolls() = findAll('@')

    fun Set<Point>.isAccessible(candidate: Point, area: Surface): Boolean {
        val places = sequence {
            for (y in candidate.y - 1..candidate.y + 1) {
                for (x in candidate.x - 1..candidate.x + 1) {
                    val neighbor = Point(y, x)
                    if (neighbor in area)
                        yield(neighbor)
                }
            }
        }
        return places.count { it in this } - 1 < 4
    }

    override fun part1(input: String): Int {
        val area = Surface(input.lines())
        val rolls = area.rolls()
        return rolls.count { rolls.isAccessible(it, area) }
    }

    override fun part2(input: String): Int {
        val area = Surface(input.lines())
        tailrec fun count(rolls: Set<Point>, acc: Int = 0): Int {
            val accessible = rolls.filter { rolls.isAccessible(it, area) }.toSet()
            return if (accessible.isEmpty()) {
                acc
            } else {
                count(rolls - accessible, acc + accessible.size)
            }
        }

        return count(area.rolls())
    }
}

fun main(args: Array<String>) = Day04.run(args)
