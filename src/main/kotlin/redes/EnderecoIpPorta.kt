package redes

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
