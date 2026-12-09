using System;
using System.Collections.Generic;

public static class Program
{
    private static int Sum(int left, int right) => left + right;

    private static void Assert(bool condition, string message)
    {
        if (!condition) throw new InvalidOperationException(message);
    }

    private static void TestSum()
    {
        Assert(Sum(2, 3) == 5, "2 + 3 must equal 5");
        Assert(Sum(-10, 4) == -6, "-10 + 4 must equal -6");
        Assert(Sum(0, 0) == 0, "0 + 0 must equal 0");
    }

    private static void TestProfile()
    {
        var profile = new Dictionary<string, object>
        {
            ["name"] = "Rodrigo",
            ["age"] = 32,
            ["birth_date"] = "1994-10-14",
            ["programming_languages"] = new[] { "C", "C#", "Java" }
        };
        string[] fields = { "name", "age", "birth_date", "programming_languages" };
        foreach (var field in fields) Assert(profile.ContainsKey(field), $"Missing field: {field}");
        Assert((string)profile["name"] == "Rodrigo", "Unexpected name");
        Assert((int)profile["age"] == 32, "Unexpected age");
        Assert((string)profile["birth_date"] == "1994-10-14", "Unexpected birth date");
        Assert(((string[])profile["programming_languages"]).Length == 3, "Unexpected languages");
    }

    public static void Main()
    {
        TestSum();
        TestProfile();
        Console.WriteLine("All tests passed");
    }
}