package aoc

abstract class AocDay<T, O>(val input: String) {

    abstract fun solvePart1(): T

    abstract fun solvePart2(): O
}