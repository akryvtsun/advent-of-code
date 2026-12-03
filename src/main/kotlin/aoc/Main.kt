package aoc

/**
 * Runs one day on its real input from `data/<year>/dayNN.txt`.
 *
 * Usage: `<year> <day> [1|2|both]`, e.g. `mvn -q compile exec:java -Dexec.args="2025 1"`.
 */
fun main(args: Array<String>) {
    require(args.size in 2..3) { "Usage: <year> <day> [1|2|both]" }
    val (year, day) = args
    val cls = Class.forName("aoc.y$year.Day%02d".format(day.toInt()))
    // a Kotlin `object` exposes its instance as INSTANCE; a parameterized day has a no-arg constructor
    val puzzle = runCatching { cls.getField("INSTANCE").get(null) }
        .getOrElse { cls.getDeclaredConstructor().newInstance() } as Puzzle<*, *>
    puzzle.run(args.drop(2).toTypedArray())
}
