private const val WAYPOINT_CYCLE = "roygbv"

fun main() {
    fun part1(input: List<String>): Int {
        val program = input.joinToString("").trim()
        return calculateTotalDistance(program)
    }

    fun part2(input: List<String>): Int {
        val program = input.joinToString("").trim()
        return calculateMaxGreedyDistance(program)
    }

    check(part1(listOf("obbvb")) == 16)
    check(part1(listOf("roygbv")) == 11)
    check(part1(listOf("vbgyor")) == 30)
    check(part1(listOf("vvvvvv")) == 35)

    check(part2(listOf("rybryb")) == 32)
    check(part2(listOf("vrvbvg")) == 33)
    check(part2(listOf("groovyyoyo")) == 55)
    check(part2(listOf("roygbvroygbvroygbv")) == 103)

    val input = readInput("Day02")
    part1(input).println()
    part2(input).println()
}

private fun calculateTotalDistance(program: String): Int {
    var currentIndex = WAYPOINT_CYCLE.indexOf('r')
    var totalDistance = 0

    for (targetColor in program) {
        val targetIndex = WAYPOINT_CYCLE.indexOf(targetColor)
        totalDistance += stepDistance(currentIndex, targetIndex)
        currentIndex = targetIndex
    }

    return totalDistance
}

private fun calculateMaxGreedyDistance(program: String): Int {
    val remainingCounts = IntArray(WAYPOINT_CYCLE.length)
    for (color in program) {
        remainingCounts[WAYPOINT_CYCLE.indexOf(color)]++
    }

    var currentIndex = WAYPOINT_CYCLE.indexOf('r')
    var totalDistance = 0

    repeat(program.length) {
        val bestNextIndex = remainingCounts.indices
            .filter { colorIndex -> remainingCounts[colorIndex] > 0 }
            .maxBy { colorIndex -> stepDistance(currentIndex, colorIndex) }

        totalDistance += stepDistance(currentIndex, bestNextIndex)
        remainingCounts[bestNextIndex]--
        currentIndex = bestNextIndex
    }

    return totalDistance
}

private fun stepDistance(fromIndex: Int, toIndex: Int): Int {
    val stepsForward = (toIndex - fromIndex + WAYPOINT_CYCLE.length) % WAYPOINT_CYCLE.length
    return if (stepsForward == 0) WAYPOINT_CYCLE.length else stepsForward
}
