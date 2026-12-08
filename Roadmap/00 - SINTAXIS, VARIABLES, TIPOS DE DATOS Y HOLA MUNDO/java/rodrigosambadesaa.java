// https://dev.java/
// Comentario de una línea.
/* Comentario de varias líneas. */
public final class rodrigosambadesaa {
    private static final String LANGUAGE = "Java";

    private rodrigosambadesaa() { }

    public static void main(String[] args) {
        String text = "Hola";
        int integerValue = 42;
        long longValue = 42L;
        float decimalValue = 3.14f;
        double preciseValue = 3.1415926535;
        char characterValue = 'J';
        boolean booleanValue = true;
        final int constantValue = 2024;

        System.out.println(text);
        System.out.printf("integer=%d long=%d float=%.2f double=%.10f char=%c bool=%b constant=%d%n",
                integerValue, longValue, decimalValue, preciseValue, characterValue,
                booleanValue, constantValue);
        System.out.println("¡Hola, " + LANGUAGE + "!");
    }
}
