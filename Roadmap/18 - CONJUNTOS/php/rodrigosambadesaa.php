<?php
function sum(int $a,int $b):int{return $a+$b;}
// Reto #18: obtener valores únicos.
echo implode(' ',array_unique([1,2,2,3,1])),PHP_EOL;