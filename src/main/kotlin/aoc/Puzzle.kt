package aoc

/**
 * One Advent of Code day. Both parts take the raw puzzle input.
 * The last day of a calendar has only part 1: declare it as `Puzzle<A, Unit>` with `part2 = Unit`.
 */
abstract class Puzzle<A, B>(val year: Int, val day: Int, val title: String) {

    abstract fun part1(input: String): A

    abstract fun part2(input: String): B

    fun run(args: Array<String>) = Runner.run(this, args)

    override fun toString() = "Day $day: $title ($year)"

    companion object {
        /** A Kotlin `object` exposes its instance as INSTANCE; a parameterized day has a no-arg constructor. */
        fun of(cls: Class<*>): Puzzle<*, *> =
            runCatching { cls.getField("INSTANCE").get(null) }
                .getOrElse { cls.getDeclaredConstructor().newInstance() } as Puzzle<*, *>

        fun of(year: Int, day: Int): Puzzle<*, *> = of(Class.forName("aoc.y$year.Day%02d".format(day)))
    }
}
