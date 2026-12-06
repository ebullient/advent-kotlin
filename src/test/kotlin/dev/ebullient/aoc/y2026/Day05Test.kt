package dev.ebullient.aoc.y2026

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class Day05Test {
    val day5 = Day05();

    @Test
    fun day5test() {

        val data = """
            [9] [*9] [/2] [1->9] [oct] [bksp]
        """.trimIndent()
        val buttons = day5.readString(data);

        assertThat(day5.findNumbers(buttons)).isEqualTo(4268)
        assertThat(day5.allNumbers(buttons)).isEqualTo(35332647)
    }

    @Test
    fun testAppend() {
        assertThat(day5.append("0", "[3]")).isEqualTo("3")
        assertThat(day5.append("3", "[3]")).isEqualTo("33")
    }

    @Test
    fun testMultiply() {
        assertThat(day5.multiply("0", "[*11]")).isEqualTo("0")
        assertThat(day5.multiply("123", "[*11]")).isEqualTo("1353")
    }

    @Test
    fun testDivide() {
        assertThat(day5.divide("118", "[/7]")).isEqualTo("16")
        assertThat(day5.divide("16", "[/7]")).isEqualTo("2")
    }

    @Test
    fun testReplace() {
        assertThat(day5.replace("101", "[1->8]")).isEqualTo("808")
        assertThat(day5.replace("0", "[0->8]")).isEqualTo("8")
    }

    @Test
    fun testOct() {
        assertThat(day5.oct("123")).isEqualTo("173")
        assertThat(day5.oct("173")).isEqualTo("255")
    }

    @Test
    fun testBksp() {
        assertThat(day5.bksp("26")).isEqualTo("2")
        assertThat(day5.bksp("2")).isEqualTo("0")
        assertThat(day5.bksp("")).isEqualTo("0")
    }
}