<?php
function sum(int $a,int $b):int{return $a+$b;}
// Reto #16: extraer números de un texto.
preg_match_all('/\\d+/','abc123def45',$m); echo implode('',$m[0]),PHP_EOL;