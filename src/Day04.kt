
fun solve(s: String): Int {
    val n = s.length

    for (k in 1..n) {
        val p = CharArray(k) { '?' }
        var ok = true

        for (i in 0 until n) {
            val c = s[i]
            if (c == '?') continue

            val j = i % k

            if (p[j] == '?') p[j] = c
            else if (p[j] != c) {
                ok = false
                break
            }
        }

        if (ok) return k
    }

    return n
}

fun main() {
    val a = mutableListOf<String>()
    var s: String?

    while (readLine().also { s = it } != null) {
        if (s!!.isNotBlank()) a.add(s!!)
    }

    var p1 = 0L

    for (s in a) {
        val v = solve(s)
        p1 += v
        // println("$s -> $v")
    }

    val p2 = solve(a.joinToString(""))

    println("Part 1: $p1")
    println("Part 2: $p2")
}