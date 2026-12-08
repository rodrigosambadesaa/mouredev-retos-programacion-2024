#include <stdio.h>
int main(void) {
    int values[] = {1,2,3};
    for (int i=0;i<3;i++) printf("%d ", values[i]*2);
    puts("");
    return 0;
}