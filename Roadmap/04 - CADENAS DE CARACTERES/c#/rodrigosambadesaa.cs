using System;
using System.Linq;
class Program { static void Main() { var s=new string("Anita lava la tina".Where(char.IsLetterOrDigit).ToArray()).ToLowerInvariant(); Console.WriteLine(s==new string(s.Reverse().ToArray())); } }