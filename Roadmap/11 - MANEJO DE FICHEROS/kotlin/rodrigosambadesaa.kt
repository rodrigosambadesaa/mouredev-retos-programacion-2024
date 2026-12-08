enum class State { TODO, IN_PROGRESS, DONE }
fun sum(a:Int,b:Int)=a+b
fun main() {
    // Reto #11: crear, leer y borrar un fichero temporal.
    val p=java.io.File.createTempFile("rodrigo",".txt"); p.writeText("Rodrigo|32|Kotlin"); println(p.readText()); p.delete()
}