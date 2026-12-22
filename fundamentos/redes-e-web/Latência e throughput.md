---
tags: []
modulo: Redes e web
ordem: 9
pre_requisitos:
  - "[[HTTP]]"
---

# Latência e throughput

## Em uma frase
Latência é quanto tempo **um** pedido leva; throughput (vazão) é **quantos** pedidos são concluídos por segundo.

## Analogia
Em uma estrada, latência é o tempo de viagem de um carro, e throughput é quantos carros passam por hora. Abrir mais faixas aumenta a vazão, mas não encurta a viagem.

## Por que existe
"O sistema está lento" não ajuda a corrigir nada. São dois problemas diferentes, com soluções diferentes.

## Como funciona

### Percentis
A média esconde os casos ruins. Use percentis:

- **p50:** metade dos pedidos foi mais rápida que isso.
- **p99:** 99% foram mais rápidos; 1% foi pior.

Se 98 pedidos levam 10 ms e 2 levam 2.000 ms, a média é 49,8 ms. Ela não descreve ninguém: nem os rápidos, nem os lentos.

### Lei de Little
Liga os dois conceitos em um sistema estável:

> pedidos em andamento = throughput × latência

Com 200 pedidos por segundo e 50 ms cada: 200 × 0,05 = **10 pedidos ao mesmo tempo**. Se a dependência passar a levar 500 ms, serão **100**. É assim que uma lentidão esgota threads e conexões.

### Ordens de grandeza
Valores aproximados, para raciocinar:

| Operação | Tempo |
| --- | --- |
| Ler da memória | 100 ns |
| Ler de um SSD | 100 µs |
| Ida e volta no mesmo datacenter | 0,5 ms |
| Ida e volta entre continentes | 150 ms |
| Resposta completa de uma LLM | segundos |

SSD é *Solid State Drive*, unidade de estado sólido; LLM é *Large Language Model*, modelo de linguagem de grande porte.

## Na prática

```kotlin
import kotlin.math.ceil

fun percentil(valores: List<Long>, p: Int): Long {
    val ordenados = valores.sorted()
    val posicao = ceil(p / 100.0 * ordenados.size).toInt()
    return ordenados[posicao - 1]
}

fun main() {
    val temposMs = List(98) { 10L } + List(2) { 2_000L }
    println("média: ${temposMs.average()} ms")       // 49.8
    println("p50:   ${percentil(temposMs, 50)} ms")  // 10
    println("p99:   ${percentil(temposMs, 99)} ms")  // 2000
}
```

Para rodar, dentro da pasta `exemplos/` (`src/main/kotlin/redes/Latencia.kt`):

```bash
mvn -q "-Dexemplo=redes.Latencia"
```

## Erros comuns
- **Olhar só a média.** Os clientes prejudicados desaparecem do gráfico.
- **Tirar a média de vários p99.** O resultado não é um p99; é preciso juntar os dados originais.
- **Achar que mais máquinas reduzem a latência.** Só ajuda se havia fila. O tempo do pedido em si não muda.

## Conexões
- [[Timeout]]: seu valor deve partir dos percentis medidos.
- [[Reuso de conexões]]: elimina idas e voltas, logo reduz a latência.
- [[Cache]]: troca uma operação lenta por uma rápida.
- [[Custo e latência de LLM]]: respostas de segundos mudam o desenho do sistema.

## Exercício
Um serviço recebe 300 pedidos por segundo, com 200 ms cada. Quantos ficam em andamento? E se a latência dobrar?

> [!success]- Resposta
> 300 × 0,2 = 60. Com 400 ms, 120.

## Flashcards
#flashcards/redes

Qual a diferença entre latência e throughput?::Latência é o tempo de um pedido; throughput é quantos são concluídos por segundo.
O que significa p99 de 800 ms?::99% dos pedidos levam até 800 ms e 1% leva mais.
O que diz a Lei de Little?::Pedidos em andamento = throughput × latência.

## Fontes
- [Google SRE Book: monitoramento](https://sre.google/sre-book/monitoring-distributed-systems/), em inglês
