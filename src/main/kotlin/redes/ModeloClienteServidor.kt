package redes

import com.sun.net.httpserver.HttpServer
import java.net.InetSocketAddress

fun main() {
    val servidor = HttpServer.create(InetSocketAddress(8080), 0)
    servidor.createContext("/saldo") { troca ->
        val corpo = """{"saldo": 500}""".toByteArray()
        troca.sendResponseHeaders(200, corpo.size.toLong())
        troca.responseBody.use { it.write(corpo) }
    }
    servidor.start()
    println("Esperando pedidos em http://localhost:8080/saldo")
}
