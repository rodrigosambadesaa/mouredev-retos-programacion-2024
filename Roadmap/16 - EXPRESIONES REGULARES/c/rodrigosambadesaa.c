#include <stdio.h>
#include <string.h>
#include <assert.h>
int main(void) {
    /* Reto #16: extraer números de un texto. */
    const char *text="abc123def45"; for(size_t i=0;text[i];i++) if(text[i]>='0'&&text[i]<='9') putchar(text[i]); putchar('\\n');
    return 0;
}