#include <ctype.h>
#include <stdio.h>
#include <string.h>

static int is_palindrome(const char *text) {
    size_t left = 0, right = strlen(text);
    if (right == 0) return 1;
    --right;
    while (left < right) {
        while (left < right && !isalnum((unsigned char)text[left])) ++left;
        while (left < right && !isalnum((unsigned char)text[right])) --right;
        if (tolower((unsigned char)text[left]) != tolower((unsigned char)text[right])) return 0;
        ++left;
        --right;
    }
    return 1;
}

int main(void) {
    const char *text = "Anita lava la tina";
    printf("%s\n", is_palindrome(text) ? "palindromo" : "no palindromo");
    return 0;
}