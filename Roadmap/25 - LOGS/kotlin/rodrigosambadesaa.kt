class Singleton private constructor() {
    companion object { val instance = Singleton() }
}
fun main() {
    // Reto #25: registrar eventos con niveles de log.
    println("INFO: aplicación iniciada"); println("WARN: ejemplo controlado")
}