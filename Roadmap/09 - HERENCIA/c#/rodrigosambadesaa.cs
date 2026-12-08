using System;

abstract class Animal
{
    protected Animal(string name) => Name = name;
    public string Name { get; }
    public abstract string Speak();
}

sealed class Dog : Animal
{
    public Dog(string name) : base(name) { }
    public override string Speak() => "guau";
}

sealed class Cat : Animal
{
    public Cat(string name) : base(name) { }
    public override string Speak() => "miau";
}

class Program
{
    static void Main()
    {
        Animal[] animals = { new Dog("Toby"), new Cat("Nala") };
        foreach (Animal animal in animals)
            Console.WriteLine($"{animal.Name}: {animal.Speak()}");
    }
}