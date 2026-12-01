
import java.util.PriorityQueue

fun main() {
    fun solve(input: List<String>) {
        val freq = HashMap<Long, Long>()
        for (i in input) {
            val x = i.trim().toLong()
            freq[x] = (freq[x] ?: 0L) + 1L
        }

        val pq1 = PriorityQueue<Pair<Long, Long>>(compareBy<Pair<Long, Long>>{it.first}.thenBy{it.second})
        val pq2 = PriorityQueue<Pair<Long, Long>>(compareByDescending<Pair<Long, Long>>{it.first}.thenByDescending{it.second})

        for ((id, cnt) in freq) {
            pq1.add(cnt to id)
            if (pq1.size > 3) pq1.poll()
            pq2.add(cnt to id)
            if (pq2.size > 3) pq2.poll()
        }

        var res1 = 1L
        while (pq1.isNotEmpty()) res1 *= pq1.poll().second
        var res2 = 1L
        while (pq2.isNotEmpty()) res2 *= pq2.poll().second

        res1.println()
        res2.println()
    }

    val input = readInput("Day01")
    solve(input)
}
