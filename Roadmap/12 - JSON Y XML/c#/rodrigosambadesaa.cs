using System;
using System.IO;
using System.Linq;
using System.Text.RegularExpressions;
enum State { Todo, InProgress, Done }
class Program {
    static int Sum(int a,int b)=>a+b;
    static void Main() {
        // Reto #12: crear y mostrar una representación JSON/XML.
        Console.WriteLine("{\"name\":\"Rodrigo\",\"age\":32}"); Console.WriteLine("<user><name>Rodrigo</name></user>");
    }
}