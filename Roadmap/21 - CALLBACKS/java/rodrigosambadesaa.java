import java.util.*;
class rodrigosambadesaa {
    public static void main(String[] args) {
        // Reto #21: ejecutar un callback tras completar un pedido.
        Runnable callback=()->System.out.println("Pedido listo"); callback.run();
    }
    static final class Singleton { private static final Singleton I=new Singleton(); private Singleton(){} static Singleton getInstance(){return I;} }
}