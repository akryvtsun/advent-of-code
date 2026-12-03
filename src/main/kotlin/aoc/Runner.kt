package aoc

object Runner {

    fun run(puzzle: Puzzle<*, *>, args: Array<String>) {
        require(args.size <= 1) { "Expected at most one argument: 1, 2, or both" }
        val part = args.firstOrNull() ?: "both"
        require(part in setOf("1", "2", "both")) { "Unknown puzzle part: $part" }

        val input = Input.read(puzzle.year, puzzle.day)
        println("Day ${puzzle.day}: ${puzzle.title} (${puzzle.year})")
        if (part == "1" || part == "both") println("Part 1: ${puzzle.part1(input)}")
        if (part == "2" || part == "both") {
            val answer = puzzle.part2(input)
            if (answer != Unit) println("Part 2: $answer")
        }
    }
}
