#include <stdio.h>
#include <string.h>
#include <assert.h>
int main(void) {
    /* Reto #12: crear y mostrar una representación JSON/XML. */
    const char *json="{\"name\":\"Rodrigo\",\"age\":32}"; puts(json); puts("<user><name>Rodrigo</name></user>");
    return 0;
}