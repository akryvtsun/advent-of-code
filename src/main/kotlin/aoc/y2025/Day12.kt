package aoc.y2025

import aoc.Puzzle

object Day12 : Puzzle<Int, Unit>(2025, 12, "Christmas Tree Farm") {

    data class Figure(val pattern: List<String>)
    data class Area(val wide: Int, val height: Int, val set: List<Int>)

    fun getFigures(data: List<String>) =
        data.map {
            Figure(it.split("\n").drop(1))
        }

    fun getAreas(data: String) =
        data.split("\n").map {
            val (wide, long) = it.substringBefore(": ").split('x').map(String::toInt)
            val set = it.substringAfter(": ").split(' ').map(String::toInt)
            Area(wide, long, set)
        }


    fun Area.canBeFilled(figures: List<Figure>): Boolean =
        this.wide * this.height >= this.set.mapIndexed { idx, count ->
            count * figures[idx].pattern.sumOf { it.count { it == '#' } }
        }.sum()

    override fun part1(input: String): Int {
        val data = input.split("\n\n")
        val figures = getFigures(data.dropLast(1))
        val areas = getAreas(data.last())
        return areas.count {
            println("area: $it")
            val result = it.canBeFilled(figures)
            println("... can be filled = $result")
            result
        }
    }

    override fun part2(input: String) = Unit
}

fun main(args: Array<String>) = Day12.run(args)
