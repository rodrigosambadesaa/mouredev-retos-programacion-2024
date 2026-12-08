using System;
class Program { static void Swap(ref int a, ref int b) { (a,b)=(b,a); } static void Main() { int a=1,b=2; Swap(ref a,ref b); Console.WriteLine($"{a} {b}"); } }