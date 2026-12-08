#include <stdio.h>

void countdown(int value) {
    if (value < 0) return;
    printf("%d\n", value);
    countdown(value - 1);
}

int main(void) {
    countdown(100);
    return 0;
}