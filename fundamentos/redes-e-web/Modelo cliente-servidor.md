---
tags: []
modulo: Redes e web
ordem: 1
pre_requisitos: []
---

# Modelo cliente-servidor

## Em uma frase
Um programa (cliente) pede algo, e outro (servidor) fica esperando pedidos e responde.

## Analogia
Em um restaurante, você faz o pedido e a cozinha prepara. A cozinha não leva um prato à sua mesa sem que alguém peça.

A comparação falha em um ponto: na rede, o pedido ou o prato podem sumir no caminho sem ninguém avisar.

## Por que existe
Sem essa divisão, cada aparelho teria de guardar todos os dados e regras. Com um servidor central, o saldo da sua conta é o mesmo no celular e no computador.

## Como funciona
1. O servidor abre uma [[Endereço IP e porta|porta]] e espera.
2. O cliente descobre o endereço do servidor e envia uma **requisição**.
3. O servidor processa e devolve uma **resposta**.

Cliente e servidor são **papéis**, não máquinas. O mesmo programa pode ter os dois:

```mermaid
flowchart LR
    App[App do celular] -->|pede| Pag[Serviço de pagamentos]
    Pag -->|pede| Banco[Banco parceiro]
    Pag -->|pede| DB[(PostgreSQL)]
```

O serviço de pagamentos é servidor para o app e cliente para o banco parceiro.

## Na prática
Um servidor completo, usando só o que já vem no Java:

```kotlin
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
```

Para rodar, dentro da pasta `exemplos/` (`src/main/kotlin/redes/ModeloClienteServidor.kt`):

```bash
mvn -q "-Dexemplo=redes.ModeloClienteServidor"
```

Com ele rodando, abra o endereço no navegador: você terá os dois papéis na mesma máquina. Para parar, use `Ctrl+C`.

## Erros comuns
- **Achar que servidor é um computador especial.** É qualquer programa que espera pedidos.
- **Tratar uma chamada de rede como uma função local.** Ela pode demorar, falhar ou ser concluída sem que você saiba. Veja [[Timeout]].

## Conexões
- [[Endereço IP e porta]]: é como o cliente localiza o servidor.
- [[HTTP]]: é a linguagem mais comum da conversa entre os dois.
- [[Microsserviços]]: são muitos programas alternando entre os dois papéis.

## Exercício
Desenhe o que acontece quando você paga algo por Pix no app do banco. Em cada seta, escreva quem é cliente e quem é servidor.

## Flashcards
#flashcards/redes

O que define um programa como servidor?::O papel de esperar pedidos e responder, não o tipo de máquina.
Um serviço pode ser cliente e servidor ao mesmo tempo?::Sim. Ele responde a quem o chama e faz pedidos às suas dependências.

## Fontes
- [MDN: o que é um servidor web](https://developer.mozilla.org/pt-BR/docs/Learn_web_development/Howto/Web_mechanics/What_is_a_web_server)
