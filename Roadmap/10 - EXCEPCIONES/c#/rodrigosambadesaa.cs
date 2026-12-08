using System;
class Program { static void Main() { try { throw new InvalidOperationException("error controlado"); } catch (InvalidOperationException e) { Console.WriteLine(e.Message); } } }