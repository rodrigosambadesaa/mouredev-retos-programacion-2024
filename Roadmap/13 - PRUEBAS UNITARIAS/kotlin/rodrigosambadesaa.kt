data class Profile(
    val name: String,
    val age: Int,
    val birthDate: String,
    val programmingLanguages: List<String>
)

private fun sum(left: Int, right: Int) = left + right

private fun assertTrue(condition: Boolean, message: String) {
    require(condition) { message }
}

private fun testSum() {
    assertTrue(sum(2, 3) == 5, "2 + 3 must equal 5")
    assertTrue(sum(-10, 4) == -6, "-10 + 4 must equal -6")
    assertTrue(sum(0, 0) == 0, "0 + 0 must equal 0")
}

private fun testProfile() {
    val profile = Profile("Rodrigo", 32, "1994-10-14", listOf("Kotlin", "C", "Java"))
    assertTrue(profile.name == "Rodrigo", "Unexpected name")
    assertTrue(profile.age == 32, "Unexpected age")
    assertTrue(profile.birthDate == "1994-10-14", "Unexpected birth date")
    assertTrue(profile.programmingLanguages.size == 3, "Unexpected languages")
}

fun main() {
    testSum()
    testProfile()
    println("All tests passed")
}