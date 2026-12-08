using System;
using System.IO;
using System.Linq;
using System.Text.RegularExpressions;
enum State { Todo, InProgress, Done }
class Program {
    static int Sum(int a,int b)=>a+b;
    static void Main() {
        // Reto #20: preparar una petición HTTP.
        Console.WriteLine("GET https://pokeapi.co/api/v2/pokemon/ditto");
    }
}