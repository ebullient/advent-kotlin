package dev.ebullient.aoc.y2025

import dev.ebullient.aoc.Day
import dev.ebullient.aoc.pairs

class Day08: Day<Day08.PlaygroundBoxes>() {
    override fun run() {
        val playground = readFile("src/main/data/2025/day08.txt")
        println(playground)
        playground.findCircuits(1000)
        println("Day 08, part 1: ${playground.part1(3)}")
        println("Day 08, part 2: ${playground.part2(1000)}")
    }

    override fun read(input: List<String>): PlaygroundBoxes {
        val boxes = input
            .map { line -> line.trim() }
            .filter(String::isNotEmpty)
            .map { line -> line.split(",") }
            .map { list -> JunctionBox(list) }

        return PlaygroundBoxes(boxes).build()
    }

    class PlaygroundBoxes(val boxes: List<JunctionBox>) {
        val allPairs = mutableListOf<CircuitPair>()
        val parent = boxes.associateWith { it }.toMutableMap()
        val circuitSize = boxes.associateWith { 1 }.toMutableMap()

        fun build(): PlaygroundBoxes {
            val pairs = boxes.pairs()
            for(pair in pairs) {
                val circuitPair = CircuitPair(pair)
                allPairs.add(circuitPair)
            }
            allPairs.sortBy { c -> c.distance }
            return this
        }

        fun find(box: JunctionBox): JunctionBox {
            if (parent[box] != box) {
                parent[box] = find(parent[box]!!)
            }
            return parent[box]!!
        }

        fun union(pair: Pair<JunctionBox, JunctionBox>): Boolean {
            val root1 = find(pair.first)
            val root2 = find(pair.second)

            if (root1 == root2) {
                return false  // Already in same set
            }

            // Merge: make root2 point to root1
            // Add root2's circuit size to root1's circuit size
            parent[root2] = root1
            circuitSize[root1] = circuitSize[root1]!! + circuitSize[root2]!!
            circuitSize.remove(root2)

            return true  // Successfully merged
        }

        fun findCircuits(take: Int) {
            for(cp in allPairs.take(take)) {
                union(cp.pair)
            }
        }

        fun reduceCircuits(drop: Int): CircuitPair? {
            for(cp in allPairs.drop(drop)) {
                union(cp.pair)
                if (circuitSize.size == 1) {
                    return cp
                }
            }
            return null
        }

        fun part1(take: Int): Long {
            val circuitSizes = boxes
                    .filter { parent[it] == it }
                    .map { circuitSize[it]!! }
                    .sortedDescending()
            println("Number of circuits: ${circuitSizes.size}")
            println("Circuit sizes: $circuitSizes")

            return circuitSizes.take(take)
                .map(Int::toLong)
                .reduce(Long::times)
        }

        fun part2(drop: Int): Long {
            var lastPair = reduceCircuits(drop)!!.pair
            return lastPair.first.x.toLong() * lastPair.second.x.toLong()
        }

        override fun toString(): String {
            return "PlaygroundBoxes(allPairs=$allPairs)"
        }
    }

    class CircuitPair(val pair: Pair<JunctionBox, JunctionBox>, val distance: Double) {
        constructor(pair: Pair<JunctionBox, JunctionBox>) : this(
            pair,
            calculateDistance(pair)
        )

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (javaClass != other?.javaClass) return false

            other as CircuitPair

            if (distance != other.distance) return false
            // Check if pairs match in either order
            if (pair != other.pair &&
                !(pair.first == other.pair.second && pair.second == other.pair.first)) {
                return false
            }

            return true
        }

        override fun hashCode(): Int {
            var result = distance.hashCode()
            // Use a commutative operation so (A,B) and (B,A) have the same hash
            result = 31 * result + (pair.first.hashCode() + pair.second.hashCode())
            return result
        }

        override fun toString(): String {
            return "CircuitPair(" +
                    "pair=$pair, " +
                    "distance=$distance" +
                    ")"
        }

        companion object {
            fun calculateDistance(pair: Pair<JunctionBox, JunctionBox>): Double {
                val dx = (pair.second.x - pair.first.x).toLong()
                val dy = (pair.second.y - pair.first.y).toLong()
                val dz = (pair.second.z - pair.first.z).toLong()
                return kotlin.math.sqrt((dx * dx + dy * dy + dz * dz).toDouble())
            }
        }
    }

    data class JunctionBox(val x: Int, val y: Int, val z: Int) {
        constructor(parts: List<String>) : this( parts[0].toInt(), parts[1].toInt(), parts[2].toInt())

        override fun toString(): String {
            return "JunctionBox($x, $y, $z)"
        }
    }
}