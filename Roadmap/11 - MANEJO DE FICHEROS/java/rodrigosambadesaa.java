import java.util.*;
import java.nio.file.*;
class rodrigosambadesaa {
    static int sum(int a,int b){return a+b;}
    public static void main(String[] args) throws Exception {
        // Reto #11: crear, leer y borrar un fichero temporal.
        Path p=Files.createTempFile("rodrigo",".txt"); Files.writeString(p,"Rodrigo|32|Java"); System.out.println(Files.readString(p)); Files.deleteIfExists(p);
    }
}