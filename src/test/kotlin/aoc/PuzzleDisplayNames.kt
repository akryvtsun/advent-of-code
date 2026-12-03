package aoc

import org.junit.jupiter.api.DisplayNameGenerator

/** Shows a [PuzzleTest] class as its puzzle, e.g. "Day 1: Secret Entrance (2025)". */
class PuzzleDisplayNames : DisplayNameGenerator.Standard() {

    override fun generateDisplayNameForClass(testClass: Class<*>): String =
        if (PuzzleTest::class.java.isAssignableFrom(testClass))
            runCatching { Puzzle.of(Class.forName(testClass.name.removeSuffix("Test"))).toString() }
                .getOrElse { super.generateDisplayNameForClass(testClass) }
        else super.generateDisplayNameForClass(testClass)
}
