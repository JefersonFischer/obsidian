---
tags: []
modulo: Redes e web
ordem: 3
pre_requisitos:
  - "[[Endereço IP e porta]]"
---

# DNS

## Em uma frase
O DNS (*Domain Name System*, sistema de nomes de domínio) traduz nomes como `example.com` em endereços IP.

## Analogia
É a agenda de contatos do celular: você procura pelo nome e ela devolve o número.

A comparação falha em um ponto: a agenda do DNS é dividida entre milhares de servidores, e cada um guarda cópias que podem estar velhas.

## Por que existe
Pessoas lembram nomes, não números. Além disso, o nome fica estável enquanto o IP por trás dele muda: dá para trocar de servidor sem avisar os clientes.

## Como funciona

```mermaid
sequenceDiagram
    participant App
    participant R as Resolvedor
    participant Raiz
    participant TLD as Servidor do .com
    participant A as Servidor do example.com
    App->>R: IP de example.com?
    R->>Raiz: quem cuida do .com?
    Raiz-->>R: este servidor
    R->>TLD: quem cuida de example.com?
    TLD-->>R: este servidor
    R->>A: qual é o IP?
    A-->>R: IP + TTL
    R-->>App: IP
```

Quase sempre a resposta já está em cache, e esse caminho inteiro não acontece. O **TTL** (*Time To Live*, tempo de vida) diz por quantos segundos a resposta pode ser reaproveitada.

| Registro | Para que serve |
| --- | --- |
| A | nome → IPv4 |
| AAAA | nome → IPv6 |
| CNAME | nome → outro nome |
| MX | servidor de e-mail do domínio |

## Na prática

```kotlin
import java.net.InetAddress
import java.net.UnknownHostException

fun main() {
    InetAddress.getAllByName("example.com").forEach { println(it.hostAddress) }

    try {
        InetAddress.getByName("nao-existe.invalid")
    } catch (e: UnknownHostException) {
        println("Nome não resolvido: ${e.message}")
    }
}
```

Para rodar, dentro da pasta `exemplos/` (`src/main/kotlin/redes/Dns.kt`):

```bash
mvn -q "-Dexemplo=redes.Dns"
```

`UnknownHostException` significa que o nome não foi resolvido. A requisição **nem saiu** para o servidor de destino.

## Erros comuns
- **Esperar que a troca de IP valha na hora.** Os caches continuam com o valor antigo até o TTL vencer.
- **Esquecer o cache da própria aplicação.** A JVM (*Java Virtual Machine*, máquina virtual Java) também guarda respostas de DNS, e conexões já abertas seguem no IP antigo.

## Conexões
- [[Endereço IP e porta]]: é o que o DNS devolve.
- [[UDP]]: transporta a maioria das consultas, por serem curtas.
- [[Cache]]: o TTL é o exemplo clássico de troca entre velocidade e dado atualizado.

## Exercício
Rode `nslookup example.com` no terminal. Depois responda: antes de migrar um servidor, por que se costuma baixar o TTL com antecedência?

## Flashcards
#flashcards/redes

O que o DNS faz?::Traduz um nome de domínio em endereço IP.
O que é o TTL no DNS?::O tempo, em segundos, que uma resposta pode ficar em cache.
Recebi UnknownHostException: a requisição chegou ao destino?::Não. O nome não foi resolvido, então nada foi enviado ao servidor.

## Fontes
- [RFC 1034: conceitos do DNS](https://www.rfc-editor.org/rfc/rfc1034.html)
