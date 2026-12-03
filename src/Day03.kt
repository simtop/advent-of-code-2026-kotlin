fun main() {
    fun part1(input: List<String>): Int {
        val grid = input.filter { line -> line.isNotBlank() }
        return countTreeSquares(grid)
    }

    fun part2(input: List<String>): Int {
        return 0
    }

    check(
        part1(
            listOf(
                "#...#",
                ".....",
                ".....",
                ".....",
                "#...#",
            )
        ) == 1
    )
    check(
        part1(
            listOf(
                "#.#.#",
                ".....",
                "#.#.#",
                ".....",
                "#.#.#",
            )
        ) == 5
    )
    check(
        part1(
            listOf(
                "#####",
                "#####",
                "#####",
                "#####",
                "#####",
            )
        ) == 30
    )

    val input = readInput("Day03")
    part1(input).println()
    part2(input).println()
}

private fun countTreeSquares(grid: List<String>): Int {
    if (grid.isEmpty()) return 0

    val height = grid.size
    val width = grid[0].length
    var squareCount = 0

    for (row in 0 until height) {
        for (col in 0 until width) {
            if (grid[row][col] != '#') continue

            val maxSideLength = minOf(height - 1 - row, width - 1 - col)
            for (side in 1..maxSideLength) {
                val hasTopRight = grid[row][col + side] == '#'
                val hasBottomLeft = grid[row + side][col] == '#'
                val hasBottomRight = grid[row + side][col + side] == '#'

                if (hasTopRight && hasBottomLeft && hasBottomRight) {
                    squareCount++
                }
            }
        }
    }

    return squareCount
}
