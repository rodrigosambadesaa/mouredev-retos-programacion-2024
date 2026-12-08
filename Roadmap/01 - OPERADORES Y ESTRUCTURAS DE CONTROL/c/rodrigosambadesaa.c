#include <stdio.h>
#include <stdbool.h>

int main(void) {
    for (int i = 1; i <= 55; ++i) {
        if (i >= 10 && i % 2 == 0 && i != 16 && i % 3 != 0) {
            printf("%d\n", i);
        }
    }
    return 0;
}