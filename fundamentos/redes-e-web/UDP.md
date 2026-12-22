---
tags: []
modulo: Redes e web
ordem: 5
pre_requisitos:
  - "[[TCP]]"
---

# UDP

## Em uma frase
O UDP (*User Datagram Protocol*, protocolo de datagramas do usuário) envia mensagens avulsas, sem abrir conexão e sem garantir entrega nem ordem.

## Analogia
É como mandar cartões-postais: cada um viaja sozinho, pode se perder ou chegar fora de ordem, e ninguém confirma o recebimento.

## Por que existe
As garantias do [[TCP]] custam tempo. Em uma chamada de voz, um trecho atrasado já não serve: é melhor perdê-lo do que travar a conversa esperando.

## Como funciona

| | TCP | UDP |
| --- | --- | --- |
| Abre conexão | sim | não |
| Garante entrega e ordem | sim | não |
| Unidade | sequência de bytes | mensagem (datagrama) |
| Uso típico | web, banco de dados, pagamentos | DNS, voz, vídeo ao vivo, jogos |

Uma aplicação pode criar as próprias garantias sobre o UDP. É o que faz o QUIC, base do HTTP/3.

## Na prática

```kotlin
import java.net.DatagramPacket
import java.net.DatagramSocket
import java.net.InetAddress

fun main() {
    val local = InetAddress.getLoopbackAddress()
    DatagramSocket(0, local).use { receptor ->
        receptor.soTimeout = 2_000
        DatagramSocket().use { emissor ->
            val dados = "olá".toByteArray()
            emissor.send(DatagramPacket(dados, dados.size, local, receptor.localPort))
        }
        val pacote = DatagramPacket(ByteArray(1024), 1024)
        receptor.receive(pacote)
        println(String(pacote.data, 0, pacote.length))
    }
}
```

Para rodar, dentro da pasta `exemplos/` (`src/main/kotlin/redes/Udp.kt`):

```bash
mvn -q "-Dexemplo=redes.Udp"
```

Repare que não houve handshake: o emissor simplesmente enviou.

## Erros comuns
- **"UDP é sempre mais rápido."** Ele tem menos etapas, mas, se você precisar de garantias, terá de pagar por elas em outro lugar.
- **"UDP não presta para coisa séria."** O [[DNS]] depende dele o tempo todo.

## Conexões
- [[TCP]]: é a escolha oposta, garantias em troca de custo.
- [[DNS]]: perguntas curtas; se a resposta não vier, basta perguntar de novo.

## Exercício
Escolha TCP ou UDP e justifique: transferência bancária, localização de um entregador a cada segundo, download de arquivo.

## Flashcards
#flashcards/redes

O que o UDP não garante?::Entrega, ordem nem ausência de duplicatas.
Por que chamadas de voz costumam usar UDP?::Porque um trecho atrasado já não serve; é melhor perdê-lo do que travar.

## Fontes
- [RFC 768: UDP](https://www.rfc-editor.org/rfc/rfc768.html)
