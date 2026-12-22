package redes

import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.time.Duration

fun main() {
    val cliente = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(3)).build()
    val pedido = HttpRequest.newBuilder(URI("https://example.com/"))
        .timeout(Duration.ofSeconds(5))
        .GET()
        .build()

    val resposta = cliente.send(pedido, HttpResponse.BodyHandlers.ofString())
    println("${resposta.version()} ${resposta.statusCode()}")
    println(resposta.headers().firstValue("content-type").orElse("sem content-type"))
}
