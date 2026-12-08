using System;
using System.Collections.Generic;

var contacts = new Dictionary<string, string>();
contacts["Rodrigo"] = "rodrigo@example.com";
contacts["MoureDev"] = "mouredev@example.com";

foreach (var contact in contacts) {
    Console.WriteLine($"{contact.Key}: {contact.Value}");
}

contacts["Rodrigo"] = "rodrigo.updated@example.com";
contacts.Remove("MoureDev");
Console.WriteLine(contacts.ContainsKey("Rodrigo"));