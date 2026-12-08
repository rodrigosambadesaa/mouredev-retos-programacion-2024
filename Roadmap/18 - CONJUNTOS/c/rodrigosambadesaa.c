#include <stdio.h>
#include <string.h>
#include <assert.h>
int main(void) {
    /* Reto #18: obtener valores únicos. */
    int values[]={1,2,2,3,1}; for(int i=0;i<5;i++){int seen=0;for(int j=0;j<i;j++)if(values[i]==values[j])seen=1;if(!seen)printf("%d ",values[i]);} putchar('\\n');
    return 0;
}