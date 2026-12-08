#include <stdio.h>
#include <string.h>
#include <ctype.h>

int main(void) {
    /* Reto #02: FizzBuzz from 1 to 100. */
    
    for (int i = 1; i <= 100; ++i) printf("%s\\n", i % 15 == 0 ? "FizzBuzz" : i % 3 == 0 ? "Fizz" : i % 5 == 0 ? "Buzz" : "numero");
    
    
    
    
    
    
    
    
    return 0;
}