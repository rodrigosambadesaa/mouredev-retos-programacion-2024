class Singleton private constructor() {
    companion object { val instance = Singleton() }
}
fun main() {
    // Reto #23: garantizar una única instancia.
    println(Singleton.instance===Singleton.instance)
}