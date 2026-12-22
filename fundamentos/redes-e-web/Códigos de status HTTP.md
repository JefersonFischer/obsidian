---
tags: []
modulo: Redes e web
ordem: 7
pre_requisitos:
  - "[[HTTP]]"
---

# Códigos de status HTTP

## Em uma frase
São números de três dígitos que resumem o resultado de um pedido [[HTTP]].

## Analogia
São como as luzes de um painel: antes de ler o manual, a cor já diz se está tudo bem e de que lado está o problema.

## Por que existe
O cliente precisa decidir o que fazer (seguir, corrigir ou tentar de novo) sem interpretar o texto da resposta.

## Como funciona

| Faixa | Significado | Quem deve agir |
| --- | --- | --- |
| 2xx | deu certo | ninguém |
| 3xx | precisa de outro passo, como ir a outro endereço | cliente |
| 4xx | o pedido tem um problema | cliente |
| 5xx | o servidor falhou | servidor |

Os que mais importam no backend:

| Código | Quando usar | Repetir ajuda? |
| --- | --- | --- |
| 200 OK | sucesso | – |
| 201 Created | recurso criado | – |
| 202 Accepted | aceito, será processado depois | – |
| 400 Bad Request | pedido malformado | não |
| 401 Unauthorized | falta credencial válida | só com nova credencial |
| 403 Forbidden | identificado, mas sem permissão | não |
| 404 Not Found | recurso não encontrado | em geral, não |
| 409 Conflict | conflito com o estado atual | depende |
| 422 Unprocessable Content | formato certo, conteúdo inválido | não |
| 429 Too Many Requests | limite de pedidos excedido | sim, após esperar |
| 500 Internal Server Error | erro inesperado | talvez |
| 503 Service Unavailable | indisponível no momento | sim, após esperar |
| 504 Gateway Timeout | um intermediário não recebeu resposta a tempo | sim, **se for idempotente** |

## Na prática

```kotlin
fun valeRepetir(status: Int, idempotente: Boolean): Boolean = when (status) {
    429, 503 -> true
    500, 502, 504 -> idempotente   // o servidor pode ter processado o pedido
    else -> false
}

fun main() {
    println(valeRepetir(504, idempotente = false))  // false
    println(valeRepetir(504, idempotente = true))   // true
    println(valeRepetir(400, idempotente = true))   // false
}
```

Para rodar, dentro da pasta `exemplos/` (`src/main/kotlin/redes/CodigosStatus.kt`):

```bash
mvn -q "-Dexemplo=redes.CodigosStatus"
```

É uma regra inicial. Para movimentar dinheiro, seja mais rígido: só repita com [[Idempotência]], qualquer que seja o código.

## Erros comuns
- **Responder 200 com `{"erro": ...}` no corpo.** Alertas, clientes e balanceadores enxergam sucesso.
- **Confundir 401 com 403.** 401: não sei quem você é. 403: sei quem é, mas você não pode.
- **Devolver 500 para erro do cliente.** Dispara alertas e novas tentativas sem necessidade.

## Conexões
- [[Retry]]: usa o código para decidir se tenta de novo.
- [[Rate limiting]]: é quem responde 429; APIs de IA fazem isso com frequência.
- [[Métricas]]: a taxa de 5xx é um dos principais sinais de saúde de um serviço.

## Exercício
Escolha o código para cada caso: saldo insuficiente, token expirado, pagamento que ainda será processado, banco de dados fora do ar. Justifique; no primeiro há mais de uma resposta defensável.

## Flashcards
#flashcards/redes

Qual a diferença entre 4xx e 5xx?::4xx indica problema no pedido do cliente; 5xx, falha no servidor.
Qual a diferença entre 401 e 403?::401 é falta de credencial válida; 403 é falta de permissão.
Recebi 504 em um POST de pagamento: posso repetir?::Só se a operação for idempotente, pois ela pode ter sido concluída.

## Fontes
- [MDN: códigos de status](https://developer.mozilla.org/pt-BR/docs/Web/HTTP/Status)
- [RFC 9110: semântica do HTTP](https://www.rfc-editor.org/rfc/rfc9110.html)
