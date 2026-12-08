class Singleton private constructor() {
    companion object { val instance = Singleton() }
}
fun main() {
    // Reto #22: aplicar una función de orden superior a una colección.
    println(listOf(1,2,3).map{it*2})
}