package dev.ebullient.aoc.y2025

import dev.ebullient.aoc.Day
import dev.ebullient.aoc.y2025.Day06.Problems

class Day06 : Day<Problems>() {
    val data = """\s*\d+.*""".toRegex()
    val spaces = """\s+""".toRegex()

    override fun run() {
        val input = readFile("src/main/data/2025/day06.txt")
        println("Day 06, part 1: ${solve(input.humanProblems)}")
        println("Day 06, part 2: ${solve(input.cephalopodProblems)}")
    }

    fun split(input: String): List<String> {
        return input.split(spaces)
            .filter(String::isNotEmpty)
    }

    override fun read(input: List<String>): Problems {
        // Left to right, absorb spaces
        val humanProblems = mutableListOf<Problem>()
        val lToR = split(input.first())
            .map { mutableListOf(it.toLong()) }
        for (line in input.drop(1)) {
            if (line.matches(data)) {
                split(line).forEachIndexed { index, s ->
                    lToR[index].add(s.toLong())
                }
            } else {
                split(line).forEachIndexed { index, s ->
                    humanProblems.add(Problem(lToR[index], s))
                }
            }
        }

        val max = input.map { it.length }.max()
        val paddedInput = input.map { it.padEnd(max, ' ')}

        // right to left in columns
        val cephalopodProblems = mutableListOf<Problem>()
        val operators = paddedInput.last()
        val height = paddedInput.size - 1

        var rToL = mutableListOf<Long>()
        for (i in operators.lastIndex downTo 0) {
            var value = ""
            for (j in 0 until height) {
                value += paddedInput[j][i]
            }
            if (value.isBlank()) {
                continue;
            }
            val op = operators[i]
            rToL.add(value.trim().toLong())
            if (!op.isWhitespace()) {
                cephalopodProblems.add(Problem(rToL, op.toString()))
                rToL = mutableListOf()
            }
        }
        return Problems(humanProblems, cephalopodProblems)
    }

    fun solve(problems: List<Problem>): Long {
        return problems.map { solve(it) }.sum()
    }

    fun solve(problem: Problem): Long {
        return when(problem.operator) {
            "*" -> {
                return problem.data.fold(1L, Long::times)
            }
            "+" -> {
                return problem.data.sum()
            }
            else -> return 0
        }
    }

    class Problems(val humanProblems: List<Problem>, val cephalopodProblems: List<Problem>) {}

    class Problem(val data: List<Long>, val operator: String) {
        override fun toString(): String {
            return "Problem(" +
                    "data=$data, " +
                    "operator='$operator'" +
                    ")"
        }
    }
}