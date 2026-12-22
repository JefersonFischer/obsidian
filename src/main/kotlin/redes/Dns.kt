package redes

import java.net.InetAddress
import java.net.UnknownHostException

fun main() {
    InetAddress.getAllByName("example.com").forEach { println(it.hostAddress) }

    try {
        InetAddress.getByName("nao-existe.invalid")
    } catch (e: UnknownHostException) {
        println("Nome não resolvido: ${e.message}")
    }
}
