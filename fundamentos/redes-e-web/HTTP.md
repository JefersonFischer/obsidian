---
tags: []
modulo: Redes e web
ordem: 6
pre_requisitos:
  - "[[TCP]]"
---

# HTTP

## Em uma frase
O HTTP (*Hypertext Transfer Protocol*, protocolo de transferência de hipertexto) define o formato dos pedidos e das respostas na web.

## Analogia
É um formulário padronizado: o verbo diz o que você quer, o caminho diz sobre o quê, e os cabeçalhos trazem as observações.

## Por que existe
O [[TCP]] só entrega bytes. Alguém precisa definir o que eles significam, para que qualquer cliente converse com qualquer servidor.

## Como funciona

```http
POST /pagamentos HTTP/1.1
Host: api.banco.example
Content-Type: application/json

{"valor": 500}
```

```http
HTTP/1.1 201 Created
Content-Type: application/json

{"id": "p-1", "status": "criado"}
```

| Método | Uso | Seguro | Idempotente |
| --- | --- | --- | --- |
| GET | ler | sim | sim |
| PUT | substituir por completo | não | sim |
| DELETE | remover | não | sim |
| POST | criar ou executar uma ação | não | **não** |
| PATCH | alterar em parte | não | **não** |

- **Seguro:** não pede mudança no servidor.
- **Idempotente:** repetir o mesmo pedido deixa o servidor no mesmo estado que fazê-lo uma vez.

O HTTP é **sem estado** (*stateless*): cada pedido precisa levar tudo o que o servidor precisa para entendê-lo, como a credencial do usuário.

| Versão | Diferença principal |
| --- | --- |
| 1.1 | texto; em geral, um pedido por vez em cada conexão |
| 2 | binário; vários pedidos simultâneos na mesma conexão |
| 3 | usa QUIC, sobre [[UDP]], em vez de TCP |

## Na prática

```kotlin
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
```

Para rodar, dentro da pasta `exemplos/` (`src/main/kotlin/redes/Http.kt`):

```bash
mvn -q "-Dexemplo=redes.Http"
```

## Erros comuns
- **Usar GET para alterar dados.** Navegadores, caches e robôs repetem GETs livremente.
- **Repetir um POST sem proteção.** Pode criar dois pagamentos. Veja [[Idempotência]].
- **Colocar dados sensíveis na URL.** Ela costuma ficar registrada em logs e históricos.

## Conexões
- [[Códigos de status HTTP]]: dizem o resultado do pedido.
- [[TLS]]: HTTP protegido por TLS é o HTTPS.
- [[Idempotência]]: torna segura a repetição de um POST.
- [[REST]]: estilo de API (*Application Programming Interface*, interface de programação de aplicações) construído sobre as regras do HTTP.
- [[Streaming de resposta]]: a mesma conexão entrega a resposta de uma IA aos poucos.

## Exercício
Rode `curl -v https://example.com` e identifique na saída: o método, os cabeçalhos enviados, o status e os cabeçalhos recebidos.

## Flashcards
#flashcards/redes

O que é um método idempotente?::Aquele que, repetido, deixa o servidor no mesmo estado que uma única execução.
POST é idempotente?::Não. Repeti-lo pode criar dois recursos.
O que significa dizer que o HTTP é sem estado?::Cada pedido carrega tudo o que o servidor precisa para entendê-lo.

## Fontes
- [MDN: visão geral do HTTP](https://developer.mozilla.org/pt-BR/docs/Web/HTTP/Overview)
- [RFC 9110: semântica do HTTP](https://www.rfc-editor.org/rfc/rfc9110.html)
