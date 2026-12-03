package aoc

import java.io.File

class TaskData(
    private val year: Int,
    private val task: Int,
) {
    fun asString() = getFile().readText()
    fun asLines() = getFile().readLines()

    private fun getFile() =
        File("data/$year/day${String.format("%02d", task)}.txt")
}