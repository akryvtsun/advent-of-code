package aoc

import java.nio.file.Files
import java.nio.file.Path

object Input {

    private val root: Path by lazy {
        System.getProperty("aoc.root")
            ?.let { Path.of(it).toAbsolutePath().normalize() }
            ?: generateSequence(Path.of("").toAbsolutePath().normalize()) { it.parent }
                .firstOrNull { Files.isRegularFile(it.resolve("pom.xml")) }
            ?: throw IllegalStateException("Cannot find repository root; set -Daoc.root=<path>")
    }

    fun read(year: Int, day: Int): String =
        Files.readString(root.resolve("data/$year/day%02d.txt".format(day))).trimEnd('\n', '\r')
}
