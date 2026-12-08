import java.util.*;
class rodrigosambadesaa {
    public static void main(String[] args) {
        // Reto #24: envolver una operación con un decorador.
        System.out.println("antes -> decorador -> despues");
    }
    static final class Singleton { private static final Singleton I=new Singleton(); private Singleton(){} static Singleton getInstance(){return I;} }
}