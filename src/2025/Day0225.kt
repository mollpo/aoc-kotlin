package `2025`

import println
import readInput

fun main() {
    fun part1(input: String): Long {
        val ranges = input.split(",")

        var invalidIdCounter = 0L

        for (range in ranges) {
            val (first, last) = range.split("-")

            for (i in first.toLong()..last.toLong()) {
                val id = i.toString()
                if (id.length % 2 == 0) {
                    val mid = id.length / 2

                    val first = id.take(mid)
                    val second = id.drop(mid)

                    if (first == second) {
                        println("SEQUENCE FOUND $i")
                        invalidIdCounter += i
                    }
                }
            }
        }
        return invalidIdCounter
    }

    fun part2(input: String): Long {
        val ranges = input.split(",")

        var invalidIdCounter = 0L

        for (range in ranges) {
            val (first, last) = range.split("-")

            for (i in first.toLong()..last.toLong()) {
                var currentSequence = ""
                val id = i.toString()
                for ((index, j) in id.withIndex()) {
                    if (currentSequence.length > id.length / 2) break
                    if (currentSequence.isNotEmpty() && currentSequence == id.substring(
                            index,
                            index + currentSequence.length
                        )
                    ) {
                        if (id.length % currentSequence.length == 0) {
                            val chunked = id.chunked(currentSequence.length)
                            if (chunked.all { it == chunked[0] }) {
                                println("SEQUENCE FOUND: $id")
                                invalidIdCounter += i
                                break
                            }
                        }
                    }
                    currentSequence += j
                }
            }
        }
        return invalidIdCounter
    }


    // Read the input from the `src/Day01.txt` file.
    val input = readInput("/2025/day02")
    //part1(input.first()).println()
    part2(input.first()).println()
}
