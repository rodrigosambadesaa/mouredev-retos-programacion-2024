import java.util.*;
import java.nio.file.*;
class rodrigosambadesaa {
    static int sum(int a,int b){return a+b;}
    public static void main(String[] args) throws Exception {
        // Reto #13: verificar una función suma con aserciones.
        if(sum(2,3)!=5) throw new AssertionError(); System.out.println("tests ok");
    }
}