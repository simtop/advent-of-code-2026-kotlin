fun main() {
    fun multiplyTopIdsByFrequency(input: List<String>, mostCommon: Boolean): Int {
        val ids = parseIds(input)
        val frequencyById = ids.groupingBy { id -> id }.eachCount()

        val sortedIds = if (mostCommon) {
            frequencyById.keys.sortedByDescending { id -> frequencyById[id] }
        } else {
            frequencyById.keys.sortedBy { id -> frequencyById[id] }
        }

        val (first, second, third) = sortedIds
        return first * second * third
    }

    fun part1(input: List<String>): Int =
        multiplyTopIdsByFrequency(input, mostCommon = true)

    fun part2(input: List<String>): Int =
        multiplyTopIdsByFrequency(input, mostCommon = false)

    val testInput = readInput("Day01_test")
    println("Test input lines: $testInput")
    check(part1(testInput) == 186276)
    check(part2(testInput) == 193050)
    println("Check passed!")

    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}