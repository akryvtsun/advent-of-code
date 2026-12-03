package aoc.y2024

import aoc.Puzzle
import java.util.BitSet

object Day23 : Puzzle<Int, String>(2024, 23, "LAN Party") {

    fun transform(input: String): List<Pair<String, String>> {
        return input.lines()
            .map { link ->
                val (left, right) = link.split("-")
                left to right
            }
    }

    fun MutableMap<String, MutableSet<String>>.addPair(p: Pair<String, String>) {
        computeIfAbsent(p.first) { mutableSetOf() }.add(p.second)
        computeIfAbsent(p.second) { mutableSetOf() }.add(p.first)
    }

    override fun part1(input: String): Int {
        val links = transform(input)
        // build model
        val model = mutableMapOf<String, MutableSet<String>>()
        links.forEach { model.addPair(it) }
        // find 't'-triples
        return model.keys
            .flatMap { first ->
                val set = model[first]!!
                set
                    .flatMap { second ->
                        val record = model[second]!!
                        (set - second)
                            .filter { third -> record.contains(third) }
                            .map { third -> setOf(first, second, third) }
                    }
            }
            .toSet()
            .count { triple -> triple.any { it.startsWith('t') } }
    }

    override fun part2(input: String): String {
        val links = transform(input)
        // build model
        val model = mutableMapOf<String, MutableSet<String>>()
        links.forEach { model.addPair(it) }

        // find max party
        var maxParty = emptySet<String>()

        model.entries.forEach {
            val set = (it.value + it.key).toList()
            (1..<(1L shl set.size)).forEach { combination ->
                val party = mutableSetOf<String>()
                val bits = BitSet.valueOf(longArrayOf(combination))
                for (i in set.indices) {
                    if (bits.get(i)) {
                        party += set[i]
                    }
                }

                fun allLinked(party: Set<String>): Boolean {

                    fun connectedWithRestOfParty(host: String, rest: Set<String>) = rest.all { host in model[it]!! }

                    return party.all { connectedWithRestOfParty(it, party - it) }
                }

                if (allLinked(party)) {
                    if (maxParty.size < party.size) {
                        maxParty = party
                    }
                }
            }
        }

        // create party password
        return maxParty.sorted().joinToString(separator = ",")
    }

}

fun main(args: Array<String>) = Day23.run(args)
