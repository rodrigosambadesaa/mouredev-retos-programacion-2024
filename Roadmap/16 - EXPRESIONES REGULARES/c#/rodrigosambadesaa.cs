using System;
using System.IO;
using System.Linq;
using System.Text.RegularExpressions;
enum State { Todo, InProgress, Done }
class Program {
    static int Sum(int a,int b)=>a+b;
    static void Main() {
        // Reto #16: extraer números de un texto.
        Console.WriteLine(string.Join("",Regex.Matches("abc123def45","\\d+").Select(m=>m.Value)));
    }
}