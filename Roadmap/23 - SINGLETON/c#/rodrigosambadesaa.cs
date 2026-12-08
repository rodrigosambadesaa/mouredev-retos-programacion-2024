using System;
using System.Linq;
class Program {
    static void Main() {
        // Reto #23: garantizar una única instancia.
        var a=Singleton.Instance; var b=Singleton.Instance; Console.WriteLine(ReferenceEquals(a,b));
    }
}
sealed class Singleton { private static readonly Singleton value=new Singleton(); private Singleton(){} public static Singleton Instance=>value; }