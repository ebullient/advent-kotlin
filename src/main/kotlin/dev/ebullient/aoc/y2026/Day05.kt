package dev.ebullient.aoc.y2026

import dev.ebullient.aoc.Day

class Day05: Day<List<String>>() {
    override fun run() {
        val input = readFile("src/main/data/2026/day05.txt")
        println("Day 5 Part 1: ${findNumbers(input)}")
        println("Day 5 Part 2: ${allNumbers(input)}")
    }

    override fun read(input: List<String>): List<String> {
        return when (input.isEmpty()) {
            true -> input
            false -> input[0].split(" ")
        }
    }

    fun findNumbers(buttons: List<String>): Int {
        val numbers = mutableSetOf<Int>()

        for (b in buttons) {
            val bValue = press("0", b)
            numbers.add(Integer.parseInt(bValue)) // single press
            for (b1 in buttons) {
                val b1value = press(bValue, b1)
                numbers.add(Integer.parseInt(b1value))
                for (b2 in buttons) {
                    val b2value = press(b1value, b2)
                    numbers.add(Integer.parseInt(b2value))
                }
            }
        }

        return numbers.sum()
    }

    fun allNumbers(buttons: List<String>): Int {
        val numbers = mutableSetOf<Int>()
        tryButtons("0", buttons, numbers)
        return numbers.sum()
    }

    fun tryButtons(input: String, buttons: List<String>, numbers: MutableSet<Int>) {
        for (b in buttons) {
            val x = press(input, b)
            if (x.length > 4) {
                continue
            }
            val result = Integer.parseInt(x)
            if (numbers.add(result)) {
                tryButtons(x, buttons, numbers)
            }
        }
    }

    fun press(input: String, button: String): String {
        if (button == "[oct]") {
            return oct(input)
        }
        if (button == "[bksp]") {
            return bksp(input)
        }
        if (button.startsWith("[*")) {
            return multiply(input, button)
        }
        if (button.startsWith("[/")) {
            return divide(input, button)
        }
        if (button.contains("->")) {
            return replace(input, button)
        }
        return append(input, button)
    }

    fun append(input: String, value: String): String {
        val n = value.replace(Regex("\\[(\\d+)]"), "$1")
        return when (input) {
            "" -> n
            "0" -> n
            else -> input + n
        }
    }

    fun multiply(input: String, value: String): String {
        val i = Integer.parseInt(input)
        val n = Integer.parseInt(value.replace(Regex("\\[\\*(\\d+)]"), "$1"))
        return (i * n).toString()
    }

    fun divide(input: String, value: String): String {
        val i = Integer.parseInt(input)
        val n = Integer.parseInt(value.replace(Regex("\\[/(\\d+)]"), "$1"))
        return (i / n).toString()
    }

    fun replace(input: String, value: String): String {
        val a = value.replace(Regex("\\[(\\d+).*]"), "$1")
        val b = value.replace(Regex("\\[.*->(\\d+)]"), "$1")
        return input.replace(a, b)
    }

    fun oct(input: String): String {
        val i = Integer.parseInt(input)
        return i.toString(8)
    }

    fun bksp(input: String): String {
        return when (input.length) {
            0 -> "0"
            1 -> "0"
            else -> input.dropLast(1)
        }
    }
}