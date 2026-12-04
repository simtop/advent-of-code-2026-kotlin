fun main() {
    fun part1(input: List<String>): Int {
        return input
            .filter { line -> line.isNotBlank() }
            .sumOf { barcode -> minimumInstructions(barcode.trim()) }
    }

    fun part2(input: List<String>): Int {
        val singleBarcode = input.joinToString("") { line -> line.trim() }
        return minimumInstructions(singleBarcode)
    }

    check(minimumInstructions("rgbrgbrgbr") == 3)
    check(minimumInstructions("?rv") == 2)
    check(minimumInstructions("o??v???y") == 5)
    check(minimumInstructions("??bg?v??") == 4)
    check(minimumInstructions("??b?????") == 1)
    check(minimumInstructions("???") == 1)

    val part1Example = listOf(
        "rgbrgbrgbr",
        "?rv",
        "o??v???y",
        "??bg?v??",
        "??b?????",
        "???",
    )
    check(part1(part1Example) == 16)

    val part2Example = listOf(
        "rro??",
        "?g",
        "?g???",
        "??r?????",
        "??g?",
        "??",
        "yy?v?o",
        "???v",
        "b?g??",
        "?y??v?or",
        "????r?o",
        "??",
        "?????",
        "?r??v?r",
    )
    check(part2(part2Example) == 16)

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
        var expectedColor: Char? = null

        for (index in slot until barcode.length step period) {
            val currentColor = barcode[index]
            if (currentColor == '?') continue

            if (expectedColor == null) {
                expectedColor = currentColor
            } else if (currentColor != expectedColor) {
                return false
            }
        }
    }
    return true
}
