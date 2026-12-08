#include <stdio.h>
int main(void) {
    /* Reto #23: garantizar una única instancia. */
    static int instance=1; printf("singleton=%d\\n",instance);
    return 0;
}