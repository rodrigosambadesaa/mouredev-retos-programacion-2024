import java.util.*;
class rodrigosambadesaa {
    public static void main(String[] args) {
        // Reto #08: a class with encapsulated state and a public operation.
        
        
        
        
        
        
        
        class Counter { int value; void increment(){ value++; } } Counter c=new Counter(); c.increment(); System.out.println(c.value);
        
        
    }
    static class Animal { String speak(){ return ""; } }
    static class Dog extends Animal { String speak(){ return "guau"; } }
}