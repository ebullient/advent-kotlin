package dev.ebullient.aoc.y2026

import dev.ebullient.aoc.Day
import dev.ebullient.aoc.Point

class Day06 : Day<Map<Int, Day06.Light>>() {
    override fun run() {
        val input = readFile("src/main/data/2026/day06.txt")
        val map = mapLights(input)
        println("Day 6 Part 1: ${findCenter(map)}")
        plotLights(map)
        println("Day 6 Part 2: ${transformPosition(map)}")
    }

    fun getOrCreateLight(input: String, lights: MutableMap<Int, Light>): Light {
        val id = Integer.parseInt(input)
        return lights.getOrPut(id) { Light(id) }
    }

    override fun read(input: List<String>): Map<Int, Light> {
        val lights = mutableMapOf<Int, Light>()
        for (line in input) {
            if (line.isEmpty()) continue
            val light = getOrCreateLight(line.substringBefore("-"), lights)
            val links = line.substringAfter("-").split(",")
            for (link in links) {
                val next = getOrCreateLight(link, lights)
                light.links.add(next)
                next.links.add(light)
            }
        }
        return lights
    }

    fun findCenter(map: LightMap): Int {
        val target = map.fromA.getValue(map.B.id)
        return map.fromA.entries
            .filter { it.value == target }
            .filter { it.value == map.fromB[it.key] }
            .map { it.key }
            .first()
    }

    fun plotLights(map: LightMap) {
        val side = map.fromA.getValue(map.B.id)
        for (light in map.lights.values) {
            val dA = map.fromA.getValue(light.id)
            val dB = map.fromB.getValue(light.id)
            val r = (dA + dB - side)/2
            val c = dA - r
            light.point = Point(r, c)
        }
    }

    fun transformPosition(map: LightMap): Point {
        val light1 = Point(47, 30)
        val light2 = Point(29, 59)
        val light3 = Point(56, 35)

        for (orient in orientations) {
            val orient1 = orient(map.lights[1]!!.point!!)
            val dr = light1.row - orient1.row
            val dc = light1.col - orient1.col

            val orient2 = orient(map.lights[2]!!.point!!)
            if (orient2.row + dr == light2.row && orient2.col + dc == light2.col) {
                val orient3 = orient(map.lights[3]!!.point!!)
                if (orient3.row + dr == light3.row && orient3.col + dc == light3.col) {
                    val orient2026 = orient(map.lights[2026]!!.point!!)
                    return Point(orient2026.row + dr, orient2026.col + dc)
                }
            }
        }
        throw IllegalStateException("not found")
    }

    fun mapLights(lights: Map<Int, Light>): LightMap {
        val corners = findCorners(lights)
        if (corners.size != 4) {
            throw IllegalStateException("This graph is not right")
        }
        val d1 = bfs(corners[0])
        val cornersByDistance = corners.drop(1).sortedBy { d1.getValue(it.id) }

        val d2 = bfs(cornersByDistance[0]) // find other diagonal
        return LightMap(
            lights, corners, corners[0], d1, cornersByDistance[0], d2
        )
    }

    fun findCorners(lights: Map<Int, Light>): List<Light> {
        return lights.values.filter { it.links.size == 2 }
    }

    fun bfs(light: Light): Map<Int, Int> {
        val visited = mutableMapOf<Int, Int>()
        val queue = ArrayDeque<Light>()

        queue.add(light)
        visited[light.id] = 0

        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()
            for (link in current.links) {
                if (!visited.contains(link.id)) {
                    visited[link.id] = visited.getOrDefault(current.id, 0) + 1
                    queue.add(link)
                }
            }
        }
        return visited
    }

    data class LightMap(
        val lights: Map<Int, Light>,
        val corners: List<Light>,
        val A: Light,
        val fromA: Map<Int, Int>,
        val B: Light,
        val fromB: Map<Int, Int>
    ) {

    }

    data class Light(val id: Int) {
        var links = mutableSetOf<Light>()
        var point: Point? = null
    }

    fun printLights(lights: Collection<Light>) {
        for (light in lights.sortedBy { it.id }) {
            println("${light.id} (${light.point})")
        }
    }

    typealias Orientation = (Point) -> Point

    val orientations: List<Orientation> = listOf(
        { p -> Point( p.col,  p.row) },
        { p -> Point( p.col, -p.row) },
        { p -> Point(-p.col,  p.row) },
        { p -> Point(-p.col, -p.row) },
        { p -> Point( p.row,  p.col) },
        { p -> Point( p.row, -p.col) },
        { p -> Point(-p.row,  p.col) },
        { p -> Point(-p.row, -p.col) },
    )
}