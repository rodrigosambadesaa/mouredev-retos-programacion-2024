using System;
using System.Globalization;
public static class Program {
    public static void Main() {
        DateTime current = DateTime.Now, birth = new DateTime(1994, 10, 14, 12, 0, 0);
        int years = current.Year - birth.Year;
        if (current.Date < birth.Date.AddYears(years)) years--;
        Console.WriteLine($"Years elapsed: {years}");
        foreach (string format in new[] {"dd/MM/yyyy","yyyy-MM-dd","HH:mm:ss","MMMM","dddd","ddd, dd MMM yyyy","yyyy/MM/dd HH:mm:ss","dd 'of' MMMM 'of' yyyy","ddd, MMMM dd, yyyy","D"})
            Console.WriteLine(birth.ToString(format, CultureInfo.InvariantCulture));
    }
}