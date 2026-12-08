using System;
using System.Linq;
class Program {
    static void Main() {
        // Reto #26: aplicar el principio SOLID correspondiente.
        Console.WriteLine("SOLID: diseño desacoplado");
    }
}
sealed class Singleton { private static readonly Singleton value=new Singleton(); private Singleton(){} public static Singleton Instance=>value; }