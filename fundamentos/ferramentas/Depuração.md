---
tags: []
modulo: Ferramentas do dia a dia
ordem: 4
pre_requisitos:
  - "[[Terminal Linux]]"
---

# Depuração

## Em uma frase
É descobrir, com método, por que um programa não faz o que deveria.

## Analogia
É um diagnóstico médico: sintomas, hipótese, exame, conclusão. Trocar linhas ao acaso é receitar remédio sem examinar.

## Por que existe
O erro que você vê costuma estar longe da causa. Sem método, você corrige o sintoma, e o problema volta.

## Como funciona
1. **Reproduza.** Ache a menor entrada que mostra o erro.
2. **Leia a mensagem inteira.** Em um *stack trace* (a lista de chamadas até o erro), procure a primeira linha do seu código e o último `Caused by`.
3. **Formule uma hipótese** que possa ser provada falsa.
4. **Teste uma coisa por vez,** com log ou breakpoint.
5. **Corrija a causa** e crie um teste que falharia sem a correção.

**Breakpoint** é um ponto em que o programa pausa para você ver os valores das variáveis.

## Na prática
Este programa divide R$ 100,00 em 3 parcelas, em centavos:

```kotlin
/** Divide um valor em parcelas. Tem um defeito de propósito. */
fun dividirEmParcelas(totalCentavos: Long, quantidade: Int): List<Long> {
    val parcela = totalCentavos / quantidade
    val parcelas = List(quantidade) { parcela }
    return parcelas
}

fun main() {
    val total = 10_000L
    val parcelas = dividirEmParcelas(total, 3)
    println("Parcelas: $parcelas")
    println("Soma: ${parcelas.sum()} de $total centavos")
}
```

Para rodar, dentro da pasta `exemplos/` (`src/main/kotlin/ferramentas/Depuracao.kt`):

```bash
mvn -q "-Dexemplo=ferramentas.Depuracao"
```

```text
Parcelas: [3333, 3333, 3333]
Soma: 9999 de 10000 centavos
```

Sumiu um centavo. Investigue com o `jdb`, o depurador de terminal que vem com o JDK (*Java Development Kit*, kit de desenvolvimento Java):

```bash
mvn -q "-Dferramenta=jdb" "-Dexemplo=ferramentas.Depuracao"
```

Digite, um por vez:

| Comando | O que faz |
| --- | --- |
| `stop at ferramentas.DepuracaoKt:7` | cria um breakpoint na linha 7 do arquivo |
| `run` | inicia o programa, que pausa ali |
| `locals` | mostra as variáveis |
| `where` | mostra quem chamou esta função |
| `cont` | continua até o fim |

Em `locals`, `parcela` vale 3333: a divisão inteira descartou o resto. Essa é a causa.

## Erros comuns
- **Mudar várias coisas de uma vez.** Você não saberá qual resolveu.
- **Parar quando o sintoma some.** Se você não sabe explicar a causa, ela ainda está lá.
- **Capturar a exceção e ignorar.** O erro continua, só que escondido.

## Conexões
- [[Logs]]: em produção não dá para pausar o programa; os logs contam o que houve.
- [[Prática deliberada]]: também compara o que você previu com o que aconteceu.
- [[Ledger]]: o livro-razão existe para que nenhum centavo suma.

## Exercício
Corrija `dividirEmParcelas` para que a soma seja sempre igual ao total. Teste com 10.000 em 3 e com 5 em 3.

> [!success]- Uma resposta
> Distribua o resto, um centavo por parcela, entre as primeiras:
> ```kotlin
> val base = totalCentavos / quantidade
> val resto = totalCentavos % quantidade
> return List(quantidade) { i -> if (i < resto) base + 1 else base }
> ```

## Flashcards
#flashcards/ferramentas

Qual o primeiro passo ao depurar?::Reproduzir o erro com a menor entrada possível.
O que é um breakpoint?::Um ponto em que o programa pausa para inspecionar as variáveis.
Por que testar uma mudança por vez?::Para saber qual delas causou a diferença.

## Fontes
- [Oracle: manual do jdb](https://docs.oracle.com/en/java/javase/25/docs/specs/man/jdb.html), em inglês
