#include <stdio.h>
#include <string.h>
#include <assert.h>
int main(void) {
    /* Reto #19: usar una enumeración. */
    enum State { TODO, IN_PROGRESS, DONE }; enum State state=DONE; printf("%d\\n",state);
    return 0;
}