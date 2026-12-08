<?php
/** https://www.php.net/
 * Comentario de una línea.
 */
/* Comentario de varias líneas. */

const LANGUAGE = 'PHP';
$text = 'Hola';
$integerValue = 42;
$decimalValue = 3.14;
$characterValue = 'P';
$booleanValue = true;

printf("%s%n", $text);
printf("integer=%d float=%.2f char=%s bool=%s%n", $integerValue, $decimalValue,
    $characterValue, $booleanValue ? 'true' : 'false');
printf("¡Hola, %s!%n", LANGUAGE);
