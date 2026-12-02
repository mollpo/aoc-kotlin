import kotlin.math.abs

fun main() {
    val order = listOf('r', 'o', 'y', 'g', 'b', 'v')
    val weights = mapOf('r' to 6, 'v' to 5, 'b' to 4, 'g' to 3, 'y' to 2, 'o' to 1)

    fun part1(input: String): Int {
        var currentPosition = 'r'
        var way = 0

        for (nextPosition in input) {
            val indexCurrentPosition = order.indexOf(currentPosition)
            val indexNextPosition = order.indexOf(nextPosition)

            val calculatedWay = if (indexNextPosition > indexCurrentPosition) {
                indexNextPosition - indexCurrentPosition
            } else {
                abs(order.indexOf(currentPosition) - 6) + order.indexOf(nextPosition)
            }

            way += calculatedWay
            currentPosition = nextPosition
        }
        return way
    }

    fun part2(input: String): String {
        return input.toList()
            .sortedByDescending { weights.getValue(it) }
            .joinToString("")
    }

    val input = readInput("day02")
    
    part1(input.first()).println()
    part1(part2(input.first())).println()
}
