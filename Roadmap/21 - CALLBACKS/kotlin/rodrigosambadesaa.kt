class Singleton private constructor() {
    companion object { val instance = Singleton() }
}
fun main() {
    // Reto #21: ejecutar un callback tras completar un pedido.
    val callback:()->Unit={println("Pedido listo")}; callback()
}