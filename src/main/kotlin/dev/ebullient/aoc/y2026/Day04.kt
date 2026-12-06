package dev.ebullient.aoc.y2026

import dev.ebullient.aoc.Day

class Day04 : Day<List<String>>() {
    override fun run() {
        val input = readFile("src/main/data/2026/day04.txt")
        println("Day 4 Part 1: ${requiredInstructions(input)}")
        val combined = input.joinToString("")
        println("Day 4 Part 2: ${instructionCount(combined)}")
    }

    override fun read(input: List<String>): List<String> {
        return input.filter(String::isNotBlank)
    }

    fun requiredInstructions(barcodes: List<String>): Int {
        return barcodes.sumOf { instructionCount(it) }
    }

    fun instructionCount(barcode: String): Int {
        val max = barcode.length
        for (k in 1 until max) {
            val pattern = CharArray(k)
            for (i in 0 until max) {
                if (barcode[i] != '?') {
                    if (pattern[i % k] == '\u0000') {
                        pattern[i % k] = barcode[i]
                    } else if (barcode[i] != pattern[i % k]) {
                        break
                    }
                }
                if (i == barcode.length - 1) {
                    return k
                }
            }
        }
        return max
    }
}