using System;
using System.Collections.Generic;
class Program { static void Main() { var stack=new Stack<int>(); stack.Push(1); var queue=new Queue<int>(); queue.Enqueue(2); Console.WriteLine($"{stack.Pop()} {queue.Dequeue()}"); } }