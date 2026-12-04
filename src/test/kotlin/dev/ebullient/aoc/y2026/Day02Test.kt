package dev.ebullient.aoc.y2026

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class Day02Test {

    @Test
    fun day2test1() {
        val day2 = Day02();

        assertThat(day2.walk("obbvb")).isEqualTo(16)
        assertThat(day2.walk("roygbv")).isEqualTo(11)
        assertThat(day2.walk("vbgyor")).isEqualTo(30)
        assertThat(day2.walk("vvvvvv")).isEqualTo(35)

        assertThat(day2.stretch("rybryb")).isEqualTo(32)
        assertThat(day2.stretch("vrvbvg")).isEqualTo(33)
        assertThat(day2.stretch("groovyyoyo")).isEqualTo(55)
        assertThat(day2.stretch("roygbvroygbvroygbv")).isEqualTo(103)
    }
}