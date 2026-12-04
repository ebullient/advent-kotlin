package dev.ebullient.aoc.y2026

import dev.ebullient.aoc.Day

class Day01: Day<List<Int>>() {
    override fun run() {
        val binIds = readFile("src/main/data/2026/day01.txt")
        val sifted = sift(binIds)
        println("Day 01, part 1: ${part1(sifted)}")
        println("Day 01, part 2: ${part2(sifted)}")
    }

    override fun read(input: List<String>): List<Int> {
        return input
            .filter(String::isNotBlank)
            .map { it.toInt() }
            .toList()
    }

    fun part1(sifted: Map<Int, Int>): Int {
        return sifted.entries
            .sortedByDescending { it.value }
            .map { it.key }
            .take(3)
            .reduce { a, b -> a * b }
    }

    fun part2(sifted: Map<Int, Int>): Int {
        return sifted.entries
            .sortedBy { it.value }
            .map { it.key }
            .take(3)
            .reduce { a, b -> a * b }
    }

    fun sift(binIds: List<Int>): Map<Int, Int> {
        val result = HashMap<Int, Int>();
        for(id in binIds) {
            result.compute(id) { _, value ->
                (value ?: 0) + 1
            }
        }
        return result
    }
}