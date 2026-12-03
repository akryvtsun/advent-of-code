package aoc.y2024

import aoc.Puzzle

object Day08 : Puzzle<Int, Int>(2024, 8, "Resonant Collinearity") {

    data class Position(val y: Int, val x: Int) {
        operator fun plus(pos: Position) = Position(y + pos.y, x + pos.x)
        operator fun minus(pos: Position) = Position(y - pos.y, x - pos.x)
    }

    data class Antenna(val pos: Position, val type: Char)

    data class Data(val height: Int, val width: Int, val antennas: List<Antenna>)

    fun transform(input: String): Data {
        val lines = input.split("\n")
        val height = lines.size
        val width = lines.first().length
        val antennas = lines.flatMapIndexed { i, line ->
            val lineList = mutableListOf<Antenna>()
            for (j in line.indices) {
                if (line[j] != '.') {
                    lineList += Antenna(Position(i, j), line[j])
                }
            }
            lineList
        }
        return Data(height, width, antennas)
    }

    private operator fun Data.contains(pos: Position) =
        pos.y in 0 until height &&
                pos.x in 0 until width

    override fun part1(input: String): Int {
        val data = transform(input)
        return data.antennas.groupBy { it.type }
            .map { it.value }
            .flatMap { findAntinodes(it) }
            .filter { it in data }
            .distinct()
            .count()
    }

    private fun findAntinodes(antennas: List<Antenna>): List<Position> {
        val antinodes = mutableListOf<Position>()
        for (i in 0 until antennas.size - 1) {
            for (j in i + 1 until antennas.size) {
                val a = antennas[i]
                val b = antennas[j]
                antinodes.add(point1(a.pos, b.pos))
                antinodes.add(point2(a.pos, b.pos))
            }
        }
        return antinodes
    }

    private fun point1(a: Position, b: Position): Position {
        val delta = a - b
        return a + delta
    }

    private fun point2(a: Position, b: Position): Position {
        val delta = a - b
        return b - delta
    }

    override fun part2(input: String): Int {
        val data = transform(input)

        fun genPoints1(a: Position, b: Position): List<Position> {
            val positions = mutableListOf<Position>()
            val delta = a - b
            var curPos = a
            do {
                positions.add(curPos)
                curPos += delta
            } while (curPos in data)
            return positions
        }

        fun genPoints2(a: Position, b: Position): List<Position> {
            val positions = mutableListOf<Position>()
            val delta = a - b
            var curPos = b
            do {
                positions.add(curPos)
                curPos -= delta
            } while (curPos in data)
            return positions
        }

        fun findAntinodes(antennas: List<Antenna>): List<Position> {
            val antinodes = mutableListOf<Position>()
            for (i in 0 until antennas.size - 1) {
                for (j in i + 1 until antennas.size) {
                    val a = antennas[i]
                    val b = antennas[j]
                    antinodes.addAll(genPoints1(a.pos, b.pos))
                    antinodes.addAll(genPoints2(a.pos, b.pos))
                }
            }
            return antinodes
        }

        return data.antennas.groupBy { it.type }
            .map { it.value }
            .flatMap { findAntinodes(it) }
            .distinct()
            .count()
    }
}

fun main(args: Array<String>) = Day08.run(args)
