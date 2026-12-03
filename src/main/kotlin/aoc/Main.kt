package aoc

/**
 * Runs one day on its real input from `data/<year>/dayNN.txt`.
 *
 * Usage: `<year> <day> [1|2|both]`, e.g. `mvn -q compile exec:java -Dexec.args="2025 1"`.
 */
fun main(args: Array<String>) {
    require(args.size in 2..3) { "Usage: <year> <day> [1|2|both]" }
    val (year, day) = args
    Puzzle.of(year.toInt(), day.toInt()).run(args.drop(2).toTypedArray())
}
