using System;
using System.IO;
using System.Linq;
using System.Text.RegularExpressions;
enum State { Todo, InProgress, Done }
class Program {
    static int Sum(int a,int b)=>a+b;
    static void Main() {
        // Reto #17: resolver el mismo recorrido con iteraciones.
        for(int i=1;i<=10;i++) Console.Write($"{i} ");
    }
}