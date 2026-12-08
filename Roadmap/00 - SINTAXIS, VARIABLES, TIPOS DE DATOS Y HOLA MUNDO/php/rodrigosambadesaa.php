<?php
$text = 'Hola';
$integerValue = 42;
$decimalValue = 3.14;
$booleanValue = true;
$language = 'PHP';

echo $text . PHP_EOL;
printf(
    "integer=%d decimal=%.2f bool=%s language=%s%s",
    $integerValue,
    $decimalValue,
    $booleanValue ? 'true' : 'false',
    $language,
    PHP_EOL
);