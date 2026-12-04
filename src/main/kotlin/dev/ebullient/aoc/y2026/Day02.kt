package dev.ebullient.aoc.y2026

import dev.ebullient.aoc.Day

class Day02: Day<String>() {
    val sortOrder = "rvbgyo"

    override fun run() {
        val instructions = readFile("src/main/data/2026/day02.txt")
        println("Day 02, part 1: ${walk(instructions)}")
        println("Day 02, part 2: ${stretch(instructions)}")
    }

    override fun read(input: List<String>): String {
        return when (input.isEmpty()) {
            true -> ""
            false -> input[0]
        }
    }

    fun next(c: Char): Char {
       return when (c) {
           'r' -> 'o'
           'o' -> 'y'
           'y' -> 'g'
           'g' -> 'b'
           'b' -> 'v'
           'v' -> 'r'
           else -> throw IllegalArgumentException("Unknown instruction")
       }
    }

    fun walk(program: String): Int {
        var steps = 0
        var current = 'r'

        for(c in program) {
            if ( c == current ) {
                steps += 6
            } else {
                do {
                    current = next(current)
                    steps += 1
                } while (current != c)
            }
        }
        return steps
    }

    fun stretch(program: String): Int {
        val sorted = program.split("")
            .sortedBy { sortOrder.indexOf(it) }
            .joinToString("")
        return walk(sorted)
    }
}