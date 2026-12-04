package dev.ebullient.aoc.y2025

import dev.ebullient.aoc.Day
import dev.ebullient.aoc.pairs
import kotlin.math.abs

typealias Point = Pair<Long, Long>
typealias PointList = List<Point>
typealias Square = Pair<Point, Point>
typealias SquareArea = Map<Square, Long>

class Day09: Day<PointList>() {
    override fun run() {
        val input = readFile("src/main/data/2025/day09.txt")
        println("Day 09, part 1: ${part1(input)}")
        //println("Day 09, part 2: ${playground.part2(1000)}")
    }

    override fun read(input: List<String>): PointList {
        return input
            .map {
                val (a, b) = it.split(",")
                Pair(a.toLong(), b.toLong())
            }
    }

    fun computeArea(points: PointList): SquareArea {
        val areaMap = mutableMapOf<Square, Long>()

        val squares = points.pairs()
        for (sq in squares) {
            val (a, b) = sq
            val w = abs(b.first - a.first) + 1
            val h = abs(b.second - a.second) + 1
            val area = w * h
            areaMap[sq] = area
        }
        return areaMap as SquareArea
    }

    fun part1(points: PointList): Long {
        val areaMap = computeArea(points)
        return areaMap.values.sortedDescending().first()
    }

}