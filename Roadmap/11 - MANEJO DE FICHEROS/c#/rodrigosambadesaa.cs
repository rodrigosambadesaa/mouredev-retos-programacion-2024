using System;
using System.IO;
using System.Linq;
using System.Text.RegularExpressions;
enum State { Todo, InProgress, Done }
class Program {
    static int Sum(int a,int b)=>a+b;
    static void Main() {
        // Reto #11: crear, leer y borrar un fichero temporal.
        var p=Path.GetTempFileName(); File.WriteAllText(p,"Rodrigo|32|C#"); Console.WriteLine(File.ReadAllText(p)); File.Delete(p);
    }
}