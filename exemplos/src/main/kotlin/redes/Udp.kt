package redes

import java.net.DatagramPacket
import java.net.DatagramSocket
import java.net.InetAddress

fun main() {
    val local = InetAddress.getLoopbackAddress()
    DatagramSocket(0, local).use { receptor ->
        receptor.soTimeout = 2_000
        DatagramSocket().use { emissor ->
            val dados = "olá".toByteArray()
            emissor.send(DatagramPacket(dados, dados.size, local, receptor.localPort))
        }
        val pacote = DatagramPacket(ByteArray(1024), 1024)
        receptor.receive(pacote)
        println(String(pacote.data, 0, pacote.length))
    }
}
