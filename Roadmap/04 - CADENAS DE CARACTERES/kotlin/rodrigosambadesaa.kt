fun isPalindrome(text: String): Boolean {
    val normalized = text.filter { it.isLetterOrDigit() }.toLowerCase()
    return normalized == normalized.reversed()
}

fun main() {
    println(isPalindrome("Anita lava la tina"))
}
