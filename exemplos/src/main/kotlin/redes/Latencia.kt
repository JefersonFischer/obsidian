package redes

import kotlin.math.ceil

fun percentil(valores: List<Long>, p: Int): Long {
    val ordenados = valores.sorted()
    val posicao = ceil(p / 100.0 * ordenados.size).toInt()
    return ordenados[posicao - 1]
}

fun main() {
    val temposMs = List(98) { 10L } + List(2) { 2_000L }
    println("média: ${temposMs.average()} ms")       // 49.8
    println("p50:   ${percentil(temposMs, 50)} ms")  // 10
    println("p99:   ${percentil(temposMs, 99)} ms")  // 2000
}
