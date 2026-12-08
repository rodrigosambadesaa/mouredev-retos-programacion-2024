enum class State { TODO, IN_PROGRESS, DONE }
fun sum(a:Int,b:Int)=a+b
fun main() {
    // Reto #13: verificar una función suma con aserciones.
    check(sum(2,3)==5); println("tests ok")
}