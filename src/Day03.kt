fun main() {
    fun part1(input: List<String>): Int {
        var amountOfSquares = 0
        for ((rowIndex, row) in input.withIndex()) {
            for ((index, point) in row.withIndex()) {
                if (point == '#') {
                    var steps = 1
                    for (range in index + 1..<row.length) {
                        if (row[range] == '#' && input.size > rowIndex + steps && input[rowIndex + steps][index] == '#' && input[rowIndex + steps][range] == '#') {
                            println("SQUARE FOUND")
                            ++amountOfSquares
                        }
                        ++steps
                    }
                }
            }
        }
        return amountOfSquares
    }


    fun part2(input: List<String>): Int {
        var amountOfSquares = 0
        for ((rowIndex, row) in input.withIndex()) {
            for ((index, point) in row.withIndex()) {
                if (point == '#') {
                    var steps = 1
                    for (range in index + 1..<row.length) {
                        for (tilt in 0..index) {
                            if (input.size > rowIndex + steps + tilt &&
                                input[rowIndex + tilt][range] == '#' &&
                                input[rowIndex + steps][index - tilt] == '#' &&
                                input[rowIndex + steps + tilt][range - tilt] == '#'
                            ) {
                                println("SQUARE FOUND")
                                ++amountOfSquares
                            }
                        }
                        ++steps
                    }
                }
            }
        }
        return amountOfSquares
    }

    val input = readInput("day03")
    part1(input).println()
    part2(input).println()
}
