---
tags: []
modulo: Redes e web
ordem: 10
pre_requisitos:
  - "[[TCP]]"
  - "[[TLS]]"
  - "[[Latência e throughput]]"
---

# Reuso de conexões

## Em uma frase
É manter conexões abertas para os próximos pedidos, em vez de abrir uma nova a cada vez.

## Analogia
Se você tem dez perguntas para alguém, faz todas na mesma ligação, em vez de desligar e discar dez vezes.

## Por que existe
Abrir uma conexão custa idas e voltas na rede. Com 100 ms por ida e volta e TLS 1.3:

| Etapa | Conexão nova | Reaproveitada |
| --- | --- | --- |
| Handshake [[TCP]] | 100 ms | – |
| Handshake [[TLS]] | 100 ms | – |
| Pedido e resposta | 100 ms | 100 ms |
| **Total** | **300 ms** | **100 ms** |

## Como funciona
- **Keep-alive:** a conexão continua aberta depois da resposta. É o padrão no HTTP/1.1.
- **Pool de conexões:** um conjunto de conexões prontas. O código pega uma, usa e devolve.
- **Pool cheio:** quem chega espera na fila; por isso existe um limite de tempo também para obter a conexão.

Um pool maior nem sempre é melhor. No banco de dados, conexões demais disputam processador e disco, e tudo fica mais lento.

## Na prática
Crie **um** cliente e use-o em toda a aplicação:

```kotlin
import java.net.http.HttpClient
import java.time.Duration

object Http {
    val cliente: HttpClient = HttpClient.newBuilder()
        .connectTimeout(Duration.ofSeconds(1))
        .build()
}
```

O experimento 3 do [[Projeto - Cliente de pagamentos]] mostra a diferença.

## Erros comuns
- **Criar um cliente HTTP por pedido.** Joga fora as conexões abertas e paga os handshakes toda vez.
- **Não devolver a conexão ao pool.** Uma hora ele se esgota e o sistema para. Em Kotlin, `use { }` ajuda a evitar isso.
- **Usar uma conexão que o outro lado já fechou.** O cliente deve descartar as ociosas antes do servidor.

## Conexões
- [[TCP]] e [[TLS]]: são os custos que o reuso evita.
- [[Latência e throughput]]: a Lei de Little estima o tamanho do pool.
- [[Pool de conexões do banco]]: a mesma ideia, com limite mais apertado.

## Exercício
Use a Lei de Little: 100 consultas por segundo, com 20 ms cada. Quantas conexões ficam ocupadas em média? Por que o pool precisa de uma folga acima disso?

> [!success]- Resposta
> 100 × 0,02 = 2. A folga cobre picos e consultas mais lentas que a média.

## Flashcards
#flashcards/redes

Por que reaproveitar conexões reduz a latência?::Porque evita repetir os handshakes de TCP e TLS.
O que acontece quando o pool de conexões se esgota?::Novos pedidos esperam na fila até obter uma conexão ou estourar o tempo.
Quantos clientes HTTP criar na aplicação?::Um compartilhado, ou poucos, para aproveitar as conexões abertas.

## Fontes
- [HikariCP: tamanho do pool](https://github.com/brettwooldridge/HikariCP/wiki/About-Pool-Sizing), em inglês
- [Java 21: HttpClient](https://docs.oracle.com/en/java/javase/21/docs/api/java.net.http/java/net/http/HttpClient.html), em inglês
