using System;
using System.IO;
using System.Linq;
using System.Text.RegularExpressions;
enum State { Todo, InProgress, Done }
class Program {
    static int Sum(int a,int b)=>a+b;
    static void Main() {
        // Reto #13: verificar una función suma con aserciones.
        if(Sum(2,3)!=5) throw new Exception("test failed"); Console.WriteLine("tests ok");
    }
}