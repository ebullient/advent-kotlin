package dev.ebullient.aoc.y2025

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class Day09Test {

    @Test
    fun test() {
        val day09 = Day09()

        val input = day09.readString("""
            7,1
            11,1
            11,7
            9,7
            9,5
            2,5
            2,3
            7,3
        """.trimIndent())

        val areaMap = day09.computeArea(input)
        println(areaMap)
        assertThat(day09.part1(input)).isEqualTo(50)
    }
}