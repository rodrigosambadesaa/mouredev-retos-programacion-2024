<?php
function sum(int $a,int $b):int{return $a+$b;}
// Reto #11: crear, leer y borrar un fichero temporal.
$p=tempnam(sys_get_temp_dir(),'reto'); file_put_contents($p,'Rodrigo|32|PHP'); echo file_get_contents($p).PHP_EOL; unlink($p);