import java.util.*;
class rodrigosambadesaa {
    public static void main(String[] args) {
        // Reto #23: garantizar una única instancia.
        System.out.println(Singleton.getInstance()==Singleton.getInstance());
    }
    static final class Singleton { private static final Singleton I=new Singleton(); private Singleton(){} static Singleton getInstance(){return I;} }
}