// ============================================================
// Latihan 1 — Kalkulator Operasi (Higher-Order Function)
// ============================================================

data class Contoh(
    val a: Int,
    val b: Int,
    val op: (Int, Int) -> Int,
    val namaOp: String
)

// Higher-Order Function utama
fun applyOperation(a: Int, b: Int, operasi: (Int, Int) -> Int): Int {
    return operasi(a, b)
}

fun main() {

    // ── 4 Lambda Operasi ──────────────────────────────────────
    val add: (Int, Int) -> Int = { x, y -> x + y }
    val sub: (Int, Int) -> Int = { x, y -> x - y }
    val mul: (Int, Int) -> Int = { x, y -> x * y }

    val div: (Int, Int) -> Int = { x, y ->
        if (y == 0) throw ArithmeticException("zero division")
        else x / y
    }

    // ── test case ─────────────────────────
    val tests = listOf(
        Contoh(10,  5, add, "+"),   
        Contoh(10,  5, sub, "-"),  
        Contoh(10,  5, mul, "*"),   
        Contoh(10,  5, div, "/"),   
        Contoh(10,  0, div, "/"),  
        Contoh(-8,  2, div, "/"),  
        Contoh(-6, -3, div, "/"),   
        Contoh( 0,  5, add, "+")   
    )

    println("=".repeat(40))
    println("   KALKULATOR — Higher-Order Function   ")
    println("=".repeat(40))
    println("%-5s %-3s %-5s = %s".format("A", "OP", "B", "HASIL"))
    println("-".repeat(40))

// hasil
    for ((a, b, op, namaOp) in tests) {
        try {
            val result = applyOperation(a, b, op)
            println("%-5d %-3s %-5d = %d".format(a, namaOp, b, result))
        } catch (e: ArithmeticException) {
            println("%-5d %-3s %-5d = ERROR (${e.message})".format(a, namaOp, b))
        }
    }

    println("=".repeat(40))
}