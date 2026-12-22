---
tags: []
modulo: Redes e web
ordem: 11
pre_requisitos:
  - "[[TCP]]"
  - "[[Latência e throughput]]"
---

# Timeout

## Em uma frase
É o tempo máximo que um programa espera por uma resposta antes de desistir.

## Analogia
Você liga para uma loja e desliga depois de dez toques. Não sabe se havia alguém lá, só que ninguém atendeu a tempo.

## Por que existe
Sem ele, uma dependência lenta prende as suas threads. Elas se acumulam até o seu serviço parar também, mesmo sem ter defeito. É uma **falha em cascata**.

## Como funciona

| Tipo | Limita a espera para | O pedido pode ter sido processado? |
| --- | --- | --- |
| Conexão (*connect*) | abrir a conexão | não |
| Leitura (*read*) | receber dados | **sim** |
| Obtenção do pool | conseguir uma conexão livre | não |
| Total | a operação inteira | **sim** |

### O resultado desconhecido
Quando a leitura estoura o tempo, o cliente vê a mesma coisa em três situações diferentes:

```mermaid
flowchart TD
    T[Timeout de leitura] --> A[O pedido se perdeu na ida]
    T --> B[O servidor ainda está processando]
    T --> C[O servidor concluiu, mas a resposta se perdeu]
```

Por isso, timeout **não significa falha**: significa "não sei".

### Como escolher o valor
1. Meça a latência da dependência e parta do p99, com uma folga.
2. Quem chama deve esperar mais do que quem é chamado. Se o app espera 3 s, seu serviço não pode esperar 10 s pelo banco.
3. Some as novas tentativas: 3 tentativas de 2 s já são 6 s.

## Na prática

```kotlin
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
```

Para rodar, dentro da pasta `exemplos/` (`src/main/kotlin/redes/Timeout.kt`):

```bash
mvn -q "-Dexemplo=redes.Timeout"
```

A ordem dos `catch` importa: `HttpConnectTimeoutException` é um tipo de `HttpTimeoutException`.

### E depois do timeout em um pagamento?
1. Grave o pagamento como **pendente**, não como falho.
2. Consulte o parceiro pelo identificador que você enviou.
3. Se for repetir, envie a **mesma** chave de [[Idempotência]].
4. Se nada resolver, a [[Conciliação]] compara os registros dos dois lados.

## Erros comuns
- **Tratar timeout como falha** e cobrar de novo.
- **Confiar no valor padrão.** Vários clientes esperam para sempre; o `HttpClient` do Java é um deles.
- **Colocar um tempo enorme "por segurança".** As threads presas são justamente o risco.

## Conexões
- [[Retry]]: o que fazer depois do timeout, e quando não fazer.
- [[Idempotência]]: torna a repetição segura.
- [[Circuit breaker]]: para de chamar quem já está falhando.
- [[Custo e latência de LLM]]: chamadas a modelos demoram segundos e pedem limites próprios.

## Exercício
Faça os experimentos 1 e 2 do [[Projeto - Cliente de pagamentos]]. Depois explique, sem consultar, a diferença entre *connection refused* e *read timeout*.

## Flashcards
#flashcards/redes

Timeout de leitura garante que a operação falhou?::Não. O resultado é desconhecido: ela pode ter sido concluída.
Por que toda chamada de rede precisa de timeout?::Para que uma dependência lenta não prenda threads e derrube também o seu serviço.
Como escolher o valor de um timeout?::Partindo do p99 medido da dependência, com folga, e abaixo do tempo de quem chama você.
O que fazer após timeout em um pagamento?::Marcar como pendente, consultar o parceiro e só repetir com a mesma chave de idempotência.

## Fontes
- [AWS Builders' Library: timeouts, retries e backoff](https://aws.amazon.com/builders-library/timeouts-retries-and-backoff-with-jitter/)
- [Java 21: HttpClient](https://docs.oracle.com/en/java/javase/21/docs/api/java.net.http/java/net/http/HttpClient.html), em inglês
