<?php
function countdown(int $value): void {
    if ($value < 0) return;
    echo $value . PHP_EOL;
    countdown($value - 1);
}

countdown(100);