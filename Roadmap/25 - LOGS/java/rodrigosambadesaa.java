import java.util.*;
class rodrigosambadesaa {
    public static void main(String[] args) {
        // Reto #25: registrar eventos con niveles de log.
        System.out.println("INFO: aplicación iniciada"); System.out.println("WARN: ejemplo controlado");
    }
    static final class Singleton { private static final Singleton I=new Singleton(); private Singleton(){} static Singleton getInstance(){return I;} }
}