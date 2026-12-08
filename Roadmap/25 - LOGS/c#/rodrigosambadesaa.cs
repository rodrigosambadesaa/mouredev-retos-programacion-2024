using System;
using System.Linq;
class Program {
    static void Main() {
        // Reto #25: registrar eventos con niveles de log.
        Console.WriteLine("INFO: aplicación iniciada"); Console.WriteLine("WARN: ejemplo controlado");
    }
}
sealed class Singleton { private static readonly Singleton value=new Singleton(); private Singleton(){} public static Singleton Instance=>value; }