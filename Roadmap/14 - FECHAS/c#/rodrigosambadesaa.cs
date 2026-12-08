using System;
using System.IO;
using System.Linq;
using System.Text.RegularExpressions;
enum State { Todo, InProgress, Done }
class Program {
    static int Sum(int a,int b)=>a+b;
    static void Main() {
        // Reto #14: mostrar y comparar fechas.
        Console.WriteLine(DateTime.Now.ToString("yyyy-MM-dd"));
    }
}