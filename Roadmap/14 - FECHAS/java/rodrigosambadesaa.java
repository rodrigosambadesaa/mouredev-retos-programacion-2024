import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
public class rodrigosambadesaa {
    public static void main(String[] args) {
        LocalDateTime current = LocalDateTime.now(), birth = LocalDateTime.of(1994, 10, 14, 12, 0);
        int years = current.getYear() - birth.getYear();
        if (current.toLocalDate().isBefore(birth.toLocalDate().plusYears(years))) years--;
        System.out.println("Years elapsed: " + years);
        for (String pattern : new String[]{"dd/MM/yyyy","yyyy-MM-dd","HH:mm:ss","MMMM","EEEE","EEE, dd MMM yyyy","yyyy/MM/dd HH:mm:ss","dd 'of' MMMM 'of' yyyy","EEE, MMMM dd, yyyy","D"})
            System.out.println(birth.format(DateTimeFormatter.ofPattern(pattern, Locale.ENGLISH)));
    }
}