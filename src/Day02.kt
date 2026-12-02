private const val WAYPOINT_CYCLE = "roygbv"

fun main() {
    fun part1(input: List<String>): Int {
        val program = input.joinToString("").trim()
        return calculateTotalDistance(program)
    }

    fun part2(input: List<String>): Int {
        return 0
    }

    check(part1(listOf("obbvb")) == 16)
    check(part1(listOf("roygbv")) == 11)
    check(part1(listOf("vbgyor")) == 30)
    check(part1(listOf("vvvvvv")) == 35)

    val input = readInput("Day02")
    part1(input).println()
    part2(input).println()
}

private fun calculateTotalDistance(program: String): Int {
    var currentIndex = WAYPOINT_CYCLE.indexOf('r')
    var totalDistance = 0

    for (targetColor in program) {
        val targetIndex = WAYPOINT_CYCLE.indexOf(targetColor)
        val stepsForward = (targetIndex - currentIndex + WAYPOINT_CYCLE.length) % WAYPOINT_CYCLE.length
        val stepDistance = if (stepsForward == 0) WAYPOINT_CYCLE.length else stepsForward

        totalDistance += stepDistance
        currentIndex = targetIndex
    }

    return totalDistance
}
