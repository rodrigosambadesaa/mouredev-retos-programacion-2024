// https://kotlinlang.org/
// Comentario de una línea.
/* Comentario de varias líneas. */

private const val LANGUAGE = "Kotlin"

fun main() {
    val text: String = "Hola"
    val integerValue: Int = 42
    val longValue: Long = 42L
    val decimalValue: Float = 3.14F
    val preciseValue: Double = 3.1415926535
    val characterValue: Char = 'K'
    val booleanValue: Boolean = true
    val nullableValue: String? = null

    println(text)
    println("integer=$integerValue long=$longValue float=$decimalValue " +
            "double=$preciseValue char=$characterValue bool=$booleanValue nullable=$nullableValue")
    println("¡Hola, $LANGUAGE!")
}
