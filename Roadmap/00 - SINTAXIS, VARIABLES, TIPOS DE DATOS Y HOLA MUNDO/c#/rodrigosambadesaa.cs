// https://learn.microsoft.com/dotnet/csharp/
// Comentario de una línea.
/* Comentario de varias líneas. */
using System;

internal static class Program
{
    private const string Language = "C#";

    private static void Main()
    {
        string text = "Hola";
        int integerValue = 42;
        uint unsignedValue = 42U;
        long longValue = 42L;
        float decimalValue = 3.14F;
        double preciseValue = 3.1415926535;
        char characterValue = 'C';
        bool booleanValue = true;
        const int constantValue = 2024;

        Console.WriteLine(text);
        Console.WriteLine($"integer={integerValue} unsigned={unsignedValue} long={longValue} " +
                          $"float={decimalValue:F2} double={preciseValue:F10} char={characterValue} " +
                          $"bool={booleanValue} constant={constantValue}");
        Console.WriteLine($"¡Hola, {Language}!");
    }
}
