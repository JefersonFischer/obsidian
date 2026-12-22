---
tags: []
modulo: Redes e web
ordem: 8
pre_requisitos:
  - "[[TCP]]"
  - "[[HTTP]]"
---

# TLS

## Em uma frase
O TLS (*Transport Layer Security*, segurança da camada de transporte) protege a conversa na rede: ninguém no caminho consegue lê-la nem alterá-la sem ser percebido.

## Analogia
É um envelope lacrado, entregue só depois de conferir o documento de quem recebe.

A comparação falha em um ponto: quem observa a rede ainda vê para onde o envelope vai, só não vê o conteúdo.

## Por que existe
Seus dados passam por equipamentos que você não controla: o Wi-Fi do café, o provedor, outras redes. Sem proteção, qualquer um deles poderia ler uma senha ou trocar o valor de um pagamento.

## Como funciona

| Garantia | O que significa |
| --- | --- |
| Confidencialidade | só as duas pontas leem o conteúdo |
| Integridade | qualquer alteração é detectada |
| Autenticação | o cliente confere com quem está falando |

O handshake do TLS 1.3, simplificado:

1. O cliente envia as opções de criptografia e sua parte da chave.
2. O servidor responde com a parte dele e o **certificado**.
3. O cliente confere se o certificado vale para aquele nome, está no prazo e foi assinado por uma **autoridade certificadora** confiável.
4. Os dois calculam a mesma chave, sem nunca enviá-la, e passam a cifrar tudo com ela.

Isso custa mais uma ida e volta na rede, além da usada pelo [[TCP]].

## Na prática

```kotlin
import java.security.cert.X509Certificate
import javax.net.ssl.SSLSocket
import javax.net.ssl.SSLSocketFactory

fun main() {
    (SSLSocketFactory.getDefault().createSocket("example.com", 443) as SSLSocket).use { conexao ->
        conexao.soTimeout = 5_000
        conexao.startHandshake()
        val certificado = conexao.session.peerCertificates.first() as X509Certificate
        println("Versão: ${conexao.session.protocol}")
        println("Válido até: ${certificado.notAfter}")
    }
}
```

Para rodar, dentro da pasta `exemplos/` (`src/main/kotlin/redes/Tls.kt`):

```bash
mvn -q "-Dexemplo=redes.Tls"
```

Este exemplo só inspeciona a conexão: um `SSLSocket` puro **não confere o nome do servidor** por padrão. Em código real, use um cliente HTTP, que faz essa checagem.

## Erros comuns
- **Desativar a validação do certificado "só para funcionar".** A conversa continua cifrada, mas talvez com um impostor.
- **Achar que HTTPS indica um site honesto.** Ele prova a posse do domínio, não a boa intenção.
- **Esquecer a renovação.** Certificado vencido derruba o sistema; automatize e crie alertas.

## Conexões
- [[TCP]]: a conexão abre primeiro, e o TLS vem por cima.
- [[Reuso de conexões]]: evita pagar o handshake a cada pedido.
- [[Criptografia]]: explica chaves simétricas e assimétricas.
- [[mTLS]]: o servidor também confere o certificado do cliente, comum entre bancos.

## Exercício
Abra um site no navegador, clique no ícone ao lado do endereço e encontre quem emitiu o certificado e até quando ele vale.

## Flashcards
#flashcards/redes

Quais são as três garantias do TLS?::Confidencialidade, integridade e autenticação.
O que o cliente confere no certificado?::Se vale para aquele nome, está no prazo e foi assinado por uma autoridade confiável.
Por que não desativar a validação do certificado?::Porque a conversa cifrada pode ser com um impostor.

## Fontes
- [RFC 8446: TLS 1.3](https://www.rfc-editor.org/rfc/rfc8446.html)
- [High Performance Browser Networking](https://hpbn.co/), livro gratuito, em inglês
