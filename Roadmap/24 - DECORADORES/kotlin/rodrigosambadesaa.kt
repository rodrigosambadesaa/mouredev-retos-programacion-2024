class Singleton private constructor() {
    companion object { val instance = Singleton() }
}
fun main() {
    // Reto #24: envolver una operación con un decorador.
    println("antes -> decorador -> despues")
}