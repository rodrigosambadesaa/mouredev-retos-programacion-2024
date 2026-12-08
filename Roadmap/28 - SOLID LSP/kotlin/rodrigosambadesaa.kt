class Singleton private constructor() {
    companion object { val instance = Singleton() }
}
fun main() {
    // Reto #28: aplicar el principio SOLID correspondiente.
    println("SOLID: diseño desacoplado")
}