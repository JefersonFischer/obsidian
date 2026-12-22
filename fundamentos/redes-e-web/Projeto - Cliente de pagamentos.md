---
tags: []
modulo: Redes e web
ordem: 12
pre_requisitos:
  - "[[Timeout]]"
  - "[[Reuso de conexões]]"
---

# Projeto - Cliente de pagamentos

Primeira peça da API de pagamentos que evolui ao longo do plano. Você vai simular um banco parceiro lento e ver, com seus olhos, um débito que "falhou" e aconteceu.

## Como rodar
Pelo terminal, dentro da pasta `exemplos/`. O código está em `src/main/kotlin/redes/ClientePagamentos.kt`.

```bash
mvn -q "-Dexemplo=redes.ClientePagamentos"
```

**Antes de rodar, escreva o que você acha que cada experimento vai imprimir.** Errar a previsão é o que mais ajuda a fixar.

```kotlin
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
```

> [!success]- Resultado esperado
> ```text
> 1) Banco lento
>    cliente viu: timeout
>    débitos no banco: 1
> 2) Nenhum programa na porta
>    cliente viu: conexão recusada
>    débitos no banco: 1
> 3) Reuso de conexões, 5 pedidos
>    um cliente só: 1 conexão(ões)
>    um cliente por pedido: 5 conexão(ões)
> ```
> No experimento 1, o cliente viu um erro, mas o dinheiro saiu. No 2, o número não mudou: com a conexão recusada, nada foi processado.

## Desafios, em ordem
1. No experimento 1, repita a chamada após o timeout. Quantos débitos o banco registra?
2. Envie um cabeçalho `Idempotency-Key` com o mesmo valor nas duas tentativas e faça o banco ignorar chaves repetidas. É a base da nota [[Idempotência]].
3. Crie a rota `GET /debitos/{chave}` para o cliente descobrir o que aconteceu após o timeout.

## Como saber que terminei
- [ ] Expliquei em voz alta por que o experimento 1 mostra um débito.
- [ ] Com o desafio 2, duas tentativas geram um único débito.
- [ ] Previ o resultado do experimento 3 usando os conceitos de [[TCP]] e [[Reuso de conexões]].
