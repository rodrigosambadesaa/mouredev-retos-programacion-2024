enum class State { TODO, IN_PROGRESS, DONE }
fun sum(a:Int,b:Int)=a+b
fun main() {
    // Reto #16: extraer números de un texto.
    println(Regex("\\d+").findAll("abc123def45").joinToString("") { it.value })
}