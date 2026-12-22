package ferramentas

/** Divide um valor em parcelas. Tem um defeito de propósito. */
fun dividirEmParcelas(totalCentavos: Long, quantidade: Int): List<Long> {
    val parcela = totalCentavos / quantidade
    val parcelas = List(quantidade) { parcela }
    return parcelas
}

fun main() {
    val total = 10_000L
    val parcelas = dividirEmParcelas(total, 3)
    println("Parcelas: $parcelas")
    println("Soma: ${parcelas.sum()} de $total centavos")
}
