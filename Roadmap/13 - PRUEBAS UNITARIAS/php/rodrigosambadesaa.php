<?php
function sum(int $a,int $b):int{return $a+$b;}
// Reto #13: verificar una función suma con aserciones.
if(sum(2,3)!==5) throw new RuntimeException('test failed'); echo 'tests ok',PHP_EOL;