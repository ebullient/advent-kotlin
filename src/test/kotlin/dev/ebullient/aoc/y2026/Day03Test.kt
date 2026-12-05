package dev.ebullient.aoc.y2026

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class Day03Test {

    @Test
    fun day3test() {
        val day3 = Day03();

        val ex1 = """
            #...#
            .....
            .....
            .....
            #...#
        """.trimIndent()
        var grid = day3.readString(ex1)
        assertThat(day3.findSquares(grid)).isEqualTo(1)

        val ex2 = """
            .#..#
            .....
            .....
            .#..#
            .....
        """.trimIndent()
        grid = day3.readString(ex2)
        assertThat(day3.findSquares(grid)).isEqualTo(1)

        val ex3 = """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
        """.trimIndent()
        grid = day3.readString(ex3)
        assertThat(day3.findSquares(grid)).isEqualTo(1)

        val ex4 = """
            #...#..
            .......
            ..#...#
            .......
            #...#..
            .......
            ..#...#
        """.trimIndent()
        grid = day3.readString(ex4)
        assertThat(day3.findSquares(grid)).isEqualTo(2)

        val ex5 = """
            #####
            #####
            #####
            #####
            #####
        """.trimIndent()
        grid = day3.readString(ex5)
        assertThat(day3.findSquares(grid)).isEqualTo(30)
    }

    @Test
    fun day3test2() {
        val day3 = Day03();

        val ex6 = """
            .#...
            ....#
            .....
            #....
            ...#.
        """.trimIndent()
        var grid = day3.readString(ex6)
        assertThat(day3.complexSquares(grid)).isEqualTo(1)

        val ex7 = """
            ..#..
            .....
            #...#
            .....
            ..#..
        """.trimIndent()
        grid = day3.readString(ex7)
        assertThat(day3.complexSquares(grid)).isEqualTo(1)

        val ex8 = """
            #..#..#
            .......
            .......
            #..#..#
            .......
            .......
            #..#..#
        """.trimIndent()
        grid = day3.readString(ex8)
        assertThat(day3.complexSquares(grid)).isEqualTo(6)

        val ex9 = """
            ..#....
            ....#..
            .#....#
            ...#...
            #....#.
            ..#....
            ....#..
        """.trimIndent()
        grid = day3.readString(ex9)
        assertThat(day3.complexSquares(grid)).isEqualTo(6)

        val ex10 = """
            #######
            #######
            #######
            #######
            #######
            #######
            #######
        """.trimIndent()
        grid = day3.readString(ex10)
        assertThat(day3.complexSquares(grid)).isEqualTo(196)

    }
}