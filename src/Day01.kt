fun main() {
    fun part1(input: List<String>): Int {
        val ids = parseIds(input)
        val frequencyById = ids.groupingBy { id -> id }.eachCount()

        val (first, second, third) = frequencyById.keys
            .sortedByDescending { id -> frequencyById[id] }

        return first * second * third
    }

    fun part2(input: List<String>): Int {
        return 0
    }

    val testInput = readInput("Day01_test")
    println("Test input lines: $testInput")
    check(part1(testInput) == 186276)
    println("Check passed!")

    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}