
fun main() {
    fun solve(input: List<String>) {
        val s = input.joinToString("").trim()
        val c = "roygbv"

        var pos = 0L
        var res1 = 0L

        for (x in s) {
            val trgt = c.indexOf(x).toLong()
            val d = (trgt - pos + 5) % 6 + 1
            res1 += d
            pos = trgt
        }

        val f = IntArray(6)
        for (x in s) {
            val idx = c.indexOf(x)
            f[idx]++
        }

        pos = 0L
        var res2 = 0L
        for (j in s.indices) {
            var maxm = -1L
            var trgt = -1L

            for (i in 0 until 6) {
                if (f[i] == 0) continue

                val d = (i - pos + 5) % 6 + 1
                if (d > maxm) {
                    maxm = d
                    trgt = i.toLong()
                }
            }

            res2 += maxm
            pos = trgt.toLong()
            f[trgt.toInt()]--
        }

        res1.println()
        res2.println()
    }

    val input = readInput("Day02")
    solve(input)
}
