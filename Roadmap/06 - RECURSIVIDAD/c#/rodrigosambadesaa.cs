using System;
class Program {
    static void Countdown(int n) { if (n < 0) return; Console.WriteLine(n); Countdown(n - 1); }
    static void Main() { Countdown(100); }
}