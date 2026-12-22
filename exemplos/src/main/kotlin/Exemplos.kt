import java.io.File

/** Lista os exemplos disponíveis. Cada arquivo em uma subpasta de src/main/kotlin é um exemplo. */
fun main() {
    val raiz = File("src/main/kotlin")
    println("Exemplos disponíveis (Java ${Runtime.version().feature()}):")
    raiz.walk()
        .filter { it.extension == "kt" && it.parentFile != raiz }
        .map { it.relativeTo(raiz).invariantSeparatorsPath.removeSuffix(".kt").replace('/', '.') }
        .sorted()
        .forEach { println("""  mvn -q "-Dexemplo=$it"""") }
}
