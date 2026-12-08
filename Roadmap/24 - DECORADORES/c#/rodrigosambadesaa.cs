using System;
using System.Linq;
class Program {
    static void Main() {
        // Reto #24: envolver una operación con un decorador.
        Console.WriteLine("antes -> decorador -> despues");
    }
}
sealed class Singleton { private static readonly Singleton value=new Singleton(); private Singleton(){} public static Singleton Instance=>value; }