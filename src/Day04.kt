fun main() {
    fun part1(input: List<String>): Int {
        return input
            .filter { line -> line.isNotBlank() }
            .sumOf { barcode -> minimumInstructions(barcode.trim()) }
    }

    fun part2(input: List<String>): Int {
        return 0
    }

    check(minimumInstructions("rgbrgbrgbr") == 3)
    check(minimumInstructions("?rv") == 2)
    check(minimumInstructions("o??v???y") == 5)
    check(minimumInstructions("??bg?v??") == 4)
    check(minimumInstructions("??b?????") == 1)
    check(minimumInstructions("???") == 1)

    val testInput = listOf(
        "rgbrgbrgbr",
        "?rv",
        "o??v???y",
        "??bg?v??",
        "??b?????",
        "???",
    )
    check(part1(testInput) == 16)

    val input = readInput("Day04")
    part1(input).println()
    part2(input).println()
}

private fun minimumInstructions(barcode: String): Int =
    (1..barcode.length).first { period ->
        canRepeatWithPeriod(barcode, period)
    }

private fun canRepeatWithPeriod(barcode: String, period: Int): Boolean {
    for (slot in 0 until period) {
        val knownColorsInSlot = (slot until barcode.length step period)
            .map { index -> barcode[index] }
            .filter { color -> color != '?' }

        if (knownColorsInSlot.distinct().size > 1) {
            return false
        }
    }
    return true
}
