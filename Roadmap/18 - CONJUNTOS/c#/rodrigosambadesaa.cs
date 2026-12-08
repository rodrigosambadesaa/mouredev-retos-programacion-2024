using System;
using System.IO;
using System.Linq;
using System.Text.RegularExpressions;
enum State { Todo, InProgress, Done }
class Program {
    static int Sum(int a,int b)=>a+b;
    static void Main() {
        // Reto #18: obtener valores únicos.
        Console.WriteLine(string.Join(" ",new[]{1,2,2,3,1}.Distinct()));
    }
}