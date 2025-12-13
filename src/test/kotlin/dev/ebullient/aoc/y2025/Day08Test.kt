package dev.ebullient.aoc.y2025

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class Day08Test {

    @Test
    fun test() {
        val day08 = Day08()

        val input = """
            162,817,812
            57,618,57
            906,360,560
            592,479,940
            352,342,300
            466,668,158
            542,29,236
            431,825,988
            739,650,466
            52,470,668
            216,146,977
            819,987,18
            117,168,530
            805,96,715
            346,949,466
            970,615,88
            941,993,340
            862,61,35
            984,92,344
            425,690,689
        """.trimIndent()

        val playground = day08.readString(input)
        println(playground)

        val box1 = Day08.JunctionBox(162,817,812)
        val box2 = Day08.JunctionBox(425,690,689)
        val circuitPair = Day08.CircuitPair(Pair(box1, box2))
        assertThat(playground.allPairs.first()).isEqualTo(circuitPair)
        playground.findCircuits(10)

        assertThat(playground.part1(3)).isEqualTo(40)
        assertThat(playground.part2(10)).isEqualTo(25272)
    }
}