fun main() {
    fun part1(input: List<String>): Int {
        val grid = input.filter { line -> line.isNotBlank() }
        return countTreeSquares(grid)
    }

    fun part2(input: List<String>): Int {
        val grid = input.filter { line -> line.isNotBlank() }
        return countAllRotatedSquares(grid)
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

    check(
        part2(
            listOf(
                ".#...",
                "....#",
                ".....",
                "#....",
                "...#.",
            )
        ) == 1
    )
    check(
        part2(
            listOf(
                "#..#..#",
                ".......",
                ".......",
                "#..#..#",
                ".......",
                ".......",
                "#..#..#",
            )
        ) == 6
    )
    check(
        part2(
            listOf(
                "#.###",
                ".##.#",
                "##.##",
                ".#.#.",
                ".##.#",
            )
        ) == 5
    )
    check(
        part2(
            listOf(
                "#######",
                "#######",
                "#######",
                "#######",
                "#######",
                "#######",
                "#######",
            )
        ) == 196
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

private data class Point(val row: Int, val col: Int) {
    operator fun minus(other: Point) = Vector(row - other.row, col - other.col)
    operator fun plus(vector: Vector) = Point(row + vector.dRow, col + vector.dCol)
}

private data class Vector(val dRow: Int, val dCol: Int) {
    fun rotatedClockwise() = Vector(dCol, -dRow)
}

private fun List<String>.hasTreeAt(point: Point): Boolean =
    getOrNull(point.row)?.getOrNull(point.col) == '#'

private fun countAllRotatedSquares(grid: List<String>): Int {
    var squareCount = 0

    for (topRow in grid.indices) {
        for (topCol in grid[topRow].indices) {
            val topCorner = Point(topRow, topCol)
            if (!grid.hasTreeAt(topCorner)) continue

            for (rightRow in topRow until grid.size) {
                for (rightCol in (topCol + 1) until grid[rightRow].length) {
                    val rightCorner = Point(rightRow, rightCol)
                    if (!grid.hasTreeAt(rightCorner)) continue

                    val topEdge = rightCorner - topCorner
                    val sideEdge = topEdge.rotatedClockwise()

                    val bottomCorner = rightCorner + sideEdge
                    val leftCorner = topCorner + sideEdge

                    if (grid.hasTreeAt(bottomCorner) && grid.hasTreeAt(leftCorner)) {
                        squareCount++
                    }
                }
            }
        }
    }

    return squareCount
}

