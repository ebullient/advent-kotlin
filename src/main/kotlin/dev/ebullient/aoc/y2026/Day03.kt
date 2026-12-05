package dev.ebullient.aoc.y2026

import dev.ebullient.aoc.Day
import dev.ebullient.aoc.Grid
import dev.ebullient.aoc.Point

class Day03: Day<Grid>() {
    override fun run() {
        val input = readFile("src/main/data/2026/day03.txt")
        println("Day 03, part 1: ${findSquares(input)}")
        println("Day 03, part 2: ${complexSquares(input)}")
    }

    override fun read(input: List<String>): Grid {
        return Grid().build(input)
    }

    fun findSquares(grid: Grid): Int {
        var squares = 0
        val maxR = grid.bounds.row - 1
        val maxC = grid.bounds.col - 1
        grid.walk { point, char ->
            run {
                if (char == '#' && point.row < maxR && point.col < maxC) {
                    for ( i in 1 .. (maxR - point.row)) {
                        val x1 = Point(point.row, point.col + i)
                        val x2 = Point(point.row + i, point.col + i)
                        val x3 = Point(point.row + i, point.col)
                        if (grid[x1] == '#' && grid[x2] == '#' && grid[x3] == '#') {
                            squares++
                        }
                    }
                }
            }
        }

        return squares
    }

    fun complexSquares(grid: Grid): Int {
        var squares = 0
        val maxR = grid.bounds.row - 1
        val maxC = grid.bounds.col - 1
        grid.walk { point, char -> run {
            if (char == '#' && point.row < maxR && point.col < maxC) {
                for ( r in point.row .. maxR) {
                    for (c in point.col .. maxC) {
                        val p1 = Point(r, c)
                        if (p1 == point || grid[p1] != '#') {
                            continue
                        }
                        val dy = p1.row - point.row
                        val dx = p1.col - point.col
                        val p2 = Point(p1.row + dx, p1.col - dy)
                        val p3 = Point(p2.row - dy, p2.col - dx)
                        if (grid[p2] != '#' || grid[p3] != '#' || p3.row <= point.row) {
                            continue
                        }
                        squares++
                    }
                }
            }
        }}
        return squares
    }
}