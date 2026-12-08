<?php
function sum(int $a,int $b):int{return $a+$b;}
// Reto #19: usar una enumeración.
enum State:string { case TODO='todo'; case DONE='done'; } echo State::DONE->value,PHP_EOL;