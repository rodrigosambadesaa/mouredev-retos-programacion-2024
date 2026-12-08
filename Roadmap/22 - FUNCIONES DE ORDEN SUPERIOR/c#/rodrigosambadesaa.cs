using System;
using System.Linq;
class Program {
    static void Main() {
        // Reto #22: aplicar una función de orden superior a una colección.
        Console.WriteLine(string.Join(" ",new[]{1,2,3}.Select(x=>x*2)));
    }
}
sealed class Singleton { private static readonly Singleton value=new Singleton(); private Singleton(){} public static Singleton Instance=>value; }