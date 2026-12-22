package redes

import java.net.ConnectException
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpConnectTimeoutException
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.net.http.HttpTimeoutException
import java.time.Duration

val cliente: HttpClient = HttpClient.newBuilder()
    .connectTimeout(Duration.ofMillis(500))
    .build()

fun debitar(url: String): String {
    val pedido = HttpRequest.newBuilder(URI(url))
        .timeout(Duration.ofSeconds(2))
        .POST(HttpRequest.BodyPublishers.ofString("""{"valor": 500}"""))
        .build()
    return try {
        "status ${cliente.send(pedido, HttpResponse.BodyHandlers.ofString()).statusCode()}"
    } catch (e: HttpConnectTimeoutException) {
        "não processado: a conexão nem abriu"
    } catch (e: ConnectException) {
        "não processado: conexão recusada"
    } catch (e: HttpTimeoutException) {
        "DESCONHECIDO: consultar antes de repetir"
    }
}

fun main() {
    println(debitar("http://localhost:1/debitos"))  // não processado: conexão recusada
}
