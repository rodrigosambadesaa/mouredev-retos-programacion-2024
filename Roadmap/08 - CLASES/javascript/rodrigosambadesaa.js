// Reto #08: a class with encapsulated state and a public operation.







class Counter { constructor() { this.value = 0; } increment() { this.value++; } } const counter = new Counter(); counter.increment(); console.log(counter.value);

