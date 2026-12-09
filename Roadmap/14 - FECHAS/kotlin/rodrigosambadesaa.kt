import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale
fun main() {
    val current = LocalDateTime.now()
    val birth = LocalDateTime.of(1994, 10, 14, 12, 0)
    var years = current.year - birth.year
    if (current.toLocalDate().isBefore(birth.toLocalDate().plusYears(years))) years--
    println("Years elapsed: $years")
    listOf("dd/MM/yyyy","yyyy-MM-dd","HH:mm:ss","MMMM","EEEE","EEE, dd MMM yyyy","yyyy/MM/dd HH:mm:ss","dd 'of' MMMM 'of' yyyy","EEE, MMMM dd, yyyy","D").forEach {
        println(birth.format(DateTimeFormatter.ofPattern(it, Locale.ENGLISH)))
    }
}