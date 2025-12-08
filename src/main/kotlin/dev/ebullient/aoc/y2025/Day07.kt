package dev.ebullient.aoc.y2025

import dev.ebullient.aoc.Day
import dev.ebullient.aoc.Grid
import dev.ebullient.aoc.Point

class Day07: Day<Day07.Manifold>() {

    override fun run() {
        val input = readFile("src/main/data/2025/day07.txt")
        val path = findPath(input)
        println("Day 07, part 1: ${path.splits.size}")
        println("Day 07, part 2: ${findTimelines(input, path)}")
    }

    override fun read(input: List<String>): Manifold {
        return Manifold().build(input)
    }

     fun findPath(manifold: Manifold): Path {
        val path = Path()
        countSplits(manifold, path, manifold.start)
        manifold.draw('.')
        return path
    }

    fun countSplits(manifold: Manifold, path: Path, current: Point) {
        var next = current
        while (manifold.inbounds(next)) {
            if (!path.visited.add(next)) {
                break // something else walking this path
            }
            if (manifold[next] == '^') {
                if (path.splits.add(next)) {
                    manifold[next.e()] = '|'
                    manifold[next.w()] = '|'
                    countSplits(manifold, path, next.e())
                    countSplits(manifold, path, next.w())
                }
                break
            } else if (manifold[next] != 'S') {
                manifold[next] = '|'
            }
            next = next.s()
        }
    }

    fun findTimelines(manifold: Manifold, path: Path): Long {
        val count = LongArray(manifold.bounds.col)
        count[manifold.start.col] = 1

        for(r in 0..manifold.bounds.row) {
            for (c in 0..manifold.bounds.col) {
                val pt = Point(r, c)
                val ch = manifold[pt]
                if (ch == '^') {
                    // split and beam ends
                    count[c+1] += count[c]
                    count[c-1] += count[c]
                    count[c] = 0
                }
            }
        }
        return count.sum()
    }

    class Path {
        val visited = mutableSetOf<Point>()
        val splits = mutableSetOf<Point>()
    }

    class Manifold: Grid() {
        lateinit var start: Point

        override fun previsit(p: Point, v: Char): Boolean {
            if (v == 'S') {
                start = p
            }
            return v != '.'
        }

        override fun build(input: List<String>): Manifold {
            return super.build(input) as Manifold
        }
    }
}