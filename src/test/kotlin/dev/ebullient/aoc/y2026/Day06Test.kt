package dev.ebullient.aoc.y2026

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class Day06Test {

    @Test
    fun day6test() {
        val day6 = Day06();

        val data = """
            7-8
            6-9,8
            1-4,6
            5-7,6,2
            9-2,4
            3-1
            8-3
        """.trimIndent()
        val lights = day6.readString(data)
        val map = day6.mapLights(lights)
        assertThat(day6.findCenter(map)).isEqualTo(6)
        day6.plotLights(map)
    }
}