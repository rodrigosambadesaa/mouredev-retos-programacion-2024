using System;
class Program { static void Main() { int[] scores={8,3,10}; int best=scores[0]; foreach(int score in scores) if(score>best) best=score; Console.WriteLine($"winner={best}"); } }