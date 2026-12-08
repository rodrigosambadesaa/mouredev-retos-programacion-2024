import java.util.*;
class rodrigosambadesaa {
    public static void main(String[] args) {
        // Reto #22: aplicar una función de orden superior a una colección.
        System.out.println(Arrays.asList(1,2,3).stream().map(x->x*2).toList());
    }
    static final class Singleton { private static final Singleton I=new Singleton(); private Singleton(){} static Singleton getInstance(){return I;} }
}