<?php
function fizzBuzz(int $value): string {
    if ($value % 15 === 0) return 'FizzBuzz';
    if ($value % 3 === 0) return 'Fizz';
    if ($value % 5 === 0) return 'Buzz';
    return (string) $value;
}

for ($i = 1; $i <= 100; $i++) {
    echo fizzBuzz($i) . PHP_EOL;
}