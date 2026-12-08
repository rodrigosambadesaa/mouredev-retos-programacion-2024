using System;
using System.Linq;
class Program {
    static void Main() {
        // Reto #21: ejecutar un callback tras completar un pedido.
        Action callback=()=>Console.WriteLine("Pedido listo"); callback();
    }
}
sealed class Singleton { private static readonly Singleton value=new Singleton(); private Singleton(){} public static Singleton Instance=>value; }