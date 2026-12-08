import java.util.*;
class rodrigosambadesaa {
    public static void main(String[] args) {
        // Reto #09: inheritance and polymorphism with animals.
        
        
        
        
        
        
        
        
        Animal animal=new Dog(); System.out.println(animal.speak());
        
    }
    static class Animal { String speak(){ return ""; } }
    static class Dog extends Animal { String speak(){ return "guau"; } }
}