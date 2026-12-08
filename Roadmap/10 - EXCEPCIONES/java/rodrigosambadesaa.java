import java.util.*;
class rodrigosambadesaa {
    public static void main(String[] args) {
        // Reto #10: exception handling for invalid division.
        
        
        
        
        
        
        
        
        
        try { throw new IllegalArgumentException("error controlado"); } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
    }
    static class Animal { String speak(){ return ""; } }
    static class Dog extends Animal { String speak(){ return "guau"; } }
}