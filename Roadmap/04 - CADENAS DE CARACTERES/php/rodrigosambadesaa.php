<?php
function isPalindrome(string $text): bool {
    $normalized = strtolower((string) preg_replace('/[^[:alnum:]]/u', '', $text));
    return $normalized === strrev($normalized);
}

var_dump(isPalindrome('Anita lava la tina'));