package dev.ebullient.aoc.y2025

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class Day06Test {
    @Test
    fun test() {

        var input = """
          123 328  51 64 
           45 64  387 23 
            6 98  215 314
          *   +   *   +  
        """.trimIndent()

        val day06 = Day06()
        val problems = day06.readString(input)
        assertThat(day06.solve(problems.humanProblems)).isEqualTo(4277556)
        assertThat(day06.solve(problems.cephalopodProblems)).isEqualTo(3263827)
    }
}