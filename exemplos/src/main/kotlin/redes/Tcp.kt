package redes

import java.net.Socket

fun main() {
    Socket("example.com", 80).use { conexao ->
        conexao.soTimeout = 5_000
        conexao.getOutputStream().write(
            "GET / HTTP/1.1\r\nHost: example.com\r\nConnection: close\r\n\r\n".toByteArray()
        )
        println(conexao.getInputStream().bufferedReader().readLine())
    }
}
