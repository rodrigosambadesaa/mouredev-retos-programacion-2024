#include <stdio.h>
#include <string.h>
#include <assert.h>
int main(void) {
    /* Reto #13: verificar una función suma con aserciones. */
    int sum(int a,int b){return a+b;} assert(sum(2,3)==5); puts("tests ok");
    return 0;
}