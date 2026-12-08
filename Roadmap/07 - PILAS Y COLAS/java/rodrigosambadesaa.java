import java.util.*;
class rodrigosambadesaa {
    public static void main(String[] args) {
        // Reto #07: a stack and queue demonstration.
        
        
        
        
        
        
        Deque<Integer> stack=new ArrayDeque<>(); stack.push(1); Queue<Integer> queue=new ArrayDeque<>(); queue.add(2); System.out.println(stack.pop()+" "+queue.remove());
        
        
        
    }
    static class Animal { String speak(){ return ""; } }
    static class Dog extends Animal { String speak(){ return "guau"; } }
}