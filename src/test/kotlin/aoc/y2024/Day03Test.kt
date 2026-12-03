package aoc.y2024

import aoc.PuzzleTest

class Day03Test : PuzzleTest<Int, Int>(Day03) {

    init {
        part1("mul(4*, mul(6,9!, ?(12,34),", 0)
        part1("mul ( 2 , 4 )", 0)
        part1("xmul(2,4)%&mul[3,7]!@^do_not_mul(5,5)+mul(32,64]then(mul(11,8)mul(8,5))", 161)
        part2("xmul(2,4)&mul[3,7]!^don't()_mul(5,5)+mul(32,64](mul(11,8)undo()?mul(8,5))", 48)
    }
}
