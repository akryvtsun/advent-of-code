package aoc

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DynamicContainer
import org.junit.jupiter.api.DynamicContainer.dynamicContainer
import org.junit.jupiter.api.DynamicTest.dynamicTest
import org.junit.jupiter.api.TestFactory

/**
 * Base class for a day's tests: register examples with [part1] / [part2] in an `init` block,
 * the checks are generated. The class is shown as the puzzle title (see [PuzzleDisplayNames]).
 */
abstract class PuzzleTest<A, B>(private val puzzle: Puzzle<A, B>) {

    private class Example(val input: String, val expected: Any?, val solve: (String) -> Any?)

    private val part1 = mutableListOf<Example>()
    private val part2 = mutableListOf<Example>()

    /** Expects [expected] from part 1; [using] replaces the test's puzzle (e.g. other parameters). */
    protected fun part1(input: String, expected: A, using: Puzzle<A, *> = puzzle) {
        part1 += Example(input, expected, using::part1)
    }

    /** Expects [expected] from part 2; [using] replaces the test's puzzle (e.g. other parameters). */
    protected fun part2(input: String, expected: B, using: Puzzle<*, B> = puzzle) {
        part2 += Example(input, expected, using::part2)
    }

    @TestFactory
    fun examples(): List<DynamicContainer> = listOfNotNull(
        container("Part 1", part1),
        container("Part 2", part2),
    )

    private fun container(name: String, examples: List<Example>) =
        examples.takeIf { it.isNotEmpty() }?.let {
            dynamicContainer(name, it.mapIndexed { i, ex ->
                dynamicTest("Example ${i + 1}") {
                    assertThat(ex.solve(ex.input)).isEqualTo(ex.expected)
                }
            })
        }
}
