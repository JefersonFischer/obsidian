package redes

fun valeRepetir(status: Int, idempotente: Boolean): Boolean = when (status) {
    429, 503 -> true
    500, 502, 504 -> idempotente   // o servidor pode ter processado o pedido
    else -> false
}

fun main() {
    println(valeRepetir(504, idempotente = false))  // false
    println(valeRepetir(504, idempotente = true))   // true
    println(valeRepetir(400, idempotente = true))   // false
}
