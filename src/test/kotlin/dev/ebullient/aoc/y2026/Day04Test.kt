package dev.ebullient.aoc.y2026

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class Day04Test {

    @Test
    fun day4test() {
        val day4 = Day04();
        
        val data = """
            rgbrgbrgbr
            ?rv
            o??v???y
            ??bg?v??
            ??b?????
            ???
        """.trimIndent()

        val barcodes = day4.readString(data);
        assertThat(day4.instructionCount(barcodes[0])).isEqualTo(3)
        assertThat(day4.instructionCount(barcodes[1])).isEqualTo(2)
        assertThat(day4.instructionCount(barcodes[2])).isEqualTo(5)
        assertThat(day4.instructionCount(barcodes[3])).isEqualTo(4)
        assertThat(day4.instructionCount(barcodes[4])).isEqualTo(1)
        assertThat(day4.instructionCount(barcodes[5])).isEqualTo(1)

        assertThat(day4.requiredInstructions(barcodes)).isEqualTo(16)
    }
}