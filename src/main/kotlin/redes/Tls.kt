package redes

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
