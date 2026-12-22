---
tags: []
modulo: Redes e web
ordem: 2
pre_requisitos:
  - "[[Modelo cliente-servidor]]"
---

# Endereço IP e porta

## Em uma frase
O endereço IP (*Internet Protocol*, protocolo de internet) indica a máquina na rede, e a porta indica o programa dentro dela.

## Analogia
O IP é o endereço do prédio, e a porta é o número do apartamento. Sem o segundo, a carta chega ao prédio, mas não ao morador.

A comparação falha em um ponto: uma máquina pode ter vários IPs e trocar de IP a qualquer momento.

## Por que existe
Uma máquina roda muitos programas de rede ao mesmo tempo. É preciso saber para qual máquina enviar os dados e a qual programa entregá-los.

## Como funciona

| Item | Exemplo | Detalhe |
| --- | --- | --- |
| IPv4 | `192.168.0.10` | 32 bits, cerca de 4,3 bilhões de endereços |
| IPv6 | `2001:db8:0:0:0:0:0:1` | 128 bits, criado porque o IPv4 ficou escasso |
| Porta | `443` | de 0 a 65535 |

Portas que você vai encontrar sempre:

| Porta | Uso |
| --- | --- |
| 80 | [[HTTP]] |
| 443 | HTTPS, o HTTP protegido por [[TLS]] |
| 5432 | PostgreSQL |
| 9092 | Kafka |

- **IP privado** (`10.x.x.x`, `172.16.x.x` a `172.31.x.x`, `192.168.x.x`): só vale dentro da rede local.
- **IP público:** alcançável pela internet.
- **localhost** (`127.0.0.1`): a própria máquina.

O cliente também usa uma porta, escolhida pelo sistema operacional, chamada de **porta efêmera**. Uma conexão [[TCP]] é identificada por quatro valores: IP e porta de origem, IP e porta de destino.

## Na prática

```kotlin
import java.net.ServerSocket
import java.net.Socket

fun main() {
    ServerSocket(0).use { servidor ->              // 0 = o sistema escolhe uma porta livre
        Socket("127.0.0.1", servidor.localPort).use { cliente ->
            println("Porta do servidor: ${cliente.port}")
            println("Porta efêmera do cliente: ${cliente.localPort}")
        }
    }
}
```

Para rodar, dentro da pasta `exemplos/` (`src/main/kotlin/redes/EnderecoIpPorta.kt`):

```bash
mvn -q "-Dexemplo=redes.EnderecoIpPorta"
```

## Erros comuns
- **Usar `localhost` dentro de um contêiner para acessar outro.** Cada contêiner tem o próprio `localhost`; use o nome do serviço.
- **Fixar um IP no código.** Na nuvem, os IPs mudam. Use um nome e deixe o [[DNS]] resolver.
- **"Address already in use".** Outro programa já ocupa aquela porta.

## Conexões
- [[DNS]]: traduz um nome para o IP.
- [[TCP]]: usa IP e porta para identificar cada conexão.
- [[Contêiner]]: tem rede própria, por isso é preciso publicar portas.

## Exercício
Suba o servidor da nota [[Modelo cliente-servidor]] duas vezes ao mesmo tempo, em dois terminais. Leia o erro, explique a causa e corrija.

## Flashcards
#flashcards/redes

O que o IP e a porta identificam?::O IP identifica a máquina na rede; a porta, o programa dentro dela.
Por que localhost não funciona entre dois contêineres?::Porque cada contêiner tem o próprio localhost.
Quais quatro valores identificam uma conexão TCP?::IP e porta de origem, IP e porta de destino.

## Fontes
- [RFC 791: Internet Protocol](https://www.rfc-editor.org/rfc/rfc791.html)
