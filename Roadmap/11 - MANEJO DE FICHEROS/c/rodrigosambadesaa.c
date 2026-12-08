#include <stdio.h>
#include <string.h>
#include <assert.h>
int main(void) {
    /* Reto #11: crear, leer y borrar un fichero temporal. */
    const char *name="/tmp/rodrigosambadesaa_reto.txt"; FILE *f=fopen(name,"w"); fputs("Rodrigo|32|C",f); fclose(f); f=fopen(name,"r"); char b[64]={0}; fgets(b,sizeof b,f); fclose(f); remove(name); puts(b);
    return 0;
}