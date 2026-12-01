fun main() {
    fun part1(input: List<String>): Int {
        val counts = input.groupingBy{it}.eachCount().entries.sortedByDescending {  it.value }
        println(counts)
        val mostCommon = counts.take(3)
        return mostCommon[0].key.toInt() * mostCommon[1].key.toInt() * mostCommon [2].key.toInt()
    }

    fun part2(input: List<String>): Int {
        val counts = input.groupingBy{it}.eachCount().entries.sortedBy{ it.value }
        println(counts)
        val leastCommon = counts.take(3)
        return leastCommon[0].key.toInt() * leastCommon[1].key.toInt() * leastCommon [2].key.toInt()
    }

    val input = readInput("day1")
    part1(input).println()
    part2(input).println()
}
