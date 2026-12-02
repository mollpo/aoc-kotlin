import kotlin.math.abs

fun main() {
    fun handleRight(current: Int, parsedNumber:  Int) : Int {
       return (current + parsedNumber) % 100
    }

    fun handleLeft( current: Int, parsedNumber: Int) : Int {
      return (current-parsedNumber).mod(100)
    }

    fun part1(input: List<String>): Int {
        var currentValue = 50
        var countZero =0

        for(line in input) {
            var direction = line.first()
            var parsedNumber = line.drop(1).toInt()

            when(direction) {
                'R' -> {
                    currentValue =handleRight(currentValue, parsedNumber)
                    println(currentValue)
                    if (currentValue == 0) countZero++
                }
                'L' -> {
                    currentValue = handleLeft(currentValue, parsedNumber)
                    println(currentValue)
                    if (currentValue== 0) countZero++
                }
            }
        }
        return countZero
    }

    fun part2(input: List<String>): Int {
        var currentValue = 50
        var countZero =0

        for(line in input) {
            var direction = line.first()
            var parsedNumber = line.drop(1).toInt()

            when(direction) {
                'R' -> {
                    val tempValue = currentValue + parsedNumber
                    val overZero = (tempValue) / 100
                    currentValue = (tempValue) % 100
                    println(currentValue)
                    countZero += overZero
                }
                'L' -> {
                    val tempValue = currentValue - parsedNumber
                    val overZero = ((100 - currentValue) % 100 + parsedNumber) / 100
                    currentValue = handleLeft(currentValue, parsedNumber)
                    println(currentValue)
                    countZero += overZero
                }
            }
        }
        return countZero
    }

    // Test if implementation meets criteria from the description, like:
//    check(part1(listOf("test_input")) == 1)
//
//    // Or read a large test input from the `src/Day01_test.txt` file:
//    val testInput = readInput("Day01_test")
//    check(part1(testInput) == 1)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("2025/day01")
    println(input)
    part1(input).println()
    part2(input).println()
}
