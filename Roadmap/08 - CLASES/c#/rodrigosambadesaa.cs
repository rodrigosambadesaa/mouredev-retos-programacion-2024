using System;
class Counter { public int Value { get; private set; } public void Increment() => Value++; }
class Program { static void Main() { var counter=new Counter(); counter.Increment(); Console.WriteLine(counter.Value); } }