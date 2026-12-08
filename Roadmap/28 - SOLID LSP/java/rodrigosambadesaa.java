import java.util.*;
class rodrigosambadesaa {
    public static void main(String[] args) {
        // Reto #28: aplicar el principio SOLID correspondiente.
        System.out.println("SOLID: diseño desacoplado");
    }
    static final class Singleton { private static final Singleton I=new Singleton(); private Singleton(){} static Singleton getInstance(){return I;} }
}