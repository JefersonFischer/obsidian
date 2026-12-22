---
tags: []
modulo: Redes e web
ordem: 4
pre_requisitos:
  - "[[Endereço IP e porta]]"
---

# TCP

## Em uma frase
O TCP (*Transmission Control Protocol*, protocolo de controle de transmissão) entrega bytes entre dois programas em ordem e sem lacunas, ou avisa que a conexão falhou.

## Analogia
É uma ligação telefônica: primeiro alguém atende, depois a conversa segue em ordem, e você pede para repetir o que não ouviu.

A comparação falha em um ponto: se o outro lado sumir, o TCP pode demorar muito para perceber.

## Por que existe
A rede perde, duplica e embaralha pacotes. Sem o TCP, cada programa teria de resolver isso sozinho.

## Como funciona
A conexão começa com o **handshake de três vias**:

```mermaid
sequenceDiagram
    participant C as Cliente
    participant S as Servidor
    C->>S: SYN (quero conversar)
    S-->>C: SYN-ACK (ok, também quero)
    C->>S: ACK (combinado)
    Note over C,S: conexão aberta
```

Depois disso:

- **Ordem:** cada byte tem um número de sequência, usado para remontar os dados.
- **Confirmação:** quem recebe envia um ACK (*acknowledgment*, confirmação). Sem ele, quem enviou retransmite.
- **Controle de fluxo:** quem recebe diz quanto ainda consegue receber.
- **Controle de congestionamento:** quem envia desacelera quando percebe perda na rede.

O handshake custa uma ida e volta na rede antes do primeiro dado. Por isso vale a pena o [[Reuso de conexões]].

## Na prática
O [[HTTP]] 1.1 é só texto dentro de uma conexão TCP. Dá para escrever à mão:

```kotlin
import java.net.Socket

fun main() {
    Socket("example.com", 80).use { conexao ->
        conexao.soTimeout = 5_000
        conexao.getOutputStream().write(
            "GET / HTTP/1.1\r\nHost: example.com\r\nConnection: close\r\n\r\n".toByteArray()
        )
        println(conexao.getInputStream().bufferedReader().readLine())
    }
}
```

Para rodar, dentro da pasta `exemplos/` (`src/main/kotlin/redes/Tcp.kt`):

```bash
mvn -q "-Dexemplo=redes.Tcp"
```

Saída esperada: `HTTP/1.1 200 OK`.

## Erros comuns
- **Achar que o ACK significa "processado".** Ele só diz que os bytes chegaram à máquina. O programa pode cair antes de usá-los.
- **Achar que cada envio chega como uma mensagem.** O TCP entrega uma sequência de bytes; um envio pode chegar em pedaços. Quem define onde a mensagem termina é o protocolo de cima.

| Erro | O que significa | O pedido foi processado? |
| --- | --- | --- |
| `Connection refused` | a máquina respondeu que ninguém escuta naquela porta | não |
| `Connect timed out` | ninguém respondeu ao pedido de conexão | não |
| `Connection reset` | a conexão foi derrubada no meio | **não dá para saber** |

## Conexões
- [[UDP]]: abre mão das garantias para ter menos custo.
- [[TLS]]: adiciona segurança sobre o TCP.
- [[Backpressure]]: é a ideia do controle de fluxo aplicada a sistemas inteiros.

## Exercício
O banco parceiro recebeu seu pedido de débito e a conexão caiu com `Connection reset`. Explique por que repetir o pedido sem cuidado é perigoso.

## Flashcards
#flashcards/redes

Quais são os três passos do handshake TCP?::SYN, SYN-ACK e ACK.
Um ACK garante que a aplicação processou os dados?::Não. Garante só que os bytes chegaram à máquina de destino.
O que significa Connection refused?::A máquina respondeu, mas nenhum programa escuta naquela porta. O pedido não foi processado.
O TCP preserva os limites entre mensagens?::Não. Ele entrega uma sequência contínua de bytes.

## Fontes
- [RFC 9293: TCP](https://www.rfc-editor.org/rfc/rfc9293.html)
- [High Performance Browser Networking](https://hpbn.co/), livro gratuito, em inglês
