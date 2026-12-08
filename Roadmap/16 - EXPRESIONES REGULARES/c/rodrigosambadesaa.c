#include <stdio.h>
#include <ctype.h>
int main(void) {
    const char *text="abc123def45";
    for (int i=0; i<10; i++) {
        if (isdigit((unsigned char)text[i])) putchar(text[i]);
    }
    putchar('\n');
    return 0;
}