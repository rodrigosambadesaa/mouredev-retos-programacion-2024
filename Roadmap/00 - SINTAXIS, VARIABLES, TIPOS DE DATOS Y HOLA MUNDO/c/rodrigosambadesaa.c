/* https://www.c-language.org/
 * Comentario de una línea.
 * Comentario de varias líneas.
 */
#include <stdio.h>
#include <stdbool.h>

#define LANGUAGE "C"

int main(void) {
    char text[] = "Hola";
    int integer_value = 42;
    unsigned int unsigned_value = 42U;
    long long_value = 42L;
    float decimal_value = 3.14f;
    double precise_value = 3.1415926535;
    char character_value = 'C';
    bool boolean_value = true;
    const int constant_value = 2024;

    printf("%s\n", text);
    printf("integer=%d unsigned=%u long=%ld float=%.2f double=%.10f char=%c bool=%s constant=%d\n",
           integer_value, unsigned_value, long_value, decimal_value, precise_value,
           character_value, boolean_value ? "true" : "false", constant_value);
    printf("¡Hola, %s!\n", LANGUAGE);
    return 0;
}
