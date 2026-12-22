package redes

import com.sun.net.httpserver.HttpServer
import java.net.ConnectException
import java.net.InetSocketAddress
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.net.http.HttpTimeoutException
import java.time.Duration
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.Executors
import java.util.concurrent.atomic.AtomicInteger

/** Banco parceiro de mentira, que podemos deixar lento. */
class BancoFalso {
    val debitos = AtomicInteger()
    val portasDosClientes: MutableSet<Int> = ConcurrentHashMap.newKeySet()
    @Volatile var demoraMs = 0L

    private val executor = Executors.newVirtualThreadPerTaskExecutor()
    private val servidor = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
    val url get() = "http://127.0.0.1:${servidor.address.port}/debitos"

    fun iniciar() {
        servidor.executor = executor
        servidor.createContext("/debitos") { troca ->
            portasDosClientes += troca.remoteAddress.port
            troca.requestBody.readAllBytes()
            debitos.incrementAndGet()      // o débito acontece aqui...
            Thread.sleep(demoraMs)         // ...e a resposta só sai depois
            troca.sendResponseHeaders(201, -1)
            troca.close()
        }
        servidor.start()
    }

    fun parar() {
        servidor.stop(0)
        executor.shutdownNow()
    }
}

fun novoCliente(): HttpClient = HttpClient.newBuilder()
    .version(HttpClient.Version.HTTP_1_1)
    .connectTimeout(Duration.ofMillis(500))
    .build()

fun debitar(cliente: HttpClient, url: String): String {
    val pedido = HttpRequest.newBuilder(URI(url))
        .timeout(Duration.ofSeconds(1))
        .POST(HttpRequest.BodyPublishers.ofString("""{"valor": 500}"""))
        .build()
    return try {
        "status ${cliente.send(pedido, HttpResponse.BodyHandlers.discarding()).statusCode()}"
    } catch (e: ConnectException) {
        "conexão recusada"
    } catch (e: HttpTimeoutException) {
        "timeout"
    }
}

fun main() {
    val banco = BancoFalso().apply { iniciar() }
    val cliente = novoCliente()

    println("1) Banco lento")
    banco.demoraMs = 2_000
    println("   cliente viu: ${debitar(cliente, banco.url)}")
    println("   débitos no banco: ${banco.debitos.get()}")

    println("2) Nenhum programa na porta")
    println("   cliente viu: ${debitar(cliente, "http://127.0.0.1:1/debitos")}")
    println("   débitos no banco: ${banco.debitos.get()}")

    println("3) Reuso de conexões, 5 pedidos")
    banco.demoraMs = 0
    banco.portasDosClientes.clear()
    val unico = novoCliente()
    repeat(5) { debitar(unico, banco.url) }
    println("   um cliente só: ${banco.portasDosClientes.size} conexão(ões)")

    banco.portasDosClientes.clear()
    val varios = List(5) { novoCliente() }
    varios.forEach { debitar(it, banco.url) }
    println("   um cliente por pedido: ${banco.portasDosClientes.size} conexão(ões)")

    banco.parar()
}
