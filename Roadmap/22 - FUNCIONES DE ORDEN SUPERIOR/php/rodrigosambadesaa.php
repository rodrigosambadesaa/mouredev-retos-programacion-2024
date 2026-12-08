<?php
// Reto #22: aplicar una función de orden superior a una colección.
echo implode(' ',array_map(fn($x)=>$x*2,[1,2,3])).PHP_EOL;