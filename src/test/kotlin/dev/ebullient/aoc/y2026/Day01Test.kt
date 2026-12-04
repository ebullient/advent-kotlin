package dev.ebullient.aoc.y2026

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class Day01Test {

    @Test
    fun day1test() {
        val day1 = Day01();
        
        val data = """
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
        """.trimIndent()

        val idList = day1.readString(data)
        val sifted = day1.sift(idList)
        var result = day1.part1(sifted)
        assertThat(result).isEqualTo(186276)
        result = day1.part2(sifted)
        assertThat(result).isEqualTo(193050)
    }
}